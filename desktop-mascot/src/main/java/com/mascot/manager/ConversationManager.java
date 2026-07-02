package com.mascot.manager;

import org.springframework.stereotype.Service;

import com.mascot.model.ConversationResult;
import com.mascot.state.MascotState;

@Service
public class ConversationManager {
    
    public ConversationResult generateResponse(String input) {

        input = input.toLowerCase();

        if (input.contains("こんにちは")) {
            return new ConversationResult("こんにちは！", MascotState.TALKING);
        }

        if (input.contains("疲れ")) {
        	return new ConversationResult("お疲れ様です！", MascotState.HAPPY);
        }

        if (input.contains("眠い")) {
            return new ConversationResult("私も眠いです...", MascotState.SLEEPING);
        }

        if (input.contains("音楽")) {
        	return new ConversationResult("どんな曲が聴きたいですか?", MascotState.INPUTTING);
        }

        if (input.contains("曲")) {
        	return new ConversationResult("どんな曲が聴きたいですか?", MascotState.INPUTTING);
        }

        if (input.contains("おはよう")) {
        	return new ConversationResult("おはようございます！", MascotState.TALKING);
        }

        if (input.contains("さようなら")) {
        	return new ConversationResult("こんにちは！", MascotState.HAPPY);
        }

        return new ConversationResult ("「" + input + "」ですね", MascotState.TALKING);
    }
	
}