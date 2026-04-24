package com.example.trafficevents.controller;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.trafficevents.model.TrafficEvent;
import com.example.trafficevents.service.TrafficEventDispatchService;

@RestController
@RequestMapping("/api/events")
public class TrafficEventController {

	private final TrafficEventDispatchService dispatchService;

	public TrafficEventController(TrafficEventDispatchService dispatchService) {
		this.dispatchService = dispatchService;
	}

	@PostMapping("/generate")
	@ResponseStatus(HttpStatus.ACCEPTED)
	public TrafficEvent generate() {
		return dispatchService.generateAndSend();
	}

	@PostMapping
	@ResponseStatus(HttpStatus.ACCEPTED)
	public TrafficEvent send(@Valid @RequestBody TrafficEvent event) {
		return dispatchService.send(event);
	}

}
