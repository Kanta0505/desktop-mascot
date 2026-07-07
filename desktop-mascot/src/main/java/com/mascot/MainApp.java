package com.mascot;

import javafx.application.Application;
import javafx.application.HostServices;
import javafx.scene.Scene;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.util.Random;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.mascot.api.NewsApiClient;
import com.mascot.controller.MascotController;
import com.mascot.manager.ConversationManager;
import com.mascot.manager.JankenManager;
import com.mascot.manager.MovementManager;
import com.mascot.manager.PlayManager;
import com.mascot.manager.RandomActionManager;
import com.mascot.manager.RssFeedManager;
import com.mascot.manager.SpeechManager;
import com.mascot.model.SearchMode;
import com.mascot.service.BrowserService;
import com.mascot.service.DailyMessageService;
import com.mascot.service.InformationService;
import com.mascot.service.NewsService;
import com.mascot.service.RssService;
import com.mascot.service.WeatherService;
// import com.mascot.repository.DailyMessageRepository;
// import com.mascot.repository.TodayMessageRepository;
import com.mascot.state.MascotState;
import com.mascot.state.MascotStateMachine;
import com.mascot.view.MascotView;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;

public class MainApp extends Application {

    private SpeechManager speechManager;
    private MovementManager movementManager;
    private ConversationManager conversationManager;
    private PlayManager playManager;
    private JankenManager jankenManager;
    private RandomActionManager randomActionManager;
    private RssFeedManager rssFeedManager;
    
    private InformationService informationService;
    private BrowserService browserService;
    private WeatherService weatherService;
    private NewsService newsService; 
    private RssService rssService;
    
    private NewsApiClient newsApiClient;
    
    private SearchMode searchMode;
    
    /*
    private final InformationManager informationManager = new InformationManager(
    				todayMessageRepository, dailyMessageRepository);
    				*/
    
    private final Random random = new Random();
    
    private ConfigurableApplicationContext context;
    
    private static final int RANDOM_ACTION_MIN = 30;
    private static final int RANDOM_ACTION_MAX = 60;
    
    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void init() {
    	context = SpringApplication.run(MascotApplication.class, new String[] {});
    	
    	speechManager = context.getBean(SpeechManager.class);
    	movementManager = context.getBean(MovementManager.class);
    	conversationManager = context.getBean(ConversationManager.class);
    	playManager = context.getBean(PlayManager.class);
    	jankenManager = context.getBean(JankenManager.class);
    	randomActionManager = context.getBean(RandomActionManager.class);
    	rssFeedManager = context.getBean(RssFeedManager.class);
    	
    	informationService = context.getBean(InformationService.class);
    	browserService = context.getBean(BrowserService.class);
    	weatherService = context.getBean(WeatherService.class);
    	newsService = context.getBean(NewsService.class);
    	rssService = context.getBean(RssService.class);
    	newsApiClient = context.getBean(NewsApiClient.class);
    }
    
    @Override
    public void start(Stage stage) {
    	
    	DailyMessageService dailyMessageService = 
    			context.getBean(DailyMessageService.class);
    	
    	InformationService informationService = 
    			context.getBean(InformationService.class);

        MascotView mascotView = new MascotView();
        MascotStateMachine fsm =
                new MascotStateMachine(mascotView, movementManager);
        
        HostServices hostServices = getHostServices();

        browserService.setHostServices(hostServices);

        MascotController controller =
                new MascotController(fsm, speechManager, 
                		mascotView, stage, conversationManager, 
                		playManager, jankenManager, 
                		randomActionManager, rssFeedManager, informationService,
                		browserService, weatherService,
                		newsService, newsApiClient, hostServices,
                		rssService, searchMode);

        ImageView imageView = mascotView.getImageView();
        Pane root = mascotView.getRoot();
        controller.initInputHandler();
        controller.initWeatherInputHandler();

        // =========================
        // Movement（全部委譲）
        // =========================
        movementManager.init(stage, imageView);
        movementManager.enableDrag();

        fsm.changeState(MascotState.NORMAL);
        
        speechManager.chat(
        		mascotView.getSpeechLabel(), 
        		speechManager.getStartMessage());

        // =========================
        // 自動発話
        // =========================
        Timeline speechTimeline =
                new Timeline(
                    new KeyFrame(
                        Duration.seconds(15),
                        event -> {

                            if (fsm.getState() == MascotState.NORMAL) {
                                controller.talk();
                            }
                        }
                    )
                );

            speechTimeline.setCycleCount(Timeline.INDEFINITE);
            speechTimeline.play();
            
        // =========================
        // ランダム行動
        // =========================
        scheduleRandomAction(controller, fsm);

        // =========================
        // スリープタイマー
        // =========================
        	Timeline sleepTimeline = 
        			new Timeline(
        					new KeyFrame(
        							Duration.seconds(90),
        							e -> {
        								if(fsm.getState() == MascotState.NORMAL) {
        									fsm.changeState(MascotState.SLEEPING);
        								}
        							}
        						)
        					);
        	
        	sleepTimeline.setCycleCount(1);
        	sleepTimeline.play();
        	
            // =========================
            // スリープタイマー
            // =========================
        	Runnable resetSleepTimer = () -> {
        		sleepTimeline.stop();
        		sleepTimeline.playFromStart();
        	};
        	
        	imageView.setOnMouseClicked(event -> {
        		if (fsm.getState() == MascotState.SLEEPING) {
        			fsm.changeState(MascotState.NORMAL);
        		}
        		
        		resetSleepTimer.run();
        	});

        // =========================
        // メニュー
        // =========================
        ContextMenu contextMenu = new ContextMenu();

        MenuItem alwaysOnTopItem = new MenuItem("最前面表示 OFF");
        MenuItem talkItem = new MenuItem("話す");
        MenuItem chatItem = new MenuItem("会話する");
        MenuItem playItem = new MenuItem("遊ぶ");
        MenuItem informationItem = new MenuItem("情報");
        MenuItem exitItem = new MenuItem("終了");

        contextMenu.getItems().addAll(
                alwaysOnTopItem,
                talkItem,
                chatItem,
                playItem,
                informationItem,
                exitItem
        );
        
        // =========================
        // 遊ぶ
        // =========================
        playItem.setOnAction(event -> controller.play());

        alwaysOnTopItem.setOnAction(event -> {
            boolean current = stage.isAlwaysOnTop();
            stage.setAlwaysOnTop(!current);
            stage.toFront();

            alwaysOnTopItem.setText(
                    stage.isAlwaysOnTop()
                            ? "最前面表示 OFF"
                            : "最前面表示 ON"
            );
        });
        
        chatItem.setOnAction(event -> controller.chat());

        exitItem.setOnAction(event -> stage.close());

        talkItem.setOnAction(event -> controller.talk());
        
        informationItem.setOnAction(event -> controller.information());

        imageView.setOnContextMenuRequested(event ->
                contextMenu.show(imageView,
                        event.getScreenX(),
                        event.getScreenY())
        );

        // =========================
        // Scene
        // =========================
        Scene scene = new Scene(root);
        scene.setFill(Color.TRANSPARENT);

        stage.setTitle("Desktop Mascot Start");
        stage.setScene(scene);
        stage.initStyle(StageStyle.TRANSPARENT);
        stage.setAlwaysOnTop(true);
        stage.show();
    }
    
    private void scheduleRandomAction(
    		MascotController controller,
    		MascotStateMachine fsm) {
    	
    	// ランダムアクションの時間
    	int seconds =
    	        random.nextInt(RANDOM_ACTION_MAX - RANDOM_ACTION_MIN + 1)
    	        + RANDOM_ACTION_MIN;
    	
    	// デバッグ用秒数表示
    	System.out.println(
    	        "次のランダム行動まで "
    	        + seconds
    	        + " 秒");
    	
        Timeline timeline =
                new Timeline(
                        new KeyFrame(
                                Duration.seconds(seconds),
                                event -> {

                                    if (fsm.getState() == MascotState.NORMAL) {
                                        controller.randomAction();
                                    }

                                    // 次回のタイマーを作る
                                    scheduleRandomAction(controller, fsm);
                                }));

        timeline.setCycleCount(1);
        timeline.play();
    }
    
    @Override
    public void stop() {
    	
    	if(context != null) {
    		context.close();
    	}
    }
}