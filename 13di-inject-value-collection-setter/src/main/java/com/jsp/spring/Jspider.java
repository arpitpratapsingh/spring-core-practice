package com.jsp.spring;

import java.util.List;

public class Jspider {
	private String ceo;
	private String coFounder;
	private List<String> trainers;
	public String getCeo() {
		return ceo;
	}
	public void setCeo(String ceo) {
		this.ceo = ceo;
	}
	public String getCoFounder() {
		return coFounder;
	}
	public void setCoFounder(String coFounder) {
		this.coFounder = coFounder;
	}
	public List<String> getTrainers() {
		return trainers;
	}
	public void setTrainers(List<String> trainers) {
		this.trainers = trainers;
	}
	@Override
	public String toString() {
		return "Jspider [ceo=" + ceo + ", coFounder=" + coFounder + ", trainers=" + trainers + "]";
	}
}
