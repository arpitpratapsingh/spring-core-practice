package com.jsp.di;

import java.util.Map;

public class Shop {
	private String name;
	private String location;
	Map<Integer,String> products;
	public Shop(String name, String location, Map<Integer, String> products) {
		super();
		this.name = name;
		this.location = location;
		this.products = products;
	}
	@Override
	public String toString() {
		return "Shop [name=" + name + ", location=" + location + ", products=" + products + "]";
	}
	
}
