package com.mascot.manager;

import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.mascot.state.MascotState;
import com.mascot.time.TimePeriod;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.util.Duration;

@Service
public class SpeechManager {
	
		private final List<String> normalMessages = List.of(
		    "こんにちは！",
		    "音楽でも聞きませんか？",
		    "今日ものんびり過ごしましょう"
		);
		
		private final List<String> startMessages = List.of(
			    "今日もよろしくお願いします！",
			    "おかえりなさい！",
			    "待っていましたよ！"
			);
	
		private final List<String> morningMessages = List.of(
		    "おはようございます！",
		    "今日も一日頑張りましょう！",
		    "朝は気持ちがいいですね。"
		);

		private final List<String> afternoonMessages = List.of(
		    "こんにちは！",
		    "お昼は食べましたか？",
		    "午後ものんびりいきましょう。"
		);

		private final List<String> eveningMessages = List.of(
		    "今日はどんな一日でしたか？",
		    "そろそろ休憩しませんか？",
		    "ゆっくり過ごしましょう。"
		);

		private final List<String> happyMessages = List.of(
		    "今日は気分がいいです！",
		    "遊んでくれてありがとうございます！",
		    "なんだか楽しいですね！"
		);

		private final List<String> sleepingMessages = List.of(
		    "少し眠いです...",
		    "今日は静かですね",
		    "うとうと..."
		);

		private final List<String> talkingMessages = List.of(
		    "何かお話しましょう！",
		    "最近どうですか？"
		);
	
	private final Random random = new Random(); 
	
	private final TimeManager timeManager = new TimeManager();

	public void speak(Label speechLabel/*, MascotState state*/) {

		String message = getNormalMessage();
		
		showMessage(speechLabel, message);
		
		}
	
	public void chat(Label speechLabel, String response) {

	    showMessage(speechLabel, response);
	}
	
	private String getNormalMessage() {
		
		List<String> messages;
		
		switch (timeManager.getCurrentPeriod()) {
		
	    case MORNING:
	        messages = morningMessages;
	        break;

	    case AFTERNOON:
	        messages = afternoonMessages;
	        break;

	    case EVENING:
	        messages = eveningMessages;
	        break;

	    default:
	        messages = normalMessages;
	        break;
		}
		
		return messages.get(random.nextInt(messages.size()));

	}
	
	public String getStartMessage() {
		
		return startMessages.get(random.nextInt(startMessages.size()));
	}
	
	public void showMessage(
			Label speechLabel, 
			String message) {
		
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
	
}