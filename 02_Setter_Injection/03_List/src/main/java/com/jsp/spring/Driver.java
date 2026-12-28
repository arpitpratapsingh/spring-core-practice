package com.jsp.spring;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory f = new ClassPathXmlApplicationContext("myConfig.xml");
		Jspider j = f.getBean("spiders",Jspider.class);
		System.out.println(j);
	}
}
