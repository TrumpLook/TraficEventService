package com.example.trafficevents.model;

import java.time.Instant;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record TrafficEvent(
		String eventId,
		@NotNull
		EventType eventType,
		EventAction action,
		@Min(value = 55, message = "lat must be within Moscow bounds")
		@Max(value = 56, message = "lat must be within Moscow bounds")
		double lat,
		@Min(value = 37, message = "lon must be within Moscow bounds")
		@Max(value = 38, message = "lon must be within Moscow bounds")
		double lon,
		@Min(1)
		int radiusMeters,
		Instant createdAt
) {
}
