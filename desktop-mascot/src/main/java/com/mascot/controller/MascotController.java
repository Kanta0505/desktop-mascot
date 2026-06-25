package com.mascot.controller;

import java.util.Optional;

import com.mascot.manager.ConversationManager;
import com.mascot.manager.PlayManager;
import com.mascot.manager.SpeechManager;
import com.mascot.model.ConversationResult;
import com.mascot.model.PlayResult;
import com.mascot.state.MascotState;
import com.mascot.state.MascotStateMachine;
import com.mascot.view.MascotView;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MascotController {

    private final MascotStateMachine fsm;
    private final SpeechManager speechManager;
    private final MascotView mascotView;
    private final Stage stage;
    private final ConversationManager conversationManager;
    private final PlayManager playManager;

    public MascotController(MascotStateMachine fsm,
                            SpeechManager speechManager,
                            MascotView mascotView,
                            Stage stage,
                            ConversationManager conversationManager,
                            PlayManager playManager) {
        this.fsm = fsm;
        this.speechManager = speechManager;
        this.mascotView = mascotView;
        this.stage = stage;
        this.conversationManager = conversationManager;
        this.playManager = playManager;
    }

    public void talk() {

        fsm.changeState(MascotState.TALKING);

        speechManager.speak(mascotView.getSpeechLabel());

        Timeline t = new Timeline(
                new KeyFrame(Duration.seconds(3),
                        e -> fsm.changeState(MascotState.NORMAL)
                )
        );
        t.play();
    }
    
    public void chat() {
    	
    	fsm.changeState(MascotState.INPUTTING);
    	
    	TextInputDialog dialog = new TextInputDialog();
    	
    	dialog.initOwner(stage);
    	dialog.setResizable(true);
    	
    	dialog.setTitle("会話");
    	dialog.setHeaderText("何を話しますか？");
    	
    	Optional<String> result = dialog.showAndWait();
    	
    	if (result.isEmpty()) {
    		fsm.changeState(MascotState.NORMAL);
    		return;
    	}
    	
    	String input = result.get();
    	
    	fsm.changeState(MascotState.THINKING);

    	Timeline thinkingTimeline =
    	    new Timeline(
    	        new KeyFrame(
    	            Duration.seconds(1),
    	            e -> {
    	            	
    	            	ConversationResult reply = conversationManager.generateResponse(input);

    	            	speechManager.chat(
    	            		    mascotView.getSpeechLabel(),
    	            		    reply.getMessage()
    	                );
    	            	
    	            	fsm.changeState(
    	            		    reply.getState()
    	            		);

    	                Timeline talkingTimeline =
    	                    new Timeline(
    	                        new KeyFrame(
    	                            Duration.seconds(3),
    	                            ev -> fsm.changeState(MascotState.NORMAL)
    	                        )
    	                    );

    	                talkingTimeline.play();
    	            }
    	        )
    	    );

    	thinkingTimeline.play();

    }
    
    public void play() {

        ChoiceDialog<String> dialog =
                new ChoiceDialog<>(
                        "なでる",
                        "なでる",
                        "つつく",
                        "餌をあげる",
                        "ボール遊び",
                        "音楽を聴く"
                );

        dialog.initOwner(stage);

        dialog.setTitle("遊ぶ");
        dialog.setHeaderText("何をしますか？");

        Optional<String> result = dialog.showAndWait();

        if (result.isEmpty()) {
            return;
        }

        String action = result.get();
        
        PlayResult playResult = playManager.react(action);

        fsm.changeState(
                playResult.getState()
        );
        
        speechManager.chat(mascotView.getSpeechLabel(), 
        					playResult.getMessage());

        Timeline t =
                new Timeline(
                        new KeyFrame(
                                Duration.seconds(3),
                                e -> fsm.changeState(MascotState.NORMAL)
                        )
                );

        t.play();
    }
}