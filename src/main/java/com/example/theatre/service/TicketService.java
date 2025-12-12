package com.example.theatre.service;

import com.example.theatre.entity.Ticket;
import com.example.theatre.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

	private final TicketRepository ticketRepository;

	public TicketService(TicketRepository ticketRepository) {
		this.ticketRepository = ticketRepository;
	}

	public List<Ticket> getTicketsByEmail(String email) {
		return ticketRepository.findByEmail(email);
	}

	public Optional<Ticket> getTicketById(Long id) {
		return ticketRepository.findById(id);
	}

	public Optional<Ticket> getTicketByTicketNumber(String ticketNumber) {
		return ticketRepository.findByTicketNumber(ticketNumber);
	}

	@Transactional
	public boolean cancelTicket(Long ticketId, String email) {
		try {
			Optional<Ticket> ticketOpt = ticketRepository.findById(ticketId);
			
			if (ticketOpt.isPresent()) {
				Ticket ticket = ticketOpt.get();

				if (ticket.getEmail().equals(email)) {
					ticketRepository.delete(ticket);
					return true;
				}
			}
			return false;
		} catch (Exception e) {
			throw new RuntimeException("Билетті күшін жою кезінде қате: " + e.getMessage(), e);
		}
	}

	public List<Ticket> getAllTickets() {
		return ticketRepository.findAllByOrderByCreatedAtDesc();
	}
}




