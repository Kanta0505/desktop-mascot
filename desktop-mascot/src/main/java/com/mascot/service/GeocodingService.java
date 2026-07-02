package com.mascot.service;

import org.springframework.stereotype.Service;

import com.mascot.api.GeocodingApiClient;
import com.mascot.model.GeocodingInfo;

@Service
public class GeocodingService {
	
	private final GeocodingApiClient geocodingApiClient;
	
	public GeocodingService(GeocodingApiClient geocodingApiClient) {
		this.geocodingApiClient = geocodingApiClient;
	}
	
	public GeocodingInfo getLocation(String city) {
	
		return geocodingApiClient.getLocation(city);
		
		//GeocodingInfo loc = geocodingApiClient.getLocation(city);
		
		//double latitude = loc.getLatitude();
		//double longitude = loc.getLongitude();
		
	}

}
