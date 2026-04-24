package com.example.trafficevents.scheduler;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.trafficevents.service.TrafficEventDispatchService;

@Component
@ConditionalOnProperty(name = "traffic.generator.enabled", havingValue = "true", matchIfMissing = true)
public class TrafficEventScheduler {

	private final TrafficEventDispatchService dispatchService;

	public TrafficEventScheduler(TrafficEventDispatchService dispatchService) {
		this.dispatchService = dispatchService;
	}

	@Scheduled(fixedDelayString = "${traffic.generator.fixed-delay-ms:5000}")
	public void generateOnSchedule() {
		dispatchService.generateAndSend();
	}

}
