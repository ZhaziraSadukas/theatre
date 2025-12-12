package com.example.theatre.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookingRequest {
	@NotBlank(message = "Date is required")
	private String date;

	@NotBlank(message = "Time is required")
	private String time;

	private String[] seatIds;

	@NotBlank(message = "Full name is required")
	private String fullName;

	@NotBlank(message = "Phone number is required")
	private String phone;

	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	private String email;

	public BookingRequest() {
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

	public String[] getSeatIds() {
		return seatIds;
	}

	public void setSeatIds(String[] seatIds) {
		this.seatIds = seatIds;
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






