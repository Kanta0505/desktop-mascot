package com.mascot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mascot.entity.TodayMessage;

public interface TodayMessageRepository 
		extends JpaRepository<TodayMessage, Long> {
	
	@Query(value = """
			SELECT *
			FROM today_message
			ORDER BY RANDOM()
			LIMIT 1
			""", nativeQuery = true)
	
	TodayMessage findRandomMessage();

}