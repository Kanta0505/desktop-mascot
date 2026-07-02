package com.mascot.service;

import org.springframework.stereotype.Service;

import javafx.application.HostServices;

@Service
public class BrowserService {
	
	private HostServices hostServices;
	
	public void setHostServices(HostServices hostServices) {
		this.hostServices = hostServices;
	}
	
	public void openBrowser(String url) {
		
		if (hostServices == null) {
			throw new IllegalStateException(
					"HostServices が設定されていません。");
		}
		hostServices.showDocument(url);
	}

}
