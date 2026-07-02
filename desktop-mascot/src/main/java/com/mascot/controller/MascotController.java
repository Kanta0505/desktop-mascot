package com.mascot.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

import com.mascot.manager.ConversationManager;
import com.mascot.manager.JankenManager;
import com.mascot.manager.PlayManager;
import com.mascot.manager.RandomActionManager;
import com.mascot.manager.SpeechManager;
import com.mascot.model.ConversationResult;
import com.mascot.model.InformationResult;
import com.mascot.model.PlayResult;
import com.mascot.model.RandomAction;
import com.mascot.service.BrowserService;
import com.mascot.service.InformationService;
import com.mascot.service.WeatherService;
import com.mascot.state.MascotState;
import com.mascot.state.MascotStateMachine;
import com.mascot.view.MascotView;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.TextField;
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
    private final JankenManager jankenManager;
    private final RandomActionManager randomActionManager;
    private final InformationService informationService;
    private final BrowserService browserService;
    private final WeatherService weatherService;

    public MascotController(MascotStateMachine fsm,
                            SpeechManager speechManager,
                            MascotView mascotView,
                            Stage stage,
                            ConversationManager conversationManager,
                            PlayManager playManager,
                            JankenManager jankenManager,
                            RandomActionManager randomActionManager,
                            InformationService informationService,
                            BrowserService browserService,
                            WeatherService weatherService) {
    	
        this.fsm = fsm;
        this.speechManager = speechManager;
        this.mascotView = mascotView;
        this.stage = stage;
        this.conversationManager = conversationManager;
        this.playManager = playManager;
        this.jankenManager = jankenManager;
        this.randomActionManager = randomActionManager;
        this.informationService = informationService;
        this.browserService = browserService;
        this.weatherService = weatherService;
    }
    
    public void init() {
    	
    	mascotView.getWeatherButton().setOnAction(e -> {
    		startWeatherFlow();
    	});
    	
    	mascotView.getCityField().setOnAction(e -> {
    		
    		String city = mascotView.getCityField().getText();
    		
    		mascotView.getCityField().clear();
    		mascotView.getCityField().setVisible(false);
    		handleWeather(city);
    	});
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
                        "音楽を聴く",
                        "動画を見る(Youtube)",
                        "じゃんけん"
                );

        dialog.initOwner(stage);
        dialog.setTitle("遊ぶ");
        dialog.setHeaderText("何をしますか？");

        Optional<String> result = dialog.showAndWait();

        if (result.isEmpty()) {
            return;
        }

        String action = result.get();
        
        // ========================= 
        // じゃんけんは専用処理 
        // ========================= 
        if (action.equals
        		("じゃんけん")) { 
        			playJanken(); 
        			return; 
        		} 
        
        // ========================= 
        // 動画を見る 
        // =========================         
        if (action.equals("動画を見る(Youtube)")) {
        	startVideoFlow();
        	return;
        }
        
        // ========================= 
        // 通常の遊び 
        // ========================= 
        
        PlayResult playResult = playManager.react(action);

       showResult(playResult.getMessage(), playResult.getState());
        
    }
    
    private void playJanken() {
    	 ChoiceDialog<String> dialog =
    			 new ChoiceDialog<>(
    					 "グー",
    					 "グー",
    					 "チョキ",
    					 "パー");
    	 
    	 dialog.initOwner(stage);
    	 dialog.setTitle("じゃんけん");
    	 dialog.setHeaderText("出す手を選んでください");
    	 
    	 Optional<String> result = dialog.showAndWait();
    	 
    	 if (result.isEmpty()) {
    		 return;
    	 }
    	 
    	 PlayResult playResult = jankenManager.play(result.get());
    	 
    	 showResult(
    		        playResult.getMessage(),
    		        playResult.getState());
    	 
    }
    
    public void information() {
    	
    	ChoiceDialog<String> dialog =
                new ChoiceDialog<>(
                		"今日の一言",
                		"今日の一言",
                        "天気",
                        "ニュース",
                        "RSS",
                        "Google検索"
                );
    
    	dialog.initOwner(stage);
        dialog.setTitle("情報");
        dialog.setHeaderText("何を調べますか？");

        Optional<String> result = dialog.showAndWait();

        if (result.isEmpty()) {
            return;
        }

        String action = result.get();
        
        if (action.equals("天気")) {
    		
        	startWeatherFlow();
        	
        	return;
        	}
    	
    	InformationResult informationResult =
    	        informationService.getInformation(action);
    	
    	showResult(informationResult.getMessage(), 
    				informationResult.getState());
        
    }
  
    private void startVideoFlow() {
    	
    	fsm.changeState(MascotState.INPUTTING);
    	
    	speechManager.chat(mascotView.getSpeechLabel(), 
    						"どんな動画を見ますか？"
    			);
    	TextField inputField = mascotView.getInputField();
    	
    	inputField.clear();
    	inputField.setVisible(true);
    	inputField.requestFocus();
    }
    
    public void initVideoInputHandler() {
    	
    	TextField inputField = mascotView.getInputField();
    	
    	inputField.setOnAction(event -> {
    		
    		String query = inputField.getText();
    		
    		inputField.clear();
    		inputField.setVisible(false);
    		
    		handleVideoSearch(query);
    	});
    }
    
    private void handleVideoSearch(String query) {
    	
    	if (query == null || query.isBlank()) {
    		speechManager.chat(mascotView.getSpeechLabel(), 
    							"検索するキーワードを入力してください");
    		
    		fsm.changeState(MascotState.NORMAL);
    		return;
    	}
    	fsm.changeState(MascotState.SEARCHING);
    	
    	speechManager.chat(mascotView.getSpeechLabel(), 
    						"Youtubeで探しますね！");
    	
    	Timeline timeline = 
    			new Timeline(
    					new KeyFrame(
    							Duration.seconds(1),
    							event -> {
    								
    								openYoutube(query);
    								
    								fsm.changeState(MascotState.NORMAL);
    							}
    						)
    					);
    	timeline.play();
    }
    
    
    private void openYoutube(String query) {
    	
    	try {
    		String url = 
    				"https://www.youtube.com/results?search_query=" +
    			            URLEncoder.encode(query, StandardCharsets.UTF_8);
    		
    		browserService.openBrowser(url);
    		
    	} catch (Exception e){
    		e.printStackTrace();
    	}
    }
    
    public void randomAction() {
    	
    	System.out.println("Random Action!");
    	
    	if (fsm.getState() != MascotState.NORMAL) {
    	    return;
    	}
    	
    	RandomAction action = randomActionManager.getRandomAction();

    	showResult(
    	        action.getMessage(),
    	        action.getState());
    }
    
    private void showResult(String message, MascotState state) {

        fsm.changeState(state);

        speechManager.chat(mascotView.getSpeechLabel(), message);

        Timeline timeline = new Timeline(
            new KeyFrame(Duration.seconds(3), e -> {

                fsm.changeState(MascotState.COOLDOWN);

                Timeline cooldown = new Timeline(
                    new KeyFrame(Duration.seconds(1), ev -> {
                        fsm.changeState(MascotState.NORMAL);
                    })
                );
                cooldown.play();
            })
        );

        timeline.play();
    }
    
    private void startWeatherFlow() {

        fsm.changeState(MascotState.INPUTTING);

        TextField cityField = mascotView.getCityField();
        Button submitButton = mascotView.getCitySubmitButton();

        cityField.clear();
        cityField.setVisible(true);

        submitButton.setVisible(true); // ←これが抜けてる

        cityField.requestFocus();

        speechManager.chat(
            mascotView.getSpeechLabel(),
            "都市名を入力してください"
        );
    }
    
    public void initWeatherInputHandler() {

        TextField cityField = mascotView.getCityField();
        Button submitButton = mascotView.getCitySubmitButton();

        Runnable submitAction = () -> {
        	
        	System.out.println("CLICKED");

            String city = cityField.getText();

            cityField.clear();
            cityField.setVisible(false);
            submitButton.setVisible(false);

            handleWeather(city);
        };

        // Enterキー
        cityField.setOnAction(e -> submitAction.run());

        // ボタン
        submitButton.setOnAction(e -> submitAction.run());
    }
    
    private void handleWeather(String city) {

        if (city == null || city.isBlank()) {
            speechManager.chat(
                mascotView.getSpeechLabel(),
                "都市名が入力されていません"
            );
            System.out.println("handleWeather called: " + city);
            return;
        }

        fsm.changeState(MascotState.THINKING);

        Timeline t = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> {

                String result = weatherService.getWeather(city);

                speechManager.chat(
                    mascotView.getSpeechLabel(),
                    result
                );

                fsm.changeState(MascotState.NORMAL);
            })
        );

        t.play();
    }
    
}