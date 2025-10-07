package com.encora.web;

import java.util.Collection;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FcCprojectApplication {

	public static void main(String[] args) {
//		var ctx=SpringApplication.run(FcCprojectApplication.class, args);//3.  this return ConfigurableApplicationContext  so use it to get access bean and run it, to do so store that in a variable...  
		
		
//1. 
//		MyFirstClass myfirstclass=new MyFirstClass();
//		System.out.println(myfirstclass.SayHello());
		// this will run but not recommended wither we wil not be using that spring boot ...  The core concept of DI, IOC ..etc 
		// to do that use DI ...
		
		
		
		//3.1
//		MyFirstClass myfirstclass=ctx.getBean(MyFirstClass.class);// .class , its the file created by java machine ..
//		System.out.println(myfirstclass.SayHello());
		// this will work , so we dont create manual instance of class, we create bean , which will be managed by spring ...  
		
		
		
		// 5.1 
//		MyFirstClass myfirstclass=ctx.getBean("myFirstClass", MyFirstClass.class);// we use the bean name insted of class
//		System.out.println(myfirstclass.SayHello());
	    // 5.2
		// we can also give name to a bean and calll it ...
//		MyFirstClass myfirstclass2=ctx.getBean("myBean", MyFirstClass.class);// we use the bean name insted of class
//		System.out.println(myfirstclass.SayHello());
		
		//6
//		MyFirstClass myfirstclass3=ctx.getBean("myBean3", MyFirstClass.class);// we use the bean name insted of class
//		System.out.println(myfirstclass3.SayHello());
		
		//7
//		MyFirstService MFS=ctx.getBean(MyFirstService.class);// we use the bean name insted of class
//		System.out.println(MFS.printString());
		
		
		//CGPT
//		MySecondService MSS=ctx.getBean(MySecondService.class);
//		MSS.showData();
//		DevProdpropertiesProfile MFC=ctx.getBean(DevProdpropertiesProfile.class);
//		System.out.println(MFC.myFirstClass1().SayHello());
		
		
		//11
//		MyFirstService myFirstService=ctx.getBean(MyFirstService.class);
		
//		System.out.println(myFirstService.getJavaVersion());
//		System.out.println(myFirstService.getOsName());
//		System.out.println(myFirstService.readPropertie());//10
//		System.out.println(myFirstService.allString());//11
//		System.out.println(myFirstService.getCustomName());//13
//		System.out.println(myFirstService.getName());//12
//		System.out.println(myFirstService.getcustomNameFromAnotherFile());//14
//		
		
		//15 .  PROFILE testing code , useing different profiles like dev and prod..  see notes ...
//		MySecondService mySecondServices=ctx.getBean(MySecondService.class);
//		mySecondServices.showData();
		
		//16  // comment everything
		var app=new SpringApplication(FcCprojectApplication.class);
		app.setDefaultProperties(Collections.singletonMap("spring.profiles.active", "dev"));
		var ctx=  app.run(args);
		MySecondService mySecondServices=ctx.getBean(MySecondService.class);
		mySecondServices.showData();
		
		
	}
	
// 2. 
//	@Bean
//	public MyFirstClass myFirstClass() {
//		return new MyFirstClass();
//	}
	
	
	// 4.2 
	//comment teh bean annatation so spring will not access it ,   so error , so other way is , make the class , @component ..
//	@Bean  
//	public MyFirstClass myFirstClass() {
//		return new MyFirstClass();
//	}

}
