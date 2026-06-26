package com.mascot.model;

import com.mascot.state.MascotState;

public class RandomAction {
	
	private final MascotState state;
	private final String message;
	
	public RandomAction(MascotState state, String message) {
		this.state = state;
		this.message = message;
	}
	
	public MascotState getState() {
		return state;
	}
	
	public String getMessage() {
		return message;
	}
	
}
