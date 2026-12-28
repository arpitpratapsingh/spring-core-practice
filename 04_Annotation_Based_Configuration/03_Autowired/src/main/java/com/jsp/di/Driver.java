package com.jsp.di;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory f = new AnnotationConfigApplicationContext(MyConfig.class);
		Passenger p = f.getBean("passenger", Passenger.class);
		p.travel();
		
	}
}

