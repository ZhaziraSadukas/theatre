package com.example.theatre.controller;

import com.example.theatre.dto.BookingRequest;
import com.example.theatre.dto.PaymentRequest;
import com.example.theatre.dto.Ticket;
import com.example.theatre.model.Performance;
import com.example.theatre.model.Seat;
import com.example.theatre.service.BookingService;
import com.example.theatre.service.EmailService;
import com.example.theatre.service.PaymentService;
import com.example.theatre.service.PerformanceService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import java.math.BigDecimal;

@Controller
@SessionAttributes({"bookingRequest", "performanceId", "totalAmount"})
public class TheatreController {

	private final PerformanceService performanceService;
	private final BookingService bookingService;
	private final EmailService emailService;
	private final PaymentService paymentService;

	public TheatreController(PerformanceService performanceService,
			BookingService bookingService,
			EmailService emailService,
			PaymentService paymentService) {
		this.performanceService = performanceService;
		this.bookingService = bookingService;
		this.emailService = emailService;
		this.paymentService = paymentService;
	}

	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("performances", performanceService.getAllPerformances());
		return "index";
	}

	@GetMapping("/performance/{id}")
	public String bookingPage(@PathVariable String id, Model model) {
		Performance performance = performanceService.getPerformanceById(id)
				.orElseThrow(() -> new IllegalArgumentException("Performance not found"));

		model.addAttribute("performance", performance);
		model.addAttribute("bookingRequest", new BookingRequest());
		return "booking";
	}

	@PostMapping("/performance/{id}/book")
	public String bookTicket(@PathVariable String id,
			@Valid @ModelAttribute("bookingRequest") BookingRequest request,
			BindingResult bindingResult,
			Model model) {
		
		Performance performance = performanceService.getPerformanceById(id)
				.orElseThrow(() -> new IllegalArgumentException("Performance not found"));

		if (bindingResult.hasErrors()) {
			model.addAttribute("performance", performance);
			return "booking";
		}

		// Validate seats
		if (request.getSeatIds() == null || request.getSeatIds().length == 0) {
			model.addAttribute("performance", performance);
			model.addAttribute("error", "Кем дегенде бір орын таңдаңыз!");
			return "booking";
		}

		// Calculate total amount
		BigDecimal totalAmount = BigDecimal.ZERO;
		for (String seatId : request.getSeatIds()) {
			Seat seat = performanceService.getSeat(id, seatId)
					.orElseThrow(() -> new IllegalArgumentException("Seat not found: " + seatId));
			totalAmount = totalAmount.add(seat.getPrice());
		}


		model.addAttribute("bookingRequest", request);
		model.addAttribute("performanceId", id);
		model.addAttribute("totalAmount", totalAmount);
		model.addAttribute("paymentRequest", new PaymentRequest());
		model.addAttribute("performance", performance);
		
		return "payment";
	}

	@PostMapping("/payment/process")
	public String processPayment(
			@Valid @ModelAttribute("paymentRequest") PaymentRequest paymentRequest,
			BindingResult bindingResult,
			@SessionAttribute("bookingRequest") BookingRequest bookingRequest,
			@SessionAttribute("performanceId") String performanceId,
			@SessionAttribute("totalAmount") BigDecimal totalAmount,
			Model model,
			SessionStatus sessionStatus) {
		

		if (paymentRequest.getPaymentMethod() == null || paymentRequest.getPaymentMethod().isEmpty()) {
			bindingResult.rejectValue("paymentMethod", "required", "Төлем әдісін таңдаңыз");
		}

		// If card payment, validate card fields
		if ("CARD".equals(paymentRequest.getPaymentMethod())) {
			if (paymentRequest.getCardNumber() == null || paymentRequest.getCardNumber().trim().isEmpty()) {
				bindingResult.rejectValue("cardNumber", "required", "Карта нөмірі міндетті");
			} else if (!paymentRequest.getCardNumber().matches("\\d{16}")) {
				bindingResult.rejectValue("cardNumber", "pattern", "Карта нөмірі 16 цифр болуы керек");
			}
			
			if (paymentRequest.getCardHolderName() == null || paymentRequest.getCardHolderName().trim().isEmpty()) {
				bindingResult.rejectValue("cardHolderName", "required", "Карта иесінің аты міндетті");
			}
			
			if (paymentRequest.getExpiryDate() == null || paymentRequest.getExpiryDate().trim().isEmpty()) {
				bindingResult.rejectValue("expiryDate", "required", "Мерзімі міндетті");
			} else if (!paymentRequest.getExpiryDate().matches("\\d{2}/\\d{2}")) {
				bindingResult.rejectValue("expiryDate", "pattern", "Мерзімі АА/ЖЖ форматында болуы керек");
			}
			
			if (paymentRequest.getCvv() == null || paymentRequest.getCvv().trim().isEmpty()) {
				bindingResult.rejectValue("cvv", "required", "CVV міндетті");
			} else if (!paymentRequest.getCvv().matches("\\d{3}")) {
				bindingResult.rejectValue("cvv", "pattern", "CVV 3 цифр болуы керек");
			}
		}
		
		if (bindingResult.hasErrors()) {
			Performance performance = performanceService.getPerformanceById(performanceId)
					.orElseThrow(() -> new IllegalArgumentException("Performance not found"));
			model.addAttribute("performance", performance);
			model.addAttribute("totalAmount", totalAmount);
			return "payment";
		}


		boolean paymentSuccess = paymentService.processPayment(paymentRequest, totalAmount);
		
		if (!paymentSuccess) {
			Performance performance = performanceService.getPerformanceById(performanceId)
					.orElseThrow(() -> new IllegalArgumentException("Performance not found"));
			model.addAttribute("performance", performance);
			model.addAttribute("totalAmount", totalAmount);
			model.addAttribute("error", "Төлем сәтсіз аяқталды. Деректерді тексеріп, қайталаңыз.");
			return "payment";
		}


		try {
			java.util.List<Ticket> tickets = bookingService.createTickets(performanceId, bookingRequest);
			for (Ticket ticket : tickets) {
				emailService.sendTicketConfirmation(ticket);
			}
			model.addAttribute("tickets", tickets);
			model.addAttribute("email", bookingRequest.getEmail());
			model.addAttribute("paymentId", paymentService.generatePaymentId());
			sessionStatus.setComplete(); // Clear session
			return "confirmation";
		} catch (Exception e) {
			Performance performance = performanceService.getPerformanceById(performanceId)
					.orElseThrow(() -> new IllegalArgumentException("Performance not found"));
			model.addAttribute("performance", performance);
			model.addAttribute("totalAmount", totalAmount);
			model.addAttribute("error", "Билеттерді жасау кезінде қате: " + e.getMessage());
			return "payment";
		}
	}
}






