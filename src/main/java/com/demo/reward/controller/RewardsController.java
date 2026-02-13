package com.demo.reward.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.reward.service.RewardsService;

@RestController
@RequestMapping("/api/rewards")
public class RewardsController {
	
	private final RewardsService rewardsService;
	
	@Autowired
	public RewardsController(RewardsService rewardsService) {
		this.rewardsService = rewardsService;
	}
	
	@GetMapping("/get-rewards/{customerId}")
	public Map<String, Object> getRewards(@PathVariable Long customerId){
		return rewardsService.getRewards(customerId);
	}

}
