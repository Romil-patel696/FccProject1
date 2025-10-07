package com.encora.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

//15 .. CGPT .. testing profiles.. 
@Service
public class MySecondService {

	@Value("${my.custom.data.name}")
	private String name;
	
	@Value("${my.custom.data.number:123456789}")// default value is given 
	private int num;
	
	
	
	
	public void showData() {
		System.out.println("Name : "+ name + " number is : "+ num);
	}
}
