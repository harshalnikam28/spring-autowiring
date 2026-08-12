package com.app.client;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.cofig.Springconfig;
import com.app.model.Student;

public class Test {

	public static void main(String[] args) {
		
		ApplicationContext ap = new AnnotationConfigApplicationContext(Springconfig.class);
        Student stu = ap.getBean("st",Student.class);
        System.out.println(stu.getRollno());
        System.out.println(stu.getName());
        System.out.println(stu.getAdr().getPincode());
        System.out.println(stu.getAdr().getCityName());
        System.out.println(stu.getSubject());
	}
	
}
