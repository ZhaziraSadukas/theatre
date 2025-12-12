package com.example.theatre.controller;

import com.example.theatre.entity.Ticket;
import com.example.theatre.repository.TicketRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

	private final TicketRepository ticketRepository;

	public AdminController(TicketRepository ticketRepository) {
		this.ticketRepository = ticketRepository;
	}

	@GetMapping("/tickets")
	public String viewAllTickets(Model model) {
		List<Ticket> tickets = ticketRepository.findAllByOrderByCreatedAtDesc();
		model.addAttribute("tickets", tickets);
		return "admin/tickets";
	}
}





