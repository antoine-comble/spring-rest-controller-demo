package com.zenika.demo;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class HelloControllerTests {

	@LocalServerPort
	private int port;

	@Autowired
	private RestTestClient restTestClient;

	@Test
	void greetingShouldReturnDefaultMessage() {
		restTestClient.get()
				.uri("http://localhost:%d/hello".formatted(port))
				.exchange()
				.expectBody(HelloResponse.class)
				.isEqualTo(new HelloResponse("Hello"));
	}

	@Test
	void greetingShouldReturnMessageWithUsername() {
		restTestClient.get()
				.uri("http://localhost:%d/hello?username=Paul".formatted(port))
				.exchange()
				.expectBody(HelloResponse.class)
				.isEqualTo(new HelloResponse("Hello Paul"));
	}
}