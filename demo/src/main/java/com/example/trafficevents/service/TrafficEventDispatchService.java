package com.example.trafficevents.service;

import org.springframework.stereotype.Service;

import com.example.trafficevents.model.TrafficEvent;

@Service
public class TrafficEventDispatchService {

	private final TrafficEventGeneratorService generatorService;
	private final TrafficEventProducer producer;

	public TrafficEventDispatchService(TrafficEventGeneratorService generatorService, TrafficEventProducer producer) {
		this.generatorService = generatorService;
		this.producer = producer;
	}

	public TrafficEvent generateAndSend() {
		TrafficEvent event = generatorService.generateRandomEvent();
		producer.send(event);
		return event;
	}

	public TrafficEvent send(TrafficEvent event) {
		TrafficEvent eventToSend = generatorService.enrichManualEvent(event);
		generatorService.trackEvent(eventToSend);
		producer.send(eventToSend);
		return eventToSend;
	}

}
