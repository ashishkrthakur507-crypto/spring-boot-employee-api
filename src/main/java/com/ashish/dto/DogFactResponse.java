package com.ashish.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
@Data
@AllArgsConstructor
public class DogFactResponse {

	private List<String> facts;
	private boolean success;
}
