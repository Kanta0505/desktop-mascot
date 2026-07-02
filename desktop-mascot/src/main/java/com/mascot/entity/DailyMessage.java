package com.mascot.entity;

import java.time.LocalDate;

import jakarta.persistence.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "daily_message")
public class DailyMessage {
	
	@Id
	private LocalDate targetDate;
	
	private Long messageId;
	
	public LocalDate getTargetDate() {
		return targetDate;
	}
	
	public void setTargetDate(LocalDate targetDate) {
		this.targetDate = targetDate;
	}
	
	public Long getMessageId() {
		return messageId;
	}
	
	public void setMessageId(Long messageId) {
		this.messageId = messageId;
	}

}
