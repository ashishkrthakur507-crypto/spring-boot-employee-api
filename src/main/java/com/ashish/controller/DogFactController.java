package com.ashish.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ashish.service.DogFactService;

@RestController

public class DogFactController {

	@Autowired
	private DogFactService dogFactService;
	
	@GetMapping("/facts/{count}")
	public List<String> getFacts(@PathVariable Integer count){
		return dogFactService.getDogFacts(count);
	}
	 @GetMapping("/fact/raw")
	    public String getRawFact() {
	        return dogFactService.getDogFactRow();
	    }
}
