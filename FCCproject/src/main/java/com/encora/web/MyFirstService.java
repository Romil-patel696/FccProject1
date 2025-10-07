package com.encora.web;

import java.util.Properties;

//import org.hibernate.cfg.Environment;// dont use thsi 
import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.stereotype.Service;


//7..
@Service
//13 here we tell spring to load properties comming from custom.properties file, IMP spring auto load application.properties file..BUT THSI IS ONLY FOR ONE EXTRA FILE ..
//@PropertySource("classpath:custom.properties")

//14
@PropertySources({
	@PropertySource("classpath:custom.properties"),
	@PropertySource("classpath:custom-file2.properties")
	
})
public class MyFirstService {
	
//	7 doing this "FIELD INJECTION "   will inject dependency but its bad , always use constructor injection 
//	@Autowired
//	private final  MyFirstClass myF;
	
	
	//7 this not run give error  without the below constructo r..  because myF is not injected so its null, so spring failed to load ..  we need to tell teh spring how to inject teh dependency //  ==>  use constructor 
	private   MyFirstClass myF;
	
	//7.1 here dependency is injected by spring , it looks for a bean of type(type means,return type what the are returning in this case new MyFirstClass)  MyFirstClass  and inject it on run time 
//	@Autowired
//	public MyFirstService(MyFirstClass m) {
//		this.myF=m;
//	}
	
//	7.2  if we have many beans of same type , so use qualifier   and name of the bean to use..
//	@Autowired
//	public MyFirstService(@Qualifier("myBean3") MyFirstClass m) {
//		this.myF=m;
//	}
	
	
	//9 ..  one more way , no use of Qualifier and bean name and Primary in Bean decleration , just use method name in qualifier here to call that bean 
	@Autowired
	public MyFirstService(@Qualifier("mySecondBean") MyFirstClass m) {
		this.myF=m;
	}
	
	
//	10  setter way of DI ...
	public void setMyFirstClass(@Qualifier("mySecondBean") MyFirstClass myFC) {
		this.myF=myFC;
	}
	
	
	//11 how to use Environment "bean" to inject dependency.. environment , let use read app properties, cmd line args..etc..
	private Environment env;
	//use setter for DI 
	@Autowired
	public void setEnv(Environment env) {
		this.env = env;
	}
	// now use env...   and see output in , used in main method ..
	public String getJavaVersion() {
		return env.getProperty("java.version");
	}
	public String getOsName() {
		return env.getProperty("os.name");
	}
	public String allString() {
		return env.toString();
	}
	
	public String readPropertie() {
		return env.getProperty("my.custom.data.name");
	}
	
	
	
	public String printString(){
		return "dkjfh dkgdfk hgkj dfh gk "+ myF.SayHello();
	}

	
	//12  how to se value .. red value from application.properties
	@Value("${my.custom.data.name}")
	private String name;
	public String getName() {
		return name;
	}
	
	//13  how to read property form another fiel except applicatio.properties file ...  see on top #12 how to do ..
	@Value("${my.name}")
	private String customName;
	public String getCustomName() {
		return customName;
	}
	
	//14  what about multiple another properties file....  USE @PropertySources({// array of @PropertySource(""), })
	@Value("${my.name.valu2}")
	private String customNameFromAnotherFile;
	public String getcustomNameFromAnotherFile() {
		return customNameFromAnotherFile;
	}
	






}
