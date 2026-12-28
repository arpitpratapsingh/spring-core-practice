package com.jsp.di;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	
	@Value(value = "14")
	int id;
	
	@Value(value = "Smith")
	String name;
	
	@Value(value = "50000.0")
	double marks;

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}
	
	
}
