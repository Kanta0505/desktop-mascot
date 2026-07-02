package com.mascot.model;

public class GeocodingInfo {
	
	private double latitude;
	
	private double longitude;
	
	private String displayName;
	
	public GeocodingInfo() {
		
	}
	
	public GeocodingInfo(double latitude,
						 double longitude,
						 String displayName) {
		
		this.latitude = latitude;
		this.longitude = longitude;
		this.displayName = displayName;
	}
	
	public double getLatitude() {
		return latitude;
	}
	
	public double getLongitude() {
		return longitude;
	}
	
	public String getDisplayName() {
		return displayName;
	}
	
	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}
	
	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}
	
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}
}
