package com.encora.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class DevProdpropertiesProfile {

	
	@Bean
	@Profile("dev")
	public MyFirstClass myFirstClass1() {
		return new MyFirstClass("romil in development....");
	}
	
	@Bean
	@Profile("prod")
	public MyFirstClass myFirstClass2() {
		return new MyFirstClass("romil in production....");
	}
}
