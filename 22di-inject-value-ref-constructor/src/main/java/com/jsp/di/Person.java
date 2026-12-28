package com.jsp.di;

class Mobile{
	public void ring() {
		System.out.println("Mobile is ringing");
	}
}
public class Person{
	Mobile mobile;

	public Person(Mobile mobile) {
		super();
		this.mobile = mobile;
	}
	void use() {
		mobile.ring();
		System.out.println("person is using the mobile");
	}
}