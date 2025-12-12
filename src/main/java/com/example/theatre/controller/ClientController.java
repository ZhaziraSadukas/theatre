package com.example.theatre.controller;

import com.example.theatre.entity.Ticket;
import com.example.theatre.service.TicketService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/client")
public class ClientController {

	private final TicketService ticketService;

	public ClientController(TicketService ticketService) {
		this.ticketService = ticketService;
	}

	@GetMapping("/tickets")
	public String myTickets(@RequestParam(required = false) String email, Model model) {
		if (email != null && !email.isEmpty()) {
			List<Ticket> tickets = ticketService.getTicketsByEmail(email);
			model.addAttribute("tickets", tickets);
			model.addAttribute("email", email);
		}
		return "client/tickets";
	}

	@PostMapping("/tickets/{id}/cancel")
	public String cancelTicket(@PathVariable Long id, @RequestParam String email) {
		try {
			boolean cancelled = ticketService.cancelTicket(id, email);
			if (cancelled) {
				return "redirect:/client/tickets?email=" + email + "&success=cancelled";
			} else {
				return "redirect:/client/tickets?email=" + email + "&error=notfound";
			}
		} catch (Exception e) {
			return "redirect:/client/tickets?email=" + email + "&error=" + java.net.URLEncoder.encode(e.getMessage(), java.nio.charset.StandardCharsets.UTF_8);
		}
	}

	@GetMapping("/tickets/{ticketNumber}/print")
	public String printTicket(@PathVariable String ticketNumber, @RequestParam String email, Model model) {
		return ticketService.getTicketByTicketNumber(ticketNumber)
				.filter(ticket -> ticket.getEmail().equals(email))
				.map(ticket -> {
					model.addAttribute("ticket", ticket);
					return "client/ticket-print";
				})
				.orElse("redirect:/client/tickets?email=" + email + "&error=notfound");
	}
}




