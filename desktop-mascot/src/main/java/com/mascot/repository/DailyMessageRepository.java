package com.mascot.repository;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mascot.entity.DailyMessage;

public interface DailyMessageRepository 
				extends JpaRepository<DailyMessage, LocalDate> {
	
	Optional<DailyMessage> findByTargetDate(LocalDate today);
	
}
