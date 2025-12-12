package com.example.theatre.service;

import com.example.theatre.model.Performance;
import com.example.theatre.model.Seat;
import com.example.theatre.model.SeatCategory;
import com.example.theatre.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PerformanceService {

	private final List<Performance> performances;
	private final TicketRepository ticketRepository;

	public PerformanceService(TicketRepository ticketRepository) {
		this.ticketRepository = ticketRepository;
		this.performances = initializePerformances();
	}

	public List<Performance> getAllPerformances() {
		return new ArrayList<>(performances);
	}

	public Optional<Performance> getPerformanceById(String id) {
		return performances.stream()
				.filter(p -> p.getId().equals(id))
				.findFirst();
	}

	public Optional<Seat> getSeat(String performanceId, String seatId) {
		return getPerformanceById(performanceId)
				.flatMap(performance -> performance.getSeats().stream()
						.filter(seat -> seat.getId().equals(seatId))
						.findFirst());
	}

	public List<String> getTakenSeats(String showId, String date, String time) {
		return ticketRepository.findTakenSeatNumbers(showId, date, time);
	}

	public Performance getPerformanceWithAvailability(String id, String date, String time) {
		Performance performance = getPerformanceById(id)
				.orElseThrow(() -> new IllegalArgumentException("Performance not found"));

		// Get taken seats from database
		Set<String> takenSeats = getTakenSeats(id, date, time).stream()
				.collect(Collectors.toSet());

		// Mark seats as unavailable
		performance.getSeats().forEach(seat -> {
			if (takenSeats.contains(seat.getLabel())) {
				seat.setAvailable(false);
			}
		});

		return performance;
	}

	private List<Performance> initializePerformances() {
		List<Performance> list = new ArrayList<>();

		// Performance 1: Hamlet
		list.add(new Performance(
				"hamlet",
				"Гамлет",
				"Шекспирдің кек, опасыздық және өмірдің мәнін іздеу туралы мәңгілік трагедиясы.",
				"https://cdnstatic.rg.ru/uploads/photogallery/2025/04/15/048-dsc_1067jpg_3a9.jpg?w=800",
				Arrays.asList("15-12-2025", "16-12-2025", "17-12-2025", "18-12-2025"),
				Arrays.asList("19:00", "20:00", "21:00"),
				createSeats()
		));


		list.add(new Performance(
				"kyz_zhibek",
				"Қыз Жібек",
				"Ғашықтық, ерлік пен ұлттық салт-дәстүрге толы мәңгілік қазақ эпосы.",
				"https://egemen.kz/media/2020/12/26/crop--9_37_436x581_526607c40567595b26cdc549d25cdfbe.jpg?w=800",
				Arrays.asList("20-12-2025", "21-12-2025", "22-12-2025"),
				Arrays.asList("19:00", "20:00"),
				createSeats()
		));


		list.add(new Performance(
				"romeo",
				"Ромео мен Джульетта",
				"Қайшылыққа толы екі ғашықтың классикалық хикаясының заманауи интерпретациясы.",
				"https://cdn.culture.ru/images/145d4fd8-7a1f-58c7-b909-b967291629ff?w=800",
				Arrays.asList("25-12-2025", "26-12-2025", "27-12-2025"),
				Arrays.asList("18:30", "19:00", "20:30"),
				createSeats()
		));


		list.add(new Performance(
				"aiman_sholpan",
				"Айман-Шолпан",
				"Халық арасында кең тараған әзілге, тапқырлыққа және ұлттық салт-дәстүрге толы комедия.",
				"https://el.kz/upload/storage_el/af/af5333bdcc42b62da66fcb9a3919ddf7.jpg?w=800",
				Arrays.asList("28-12-2025", "29-12-2025", "30-12-2025"),
				Arrays.asList("19:00", "20:00"),
				createSeats()
		));

		return list;
	}

	private List<Seat> createSeats() {
		List<Seat> seats = new ArrayList<>();

		// VIP Row A (closest to stage) - 8 seats
		for (int i = 1; i <= 8; i++) {
			seats.add(new Seat("A" + i, "A", i, SeatCategory.VIP));
		}

		// Premium Row B - 10 seats
		for (int i = 1; i <= 10; i++) {
			seats.add(new Seat("B" + i, "B", i, SeatCategory.PREMIUM));
		}

		// Premium Row C - 12 seats
		for (int i = 1; i <= 12; i++) {
			seats.add(new Seat("C" + i, "C", i, SeatCategory.PREMIUM));
		}

		// Standard Row D - 12 seats
		for (int i = 1; i <= 12; i++) {
			seats.add(new Seat("D" + i, "D", i, SeatCategory.STANDARD));
		}

		// Standard Row E - 14 seats
		for (int i = 1; i <= 14; i++) {
			seats.add(new Seat("E" + i, "E", i, SeatCategory.STANDARD));
		}

		// Standard Row F - 14 seats
		for (int i = 1; i <= 14; i++) {
			seats.add(new Seat("F" + i, "F", i, SeatCategory.STANDARD));
		}

		// Balcony Row G - 16 seats
		for (int i = 1; i <= 16; i++) {
			seats.add(new Seat("G" + i, "G", i, SeatCategory.BALCONY));
		}

		// Balcony Row H - 16 seats (farthest from stage)
		for (int i = 1; i <= 16; i++) {
			seats.add(new Seat("H" + i, "H", i, SeatCategory.BALCONY));
		}

		return seats;
	}
}
