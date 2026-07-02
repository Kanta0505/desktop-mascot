package com.mascot.model;

import com.mascot.state.MascotState;

public class InformationResult {
	
	private final String message;
	private final MascotState state;
	
	public InformationResult(String message,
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
