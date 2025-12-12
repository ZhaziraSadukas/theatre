package com.example.theatre.model;

import java.math.BigDecimal;

public enum SeatCategory {
    VIP("VIP", new BigDecimal("200")),
    PREMIUM("Premium", new BigDecimal("150")),
    STANDARD("Standard", new BigDecimal("100")),
    BALCONY("Balcony", new BigDecimal("60"));

	private final String name;
	private final BigDecimal price;

	SeatCategory(String name, BigDecimal price) {
		this.name = name;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public BigDecimal getPrice() {
		return price;
	}
}






