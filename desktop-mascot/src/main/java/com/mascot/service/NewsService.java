package com.mascot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mascot.api.NewsApiClient;

import com.mascot.model.NewsArticle;

@Service
public class NewsService {
	
	@Autowired
	private NewsApiClient apiClient;
	
	public List<NewsArticle> getNews() {
		return apiClient.getTopHeadlines();
	}
}
