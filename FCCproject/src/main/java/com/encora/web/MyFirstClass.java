package com.encora.web;

import org.springframework.stereotype.Component;

//4.
@Component
// by adding this annatation we are sayng that this class will become a java bean wich will be managed by spring boot ...  SO DI
// we can use service , reposttory , etc..also .   all work same ..
public class MyFirstClass {
	//6 DI... using constructor 
	private String myVar;

	public MyFirstClass(String myVar) {
		this.myVar = myVar;
	}

	public MyFirstClass() {
	}

	public String SayHello() {
		return "hello from romil==>" + myVar;
	}

}
