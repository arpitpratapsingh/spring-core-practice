package com.jsp.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

interface Mobile{
	void ring();
}
@Component
class Realme implements Mobile{
	@Override
	public void ring() {
		System.out.println("realme is ringing");
	}
}
@Component
public class Person {
	
	@Autowired
	Mobile mobile;
	
	void use() {
		mobile.ring();
		System.out.println("person is using moible");
	}
}
