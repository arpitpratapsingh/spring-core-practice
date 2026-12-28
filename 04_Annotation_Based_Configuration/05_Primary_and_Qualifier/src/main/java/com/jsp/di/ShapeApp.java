package com.jsp.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

interface Shape{
	void sides();
}
@Component
class Triangle implements Shape{

	@Override
	public void sides() {
		System.out.println("3 sides");
		
	}
	
}
@Primary
@Component
class Square implements Shape{

	@Override
	public void sides() {
		System.out.println("4 sides");
		
	}
	
}
@Component
public class ShapeApp {
	@Autowired
	@Qualifier(value = "triangle")
	Shape shape;
	
	void display() {
		System.out.print("displaying the sides of the shape : ");
		shape.sides();
	}
	
}
