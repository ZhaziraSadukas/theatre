package com.example.theatre.dto;

import java.math.BigDecimal;

public class Ticket {
	private String ticketNumber;
	private String performanceTitle;
	private String date;
	private String time;
	private String seatLabel;
	private BigDecimal price;
	private String fullName;
	private String phone;
	private String email;

	public Ticket() {
	}

	public Ticket(String ticketNumber, String performanceTitle, String date, String time,
			String seatLabel, BigDecimal price, String fullName, String phone, String email) {
		this.ticketNumber = ticketNumber;
		this.performanceTitle = performanceTitle;
		this.date = date;
		this.time = time;
		this.seatLabel = seatLabel;
		this.price = price;
		this.fullName = fullName;
		this.phone = phone;
		this.email = email;
	}

	public String getTicketNumber() {
		return ticketNumber;
	}

	public void setTicketNumber(String ticketNumber) {
		this.ticketNumber = ticketNumber;
	}

	public String getPerformanceTitle() {
		return performanceTitle;
	}

	public void setPerformanceTitle(String performanceTitle) {
		this.performanceTitle = performanceTitle;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getSeatLabel() {
		return seatLabel;
	}

	public void setSeatLabel(String seatLabel) {
		this.seatLabel = seatLabel;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}






