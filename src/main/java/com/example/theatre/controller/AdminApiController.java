package com.example.theatre.controller;

import com.example.theatre.entity.Ticket;
import com.example.theatre.repository.TicketRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminApiController {

	private final TicketRepository ticketRepository;

	public AdminApiController(TicketRepository ticketRepository) {
		this.ticketRepository = ticketRepository;
	}

	@GetMapping("/tickets")
	public ResponseEntity<List<Ticket>> getAllTickets() {
		List<Ticket> tickets = ticketRepository.findAllByOrderByCreatedAtDesc();
		return ResponseEntity.ok(tickets);
	}
}





