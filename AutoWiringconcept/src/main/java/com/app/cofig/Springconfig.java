package com.app.cofig;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import com.app.model.Address;
import com.app.model.Student;

@Configurable
@ComponentScan(basePackages = "com.app")
public class Springconfig {
	
	@Bean(name = "adr1")
	public Address address1()
	{
		Address a = new Address();
		a.setPincode(1001);
		a.setCityName("pune");
		return a;
		
	}
	
	@Bean(name = "adr2")
	public Address address2()
	{
		Address a = new Address();
		a.setPincode(1002);
		a.setCityName("Mumbai");
		return a;
		
	}
	
	@Bean(name = "st")
	public Student student()
	{
		List<String>subject = new ArrayList<String>();
		subject.add("java");
		subject.add("spring");
		
		Student s = new Student();
		s.setRollno(201);
		s.setName("Akshay");
//		s.setAdr(address());
		s.setSubject(subject);
		return s;	
	}
	
	

}
