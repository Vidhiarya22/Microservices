package com.example.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "MICROSERVICE-2")
public interface FeignCalls {
	
	@GetMapping(value="/micro2/micro2")
	public String getMicro2();

}
