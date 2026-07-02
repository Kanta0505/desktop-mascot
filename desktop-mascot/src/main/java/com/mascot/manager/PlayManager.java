package com.mascot.manager;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.mascot.model.PlayResult;
import com.mascot.state.MascotState;

@Service
public class PlayManager {
	
	private final Map<String, PlayResult> reactions = new HashMap<>();
	
	public PlayManager() {

	    reactions.put(
	            "なでる",
	            new PlayResult(
	                    "気持ちいいです！",
	                    MascotState.HAPPY
	            )
	    );

	    reactions.put(
	            "つつく",
	            new PlayResult(
	                    "くすぐったいです！",
	                    MascotState.TALKING
	            )
	    );

	    reactions.put(
	            "餌をあげる",
	            new PlayResult(
	                    "ありがとうございます！",
	                    MascotState.HAPPY
	            )
	    );

	    reactions.put(
	            "ボール遊び",
	            new PlayResult(
	                    "楽しいですね！",
	                    MascotState.HAPPY
	            )
	    );

	    reactions.put(
	            "音楽を聴く",
	            new PlayResult(
	                    "どんな曲を聴きますか？",
	                    MascotState.TALKING
	            )
	    );
	    
	    reactions.put(
	            "動画を見る(Youtube)",
	            new PlayResult(
	                    "どんな動画を見ますか？",
	                    MascotState.TALKING
	            )
	    );
	}

	public PlayResult react(String action) {

	    return reactions.getOrDefault(
	            action,
	            new PlayResult(
	                    "また遊びましょう！",
	                    MascotState.NORMAL
	            )
	    );
	}
}
