package com.mascot.api;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mascot.model.GeocodingInfo;

@Component
public class GeocodingApiClient {

    private final ObjectMapper mapper = new ObjectMapper();
    private final HttpClient client = HttpClient.newHttpClient();

    public GeocodingInfo getLocation(String city) {

        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("city が空です");
        }

        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

        String url = "https://nominatim.openstreetmap.org/search"
                + "?q=" + encodedCity
                + "&format=jsonv2"
                + "&limit=5";

        System.out.println("REQUEST URL = " + url);
        
        System.out.println("CITY = " + city);

        HttpRequest request = HttpRequest.newBuilder()
        		.header("User-Agent", "DesktopMascot/1.0")
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonNode results = mapper.readTree(response.body());
            
            System.out.println("RAW RESPONSE = " + response.body());
            System.out.println("RESULTS NODE = " + results);
            System.out.println("IS ARRAY = " + results.isArray());
            System.out.println("SIZE = " + results.size());

            if (!results.isArray() || results.size() == 0) {
                throw new RuntimeException("地域が見つかりません: " + city);
            }

            JsonNode first = results.get(0);

            double latitude = first.path("lat").asDouble();
            double longitude = first.path("lon").asDouble();
            String displayName = first.path("display_name").asText();

            System.out.println("latitude = " + latitude);
            System.out.println("longitude = " + longitude);
            System.out.println("displayName = " + displayName);

            return new GeocodingInfo(latitude, longitude, displayName);

        } catch (Exception e) {
            throw new RuntimeException("都市情報の取得に失敗しました: " + city, e);
        }
    }
}