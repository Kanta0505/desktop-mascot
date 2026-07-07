package com.mascot.api;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.mascot.model.NewsArticle;

@Component
public class NewsApiClient {
	
	@Value("${gnews.api.key}")
	private String apiKey;
	
	private final ObjectMapper mapper = new ObjectMapper();
	private final HttpClient client = HttpClient.newHttpClient();
	
	public List<NewsArticle> getTopHeadlines() {
		
		String url =
		        "https://gnews.io/api/v4/top-headlines"
		        + "?country=jp"
		        + "&lang=ja"
		        + "&max=10"
		        + "&apikey=" + apiKey;
		
		System.out.println("NEWS URL = " + url);
		
		HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .GET()
	            .build();
		
		try {
			HttpResponse<String> response = client.send(request, 
					HttpResponse.BodyHandlers.ofString());
			
			List<NewsArticle> newsList = new ArrayList<>();
			
			JsonNode root = mapper.readTree(response.body());
			JsonNode articles = root.get("articles");
			
			for (JsonNode article : articles) {
				
				System.out.println(response.body());
				
				String title = article.path("title").asText();
				String urls = article.path("url").asText();
				String publishedAt = article.path("publishedAt").asText();
				String source = article.path("source").path("name").asText();
				
				NewsArticle news = new NewsArticle(title, urls, publishedAt, source);
				
				newsList.add(news);
			}
			
			return newsList;
			
		} catch (Exception e){
			throw new RuntimeException("ニュースの取得に失敗しました");
		}
	}

}
