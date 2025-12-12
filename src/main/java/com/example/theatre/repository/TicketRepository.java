package com.example.theatre.repository;

import com.example.theatre.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
	
	List<Ticket> findAllByOrderByCreatedAtDesc();
	
	List<Ticket> findByShowId(String showId);
	
	List<Ticket> findByEmail(String email);
	
	Optional<Ticket> findByTicketNumber(String ticketNumber);
	
	@Query("SELECT t.seatNumber FROM Ticket t WHERE t.showId = :showId AND t.date = :date AND t.time = :time")
	List<String> findTakenSeatNumbers(@Param("showId") String showId, 
									  @Param("date") String date, 
									  @Param("time") String time);
	
	boolean existsByShowIdAndSeatNumberAndDateAndTime(String showId, String seatNumber, String date, String time);
}





