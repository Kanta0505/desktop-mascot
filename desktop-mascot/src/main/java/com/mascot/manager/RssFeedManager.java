package com.mascot.manager;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mascot.model.RssFeed;

@Service
public class RssFeedManager {
	
	private static final String NHK_RSS =
	        "https://www3.nhk.or.jp/rss/news/cat0.xml";
	
	private static final String YAHOO_RSS =
			"https://news.yahoo.co.jp/rss/topics/top-picks.xml";

	private static final String ITMEDIA_RSS =
	        "https://rss.itmedia.co.jp/rss/2.0/news_bursts.xml";
	
	private static final String GIGAZINE_RSS =
			"https://gigazine.net/news/rss_2.0/";
	
	private static final String CODEZINE_RSS =
			"https://codezine.jp/rss/new/20/index.xml";
	
	private static final String QIITA_RSS =
			"https://qiita.com/popular-items/feed";
	
	public List<RssFeed> getFeeds() {
		
		List<RssFeed> feeds = new ArrayList<>();
		
		feeds.add(new RssFeed("NHK", NHK_RSS));
		
		feeds.add(new RssFeed("Yahoo", YAHOO_RSS));
		
		feeds.add(new RssFeed("ITmedia", ITMEDIA_RSS));
		
		feeds.add(new RssFeed("Gigazine", GIGAZINE_RSS));
		
		feeds.add(new RssFeed("Codezine", CODEZINE_RSS));
		
		feeds.add(new RssFeed("Qiita", QIITA_RSS));
		
		return feeds;
		
	}

}
