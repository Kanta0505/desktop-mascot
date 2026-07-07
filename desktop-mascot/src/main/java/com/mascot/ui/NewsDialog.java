package com.mascot.ui;

import java.awt.Desktop;
import java.net.URI;
import java.util.List;

import com.mascot.model.NewsArticle;
import com.mascot.service.BrowserService;

import javafx.application.HostServices;
import javafx.scene.Scene;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class NewsDialog {
	
	private final HostServices hostServices;
	private final BrowserService browserService;
	
	public NewsDialog(HostServices hostServices,
					  BrowserService browserService) {
		
		this.hostServices = hostServices;
		this.browserService = browserService;
	}
	
	public void show(List<NewsArticle> articles) {
		
		Stage stage = new Stage();
		
		BorderPane root = new BorderPane();
		
		Scene scene = new Scene(root, 600, 400);
		
		ListView<NewsArticle> listView = new ListView<>();
		
		listView.setCellFactory(param -> new ListCell<NewsArticle>() {
			
		    @Override
		    protected void updateItem(NewsArticle item, boolean empty) {
		        super.updateItem(item, empty);

		        if (empty || item == null) {
		            setText(null);
		        } else {
		            setText(item.getTitle());
		        }
		    }
	});
		
		listView.getItems().addAll(articles);
		
		listView.setOnMouseClicked(event -> {
			NewsArticle article = listView.getSelectionModel().getSelectedItem();
			
			if (article != null) {
				System.out.println(article.getTitle());
				
				if (event.getClickCount() == 2) {
					System.out.println("ダブルクリックされました");
					//System.out.println(article.getUrl());
					try {
						hostServices.showDocument(article.getUrl());
					} catch (Exception e) {
						e.printStackTrace();
						throw new RuntimeException("ニュースを開けませんでした。", e);
					}
				}
			}
		});
		
		root.setCenter(listView);
		
		stage.setScene(scene);
		stage.setTitle("ニュース一覧");
		stage.show();
	}

}
