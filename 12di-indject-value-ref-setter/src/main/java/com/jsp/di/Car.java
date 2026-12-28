package com.jsp.di;
class Engine{
	void run() {
		System.out.println("engine is running");
	}
}
public class Car {
	private Engine engine;
	
	void start() {
		engine.run();
		System.out.println("Car is running");
	}

	public Engine getEngine() {
		return engine;
	}

	public void setEngine(Engine engine) {
		this.engine = engine;
	}
	
}
