package com.mascot.model;

import com.mascot.state.MascotState;

public class ConversationResult {
	
	private final String message;
	private final MascotState state;
	
	public ConversationResult(
			String message,
			MascotState state) {
		
		this.message = message;
		this.state = state; 
	}
	
	public String getMessage() {
		return message;
	}
	
	public MascotState getState() {
		return state;
	}
	
}
