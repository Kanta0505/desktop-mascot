package com.mascot.model;

public class WeatherInfo {
	
	private double temperature;
	
	private int weatherCode;
	
	public WeatherInfo() {
		
	}
	
	public WeatherInfo(double temperature,
					   int weatherCode) {
		
		this.temperature = temperature;
		this.weatherCode = weatherCode;
		
	}
	
	public double getTemperature() {
		return temperature;
	}
	
	public int getWeatherCode() {
		return weatherCode;
	}
	
	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}
	
	public void setWeatherCode(int weatherCode) {
		this.weatherCode = weatherCode;
	}
	
	@Override
	public String toString() {
	    return "WeatherInfo [temperature=" + temperature
	            + ", weatherCode=" + weatherCode + "]";
	}
	
}
