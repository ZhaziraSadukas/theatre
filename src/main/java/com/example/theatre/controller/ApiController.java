package com.example.theatre.controller;

import com.example.theatre.service.PerformanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

	private final PerformanceService performanceService;

	public ApiController(PerformanceService performanceService) {
		this.performanceService = performanceService;
	}

	@GetMapping("/shows/{showId}/taken-seats")
	public ResponseEntity<Map<String, Object>> getTakenSeats(
			@PathVariable String showId,
			@RequestParam String date,
			@RequestParam String time) {
		
		List<String> takenSeats = performanceService.getTakenSeats(showId, date, time);
		
		Map<String, Object> response = new HashMap<>();
		response.put("showId", showId);
		response.put("date", date);
		response.put("time", time);
		response.put("takenSeats", takenSeats);
		
		return ResponseEntity.ok(response);
	}
}





