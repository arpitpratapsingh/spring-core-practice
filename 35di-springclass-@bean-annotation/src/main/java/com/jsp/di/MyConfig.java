package com.jsp.di;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.jsp.di")
public class MyConfig {
	@Bean(value = "student")
	public Student getStudent() {
		return new Student();
	}
}
