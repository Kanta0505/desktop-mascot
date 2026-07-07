package com.mascot.service;

import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;

import com.mascot.model.NewsArticle;

@Service
public class RssService {

    public List<NewsArticle> getNews(String rssUrl) {

        List<NewsArticle> articles = new ArrayList<>();

        try {

            URL url = new URL(rssUrl);

            try (InputStream input = url.openStream()) {

                DocumentBuilderFactory factory =
                        DocumentBuilderFactory.newInstance();

                DocumentBuilder builder =
                        factory.newDocumentBuilder();

                Document document = builder.parse(input);

                document.getDocumentElement().normalize();
                
                NodeList items = document.getElementsByTagName("item");
                
                System.out.println(
                        document.getDocumentElement().getNodeName());

                System.out.println(
                        "記事数：" + items.getLength());
                
                for (int i = 0; i < items.getLength(); i++) {
                	
                	Node node = items.item(i);
                	
                	if (node.getNodeType() == Node.ELEMENT_NODE) {
                		
                		Element element = (Element) node;
                		
                		String title = getTagValue(element, "title");
                		
                		System.out.println(title);
                		
                		NewsArticle article = new NewsArticle();
                		
                		article.setTitle(title);
                		
                		article.setSource("RSS");
                		
                		String link = getTagValue(element, "link");
                		
                		article.setUrl(link);
                		
                		String pubDate = getTagValue(element, "pubDate");
                		
                		article.setPublishedAt(pubDate);
                		
                		articles.add(article);
                		
                		System.out.println(element.getTagName());
                	}
                	
                	System.out.println(node.getNodeName());
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return articles;
    }
    
    private String getTagValue(Element element, String tagName) {
    	
    	NodeList nodeList = element.getElementsByTagName(tagName);
    	
    	if (nodeList.getLength() == 0) {
    		return "";
    	}
    	
    	Node node = nodeList.item(0);
    	
    	if (node == null) {
    		return "";
    	}
    	
    	return node.getTextContent();
    }

}