package com.example.theatre.service;

import com.example.theatre.dto.PaymentRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentService {

	public boolean processPayment(PaymentRequest paymentRequest, BigDecimal amount) {

		
		if ("CASH".equals(paymentRequest.getPaymentMethod())) {
			// Cash payment - always successful
			return true;
		}
		

		if (paymentRequest.getCardNumber() == null || paymentRequest.getCardNumber().length() != 16) {
			return false;
		}
		
		if (paymentRequest.getCvv() == null || paymentRequest.getCvv().length() != 3) {
			return false;
		}
		

		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		

		return true;
	}

	public String generatePaymentId() {
		return "PAY-" + System.currentTimeMillis();
	}
}

