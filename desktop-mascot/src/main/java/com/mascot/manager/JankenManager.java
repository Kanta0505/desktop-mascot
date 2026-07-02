package com.mascot.manager;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.mascot.state.MascotState;
import com.mascot.model.PlayResult;

@Service
public class JankenManager {
	
	private final Random random = new Random();
	
	private final String[] hands = {
			"グー",
			"チョキ",
			"パー",
	};
	
	public PlayResult play(String playerHand) {

	    String mascotHand = hands[random.nextInt(hands.length)];

	    String message;
	    MascotState state;

	    if (playerHand.equals(mascotHand)) {

	        message = "あいこです！\nマスコット：" + mascotHand;
	        state = MascotState.TALKING;

	    } else if (
	            (playerHand.equals("グー") && mascotHand.equals("チョキ"))
	         || (playerHand.equals("チョキ") && mascotHand.equals("パー"))
	         || (playerHand.equals("パー") && mascotHand.equals("グー"))
	    ) {

	        message = "あなたの勝ちです！\nマスコット：" + mascotHand;
	        state = MascotState.SAD;

	    } else {

	        message = "わたしの勝ちです！\nマスコット：" + mascotHand;
	        state = MascotState.HAPPY;
	    }

	    return new PlayResult(message, state);
	}
}
