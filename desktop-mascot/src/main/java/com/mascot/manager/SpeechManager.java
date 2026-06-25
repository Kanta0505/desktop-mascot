package com.mascot.manager;

import java.util.Random;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class SpeechManager {
	
	private final String[] messages = {
			"こんにちは！",
			"音楽でも聞きませんか？",
			"今日ものんびり過ごしましょう",
			"お腹が空きました",
			"お疲れ様です！",
			"体を動かしたい気分です",
	};
	
	private final Random random = new Random(); 

	public void speak(Label speechLabel) {
	
		String message = messages[random.nextInt(messages.length)];
	
		speechLabel.setText(message);
		speechLabel.setVisible(true);
	
		Timeline hideTimeline =
				new Timeline(
						new KeyFrame(
								Duration.seconds(3),
								e -> speechLabel.setVisible(false)
								));
		hideTimeline.play();
		}
	
	public void chat(Label speechLabel, String response) {

	    speechLabel.setText(response);

	    speechLabel.setVisible(true);

	    Timeline hideTimeline =
	            new Timeline(
	                    new KeyFrame(
	                            Duration.seconds(3),
	                            e -> speechLabel.setVisible(false)
	                    ));

	    hideTimeline.play();
	}
	
	}