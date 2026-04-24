package com.example.trafficevents.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "traffic.generator")
public record TrafficGeneratorProperties(
		double minLat,
		double maxLat,
		double minLon,
		double maxLon,
		int minRadiusMeters,
		int maxRadiusMeters
) {
}
