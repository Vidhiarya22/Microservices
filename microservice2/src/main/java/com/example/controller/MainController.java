package com.example.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/micro2")
public class MainController {

	@RequestMapping(value = "/micro2")
	private String micro2() {
		return "Micro 2 called";

	}
}
