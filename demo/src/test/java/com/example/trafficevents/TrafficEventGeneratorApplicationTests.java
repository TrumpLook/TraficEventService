package com.example.trafficevents;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "traffic.generator.enabled=false")
class TrafficEventGeneratorApplicationTests {

	@Test
	void contextLoads() {
	}

}
