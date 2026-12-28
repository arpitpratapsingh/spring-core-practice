package com.spring.demo;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory factory = new ClassPathXmlApplicationContext("myConfig.xml");
		Person p = (Person)factory.getBean("myPerson");
		Employee e = (Employee)factory.getBean("myEmployee");
		System.out.println(p);
		System.out.println(e);
	}
}
