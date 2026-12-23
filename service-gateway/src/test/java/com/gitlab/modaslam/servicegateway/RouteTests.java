package com.gitlab.modaslam.servicegateway;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse.BodyHandlers;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

/** Uses a fixed address for simple-service in place of a Eureka lookup. */
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT, properties = "eureka.client.enabled=false")
class RouteTests {

	static final HttpServer service = startService();

	@LocalServerPort
	int port;

	@DynamicPropertySource
	static void serviceAddress(DynamicPropertyRegistry registry) {
		registry.add("spring.cloud.discovery.client.simple.instances.simple-service[0].uri",
				() -> "http://localhost:" + service.getAddress().getPort());
	}

	@Test
	void forwardsToTheServiceWithoutTheApiPrefix() throws Exception {
		var request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/api/simple-service/")).build();
		var response = HttpClient.newHttpClient().send(request, BodyHandlers.ofString());

		assertThat(response.statusCode()).isEqualTo(200);
		assertThat(response.body()).isEqualTo("/simple-service/");
	}

	@AfterAll
	static void stopService() {
		service.stop(0);
	}

	/** Replies with the path it was asked for. */
	private static HttpServer startService() {
		try {
			var server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
			server.createContext("/", exchange -> {
				var path = exchange.getRequestURI().getPath().getBytes();
				exchange.sendResponseHeaders(200, path.length);
				exchange.getResponseBody().write(path);
				exchange.close();
			});
			server.start();
			return server;
		}
		catch (java.io.IOException e) {
			throw new java.io.UncheckedIOException(e);
		}
	}
}
