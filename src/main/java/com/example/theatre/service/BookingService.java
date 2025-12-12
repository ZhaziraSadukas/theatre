package com.example.theatre.service;

import com.example.theatre.dto.BookingRequest;
import com.example.theatre.dto.Ticket;
import com.example.theatre.model.Performance;
import com.example.theatre.model.Seat;
import com.example.theatre.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class BookingService {

	private final PerformanceService performanceService;
	private final TicketRepository ticketRepository;

	public BookingService(PerformanceService performanceService, TicketRepository ticketRepository) {
		this.performanceService = performanceService;
		this.ticketRepository = ticketRepository;
	}

	@Transactional
	public java.util.List<Ticket> createTickets(String performanceId, BookingRequest request) {
		Performance performance = performanceService.getPerformanceById(performanceId)
				.orElseThrow(() -> new IllegalArgumentException("Performance not found"));

		if (request.getSeatIds() == null || request.getSeatIds().length == 0) {
			throw new IllegalArgumentException("At least one seat must be selected");
		}

		java.util.List<Ticket> tickets = new java.util.ArrayList<>();

		// First, validate all seats are available
		for (String seatId : request.getSeatIds()) {
			Seat seat = performanceService.getSeat(performanceId, seatId)
					.orElseThrow(() -> new IllegalArgumentException("Seat not found: " + seatId));

			// Check if seat is already taken in database
			boolean isTaken = ticketRepository.existsByShowIdAndSeatNumberAndDateAndTime(
					performanceId, 
					seat.getLabel(), 
					request.getDate(), 
					request.getTime()
			);

			if (isTaken) {
				throw new IllegalStateException("Орын " + seat.getLabel() + " бұл қойылымға бос емес");
			}
		}

		// Then create all tickets
		for (String seatId : request.getSeatIds()) {
			Seat seat = performanceService.getSeat(performanceId, seatId)
					.orElseThrow(() -> new IllegalArgumentException("Seat not found: " + seatId));


			String ticketNumber = "TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();


			com.example.theatre.entity.Ticket ticketEntity = new com.example.theatre.entity.Ticket(
					ticketNumber,
					request.getFullName(),
					request.getPhone(),
					request.getEmail(),
					performanceId,
					seat.getLabel(),
					seat.getPrice(),
					request.getDate(),
					request.getTime(),
					performance.getTitle()
			);

			ticketRepository.save(ticketEntity);

			// Create DTO for response
			tickets.add(new Ticket(
					ticketNumber,
					performance.getTitle(),
					request.getDate(),
					request.getTime(),
					seat.getLabel(),
					seat.getPrice(),
					request.getFullName(),
					request.getPhone(),
					request.getEmail()
			));
		}

		return tickets;
	}
}
