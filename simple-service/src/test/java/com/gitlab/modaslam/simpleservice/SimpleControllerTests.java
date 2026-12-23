package com.gitlab.modaslam.simpleservice;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = { "eureka.client.enabled=false", "eureka.instance.instance-id=test-instance" })
@AutoConfigureMockMvc
class SimpleControllerTests {

	@Autowired
	MockMvc mvc;

	@Test
	void saysWhichInstanceAnswered() throws Exception {
		mvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.instance").value("test-instance"));
	}
}
