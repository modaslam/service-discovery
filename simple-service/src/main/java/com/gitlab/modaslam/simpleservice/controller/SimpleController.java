package com.gitlab.modaslam.simpleservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleController {

	private final String instance;

	public SimpleController(@Value("${eureka.instance.instance-id}") String instance) {
		this.instance = instance;
	}

	/** Says which instance answered, so the load balancing is visible. */
	@GetMapping("/")
	public Reply reply() {
		return new Reply("Request received!", instance);
	}

	public record Reply(String message, String instance) {
	}
}
