package com.jsp.di;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(MyConfig.class);
//		Object o1 = ac.getBean("object", Object.class);
//		System.out.println(o1);

		Student s1 = ac.getBean("student", Student.class);
		System.out.println(s1);

	}
}
