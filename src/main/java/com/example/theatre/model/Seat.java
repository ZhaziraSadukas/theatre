package com.example.theatre.model;

import java.math.BigDecimal;

public class Seat {
	private String id;
	private String row;
	private int number;
	private SeatCategory category;
	private boolean available;

	public Seat() {
	}

	public Seat(String id, String row, int number, SeatCategory category) {
		this.id = id;
		this.row = row;
		this.number = number;
		this.category = category;
		this.available = true;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getRow() {
		return row;
	}

	public void setRow(String row) {
		this.row = row;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	public SeatCategory getCategory() {
		return category;
	}

	public void setCategory(SeatCategory category) {
		this.category = category;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public BigDecimal getPrice() {
		return category.getPrice();
	}

	public String getLabel() {
		return row + number;
	}
}






