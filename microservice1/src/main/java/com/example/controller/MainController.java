package com.example.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.feign.FeignCalls;

@RestController
@RequestMapping(value = "/micro1")
public class MainController {

	private static Logger logger = LoggerFactory.getLogger(MainController.class);

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	FeignCalls client;

	@RequestMapping(value = "/micro1")
	private String micro1() {
//		ResponseEntity<String> str = restTemplate.getForEntity("http://MICROSERVICE-2/micro2/micro2",
//				String.class);
		String str = client.getMicro2();
		logger.info("{}" + str);
		return "Micro 1 called :"+str;

	}
}
