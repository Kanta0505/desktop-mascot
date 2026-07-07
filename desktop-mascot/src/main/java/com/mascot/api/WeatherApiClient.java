package com.mascot.api;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.mascot.model.WeatherInfo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class WeatherApiClient {
	
	private final ObjectMapper mapper = new ObjectMapper();
	
	public WeatherInfo getCurrentWeather(double latitude, double longitude) {
		
		HttpClient client = HttpClient.newHttpClient();
		
	    String url = "https://api.open-meteo.com/v1/forecast"
	            + "?latitude=" + latitude
	            + "&longitude=" + longitude
	            + "&current=temperature_2m,weather_code";

	    System.out.println("WEATHER URL = " + url);

	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .GET()
	            .build();
		
		try {
		HttpResponse<String> response = client.send(request, 
				HttpResponse.BodyHandlers.ofString());
		
		System.out.println("RAW RESPONSE = " + response.body());
		
		JsonNode root = mapper.readTree(response.body());
		
		JsonNode current = root.get("current");
		
		double temperature = current.get("temperature_2m").asDouble();
		
		int weatherCode = current.get("weather_code").asInt();
		
		System.out.println(response.body());
		System.out.println("LAT = " + latitude);
		System.out.println("LON = " + longitude);
		System.out.println("TEM = " + temperature);
		System.out.println("WEC = " + weatherCode);
		
		return new WeatherInfo(temperature, weatherCode);
		
		} catch (Exception e) {
			throw new RuntimeException("天気情報の取得に失敗しました。", e);
		}
		
	}

}
