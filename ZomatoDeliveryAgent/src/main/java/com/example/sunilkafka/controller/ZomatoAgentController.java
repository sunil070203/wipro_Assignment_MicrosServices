package com.example.sunilkafka.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sunilkafka.service.ZomatoAgentDeliveryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor	
@RequestMapping("/api/v1/zomato/delivery")
public class ZomatoAgentController {
	private final ZomatoAgentDeliveryService service;
	
	
	
	public Map<String, String> getUpdatedLocation(){
		int range =100;
		while(range>0) {
			ZomatoAgentDeliveryService.updateDeleiveryAgentLocation(Math.random() + ","+ Math.random());
			range--;
		}
		
		return Map.of("message", "Locaton updated every second");
	}
}
