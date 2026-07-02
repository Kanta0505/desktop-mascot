package com.mascot.service;

import org.springframework.stereotype.Service;

import com.mascot.api.GeocodingApiClient;
import com.mascot.api.WeatherApiClient;
import com.mascot.model.GeocodingInfo;
import com.mascot.model.WeatherInfo;

@Service
public class WeatherService {
	
	private final WeatherApiClient weatherApiClient;
	private final GeocodingApiClient geocodingApiClient;
	
	public WeatherService(WeatherApiClient weatherApiClient,
						  GeocodingApiClient geocodingApiClient) {
		
		this.weatherApiClient = weatherApiClient;
		this.geocodingApiClient = geocodingApiClient;
	}
	
	public String getWeather(String city) {
		
		GeocodingInfo geo = geocodingApiClient.getLocation(city);
		
		WeatherInfo info = weatherApiClient.getCurrentWeather(
							geo.getLatitude(),
							geo.getLongitude());
		
		double temperature = info.getTemperature();
		int weatherCode = info.getWeatherCode();
		String place = geo.getDisplayName().split(",")[0];
		
		String weather = weatherCodeToText(weatherCode);
		
		String comment;
		
		if (temperature >= 30) {
		    comment = "暑いので水分補給を忘れずに！";
		} else if (temperature <= 5) {
		    comment = "今日はかなり冷えますね。暖かくしてください！";
		} else {
		    comment = "今日も良い一日になりますように！";
		}
		
		String tempText = String.format("%.1f", temperature);
		
		return place + "の天気です！\n\n"
		 + "今日は" + weather + "です！\n"
	     + "現在の気温は" + tempText + "℃です。\n"
	     + comment;
	}
	
	private String weatherCodeToText(int weatherCode) {

	    switch (weatherCode) {

	        case 0:
	            return "快晴";

	        case 1:
	            return "晴れ";

	        case 2:
	            return "一部曇り";

	        case 3:
	            return "曇り";

	        case 45:
	        case 48:
	            return "霧";

	        case 51:
	        case 53:
	        case 55:
	            return "霧雨";

	        case 61:
	        case 63:
	        case 65:
	            return "雨";

	        case 71:
	        case 73:
	        case 75:
	            return "雪";

	        case 80:
	        case 81:
	        case 82:
	            return "にわか雨";

	        case 95:
	            return "雷雨";

	        default:
	            return "不明";
	    }
	}
	
}
