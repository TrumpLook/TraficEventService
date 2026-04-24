package com.example.trafficevents.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.trafficevents.config.KafkaTopicProperties;
import com.example.trafficevents.model.TrafficEvent;

@Service
public class TrafficEventProducer {

	private static final Logger log = LoggerFactory.getLogger(TrafficEventProducer.class);

	private final KafkaTemplate<String, TrafficEvent> kafkaTemplate;
	private final KafkaTopicProperties topicProperties;

	public TrafficEventProducer(KafkaTemplate<String, TrafficEvent> kafkaTemplate, KafkaTopicProperties topicProperties) {
		this.kafkaTemplate = kafkaTemplate;
		this.topicProperties = topicProperties;
	}

	public void send(TrafficEvent event) {
		log.info("kafka send event {}", event);
		kafkaTemplate.send(topicProperties.trafficEventsTopic(), event.eventId(), event)
				.whenComplete((result, ex) -> {
					if (ex == null) {
						log.info("kafka send ok");
						return;
					}
					log.error("kafka send error");
				});
	}

}
