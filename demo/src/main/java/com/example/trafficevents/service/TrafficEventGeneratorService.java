package com.example.trafficevents.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.trafficevents.config.TrafficGeneratorProperties;
import com.example.trafficevents.model.EventAction;
import com.example.trafficevents.model.EventType;
import com.example.trafficevents.model.TrafficEvent;

@Service
public class TrafficEventGeneratorService {

	private static final Logger log = LoggerFactory.getLogger(TrafficEventGeneratorService.class);
	private static final double UNBLOCK_PROBABILITY = 0.35d;

	private final TrafficGeneratorProperties properties;
	private final Map<String, TrafficEvent> activeBlockingEvents = new ConcurrentHashMap<>();

	public TrafficEventGeneratorService(TrafficGeneratorProperties properties) {
		this.properties = properties;
	}

	public TrafficEvent generateRandomEvent() {
		ThreadLocalRandom random = ThreadLocalRandom.current();
		TrafficEvent event = shouldGenerateUnblock(random)
				? generateUnblockEvent(random)
				: generateBlockEvent(random);

		log.info("event generated");
		return event;
	}

	public void trackEvent(TrafficEvent event) {
		if (event.action() == EventAction.BLOCK) {
			activeBlockingEvents.put(event.eventId(), event);
			return;
		}
		activeBlockingEvents.remove(event.eventId());
	}

	private boolean shouldGenerateUnblock(ThreadLocalRandom random) {
		return !activeBlockingEvents.isEmpty() && random.nextDouble() < UNBLOCK_PROBABILITY;
	}

	private TrafficEvent generateBlockEvent(ThreadLocalRandom random) {
		EventType[] eventTypes = EventType.values();
		TrafficEvent event = new TrafficEvent(
				UUID.randomUUID().toString(),
				eventTypes[random.nextInt(eventTypes.length)],
				EventAction.BLOCK,
				round(randomDouble(random, properties.minLat(), properties.maxLat())),
				round(randomDouble(random, properties.minLon(), properties.maxLon())),
				random.nextInt(properties.minRadiusMeters(), properties.maxRadiusMeters() + 1),
				Instant.now()
		);
		activeBlockingEvents.put(event.eventId(), event);
		return event;
	}

	private TrafficEvent generateUnblockEvent(ThreadLocalRandom random) {
		List<TrafficEvent> activeEvents = new ArrayList<>(activeBlockingEvents.values());
		TrafficEvent sourceEvent = activeEvents.get(random.nextInt(activeEvents.size()));
		TrafficEvent event = new TrafficEvent(
				sourceEvent.eventId(),
				sourceEvent.eventType(),
				EventAction.UNBLOCK,
				sourceEvent.lat(),
				sourceEvent.lon(),
				sourceEvent.radiusMeters(),
				Instant.now()
		);
		activeBlockingEvents.remove(sourceEvent.eventId());
		return event;
	}

	public TrafficEvent enrichManualEvent(TrafficEvent event) {
		ThreadLocalRandom random = ThreadLocalRandom.current();
		return new TrafficEvent(
				event.eventId() == null || event.eventId().isBlank() ? UUID.randomUUID().toString() : event.eventId(),
				event.eventType(),
				event.action() == null ? EventAction.BLOCK : event.action(),
				event.lat(),
				event.lon(),
				event.radiusMeters(),
				event.createdAt() == null ? Instant.now() : event.createdAt()
		);
	}

	private static double randomDouble(ThreadLocalRandom random, double min, double max) {
		return random.nextDouble(min, max);
	}

	private static double round(double value) {
		return Math.round(value * 1_000_000d) / 1_000_000d;
	}

}
