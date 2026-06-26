package com.mascot.manager;

import java.time.LocalTime;

import com.mascot.time.TimePeriod;

public class TimeManager {
	
	public TimePeriod getCurrentPeriod() {
		
		int hour = LocalTime.now().getHour();
		
		if (hour < 12) {
			return TimePeriod.MORNING;
		}
		
		if (hour < 18) {
			return TimePeriod.AFTERNOON;
		}
		return TimePeriod.EVENING;
	}

}
