package com.jsp.di;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory f = new ClassPathXmlApplicationContext("myConfig.xml");
		Company c = f.getBean("myCompany", Company.class);
		System.out.println(c);
	}
}

