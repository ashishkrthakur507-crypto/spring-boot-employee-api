package com.ashish.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ashish.dto.DogFactResponse;

@Service
public class DogFactService {

	@Value("${dog.api.url}")
	private String apiUrl;
	
	private final RestTemplate restTemplate=new RestTemplate();
	
	
	
	public List<String> getDogFacts(int number){
		String url=apiUrl+"?number="+number;
		
		
		Object response = restTemplate.getForObject(url, Object.class);
//		return response.getFacts();
		return List.of();
	}
	
	public 	String getDogFactRow() {
		String url= apiUrl+" ?number=1&raw=true";
		return restTemplate.getForObject(url, String.class);
	}  
	
	
}
