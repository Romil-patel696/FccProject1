package com.encora.web;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;


// 5
// splitting the configuration is best practice ..
@Configuration
public class ApplicationConfiguration {
	
	@Bean
	public MyFirstClass myFirstClass() {
		return new MyFirstClass();
	}
	
	@Bean("myBean")
	public MyFirstClass myFirstClass2() {
		return new MyFirstClass();
	}

	@Bean("myBean3")
	@Qualifier("myBean3")
	public MyFirstClass myFirstClass3() {
		return new MyFirstClass("romil tested bean ");
	}
	
	
	//8.. if we want to make a bean higest periority , means even if there is many bean of same type the Primary will be used.
//	@Bean
//	@Primary
//	public MyFirstClass myFirstClass4() {
//		return new MyFirstClass("my fourth class ");
//	}
	
	//9..
	@Bean
	public MyFirstClass mySecondBean() {
		return new MyFirstClass("my fourth class ");
	}
	
	
	
	
	
}
