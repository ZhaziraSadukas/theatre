package com.example.theatre.service;

import com.example.theatre.dto.Ticket;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
	private final JavaMailSender mailSender;

	public EmailService(JavaMailSender mailSender) {
		this.mailSender = mailSender;
	}

	public void sendTicketConfirmation(Ticket ticket) {
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(ticket.getEmail());
			message.setSubject("Ticket Confirmation - " + ticket.getPerformanceTitle());
			message.setText(buildEmailContent(ticket));

			mailSender.send(message);
			logger.info("Confirmation email sent successfully to {}", ticket.getEmail());
		} catch (Exception e) {
			logger.error("Failed to send confirmation email to {}: {}", ticket.getEmail(), e.getMessage());
			// Don't throw exception - allow booking to complete even if email fails
		}
	}

	private String buildEmailContent(Ticket ticket) {
		return String.format(
				"Dear %s,\n\n" +
				"Thank you for your purchase! Your ticket has been successfully booked.\n\n" +
				"TICKET DETAILS:\n" +
				"Ticket Number: %s\n" +
				"Performance: %s\n" +
				"Date: %s\n" +
				"Time: %s\n" +
				"Seat: %s\n" +
				"Price: $%.2f\n\n" +
				"CONTACT INFORMATION:\n" +
				"Name: %s\n" +
				"Phone: %s\n" +
				"Email: %s\n\n" +
				"We look forward to seeing you at the theatre!\n\n" +
				"Best regards,\n" +
				"The Theatre Team",
				ticket.getFullName(),
				ticket.getTicketNumber(),
				ticket.getPerformanceTitle(),
				ticket.getDate(),
				ticket.getTime(),
				ticket.getSeatLabel(),
				ticket.getPrice(),
				ticket.getFullName(),
				ticket.getPhone(),
				ticket.getEmail()
		);
	}
}






