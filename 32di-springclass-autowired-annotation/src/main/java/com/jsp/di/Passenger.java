package com.jsp.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
class Ticket{
	void bookTicket() {
		System.out.println("Ticket booked");
	}
}
@Component
public class Passenger {
	
	@Autowired
	Ticket ticket;

	void travel() {
		ticket.bookTicket();
		System.out.println("passenger is travelling");
	}
}
