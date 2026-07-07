package com.mascot.model;

public class NewsArticle {
	
	private String title;
	private String url;
	private String publishedAt;
	private String source;
	
	public NewsArticle() {
		
	}
	
	public NewsArticle(String title, String url, String publishedAt, String source) {
		this.title = title;
		this.url = url;
		this.publishedAt = publishedAt; 
		this.source = source;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getUrl() {
		return url;
	}
	
	public String getPublishedAt() {
		return publishedAt;
	}
	
	public String getSource() {
		return source;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setUrl(String url) {
		this.url = url;
	}
		
	public void setPublishedAt(String publishedAt) {
		this.publishedAt = publishedAt;
	}
	
	public void setSource(String source) {
		this.source = source;
	}
	
	@Override
	public String toString() {
	    return "NewsArticle{" +
	            "title='" + title + '\'' +
	            ", url='" + url + '\'' +
	            ", publishedAt='" + publishedAt + '\'' +
	            ", source='" + source + '\'' +
	            '}';
	}

}
