package com.mascot.manager;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.ImageView;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.mascot.state.MascotState;

@Service
public class MovementManager {

    private Stage stage;
    private ImageView imageView;

    private double mouseX;
    private double mouseY;

    private final Random random = new Random();

    private TranslateTransition floatAnimation;
    private Timeline moveTimeline;

    // =========================
    // 初期化
    // =========================
    public void init(Stage stage, ImageView imageView) {
        this.stage = stage;
        this.imageView = imageView;
    }

    // =========================
    // ドラッグ（常に有効だが状態制御あり）
    // =========================
    public void enableDrag() {

        imageView.setOnMousePressed(event -> {
            mouseX = event.getScreenX() - stage.getX();
            mouseY = event.getScreenY() - stage.getY();
        });

        imageView.setOnMouseDragged(event -> {
            stage.setX(event.getScreenX() - mouseX);
            stage.setY(event.getScreenY() - mouseY);
        });
    }

    // =========================
    // FSM制御（ここが本体）
    // =========================
    public void applyState(MascotState state) {

        switch (state) {

            case NORMAL -> startNormalMode();
            case HAPPY -> startHappyMode();
            case TALKING -> startTalkingMode();
            case SLEEPING -> startSleepingMode();
        }
    }

    // =========================
    // NORMAL（自律モード）
    // =========================
    private void startNormalMode() {
        startFloatAnimation();
        startRandomMove();
    }

    // =========================
    // HAPPY
    // =========================
    private void startHappyMode() {
        startFloatAnimation();
        stopMove();
    }

    // =========================
    // TALKING（停止）
    // =========================
    private void startTalkingMode() {
        stopFloatAnimation();
        stopMove();
    }

    // =========================
    // SLEEPING（停止）
    // =========================
    private void startSleepingMode() {
        stopFloatAnimation();
        stopMove();
    }

    // =========================
    // ランダム移動
    // =========================
    private void startRandomMove() {

    	if (moveTimeline != null) {
    	    moveTimeline.stop();
    	}

        moveTimeline = new Timeline(
                new KeyFrame(Duration.seconds(5), event -> {

                    double moveX = random.nextInt(201) - 100;

                    double nextX = stage.getX() + moveX;

                    Rectangle2D screenBounds =
                            Screen.getPrimary().getVisualBounds();

                    double maxX = screenBounds.getWidth() - stage.getWidth();

                    nextX = Math.max(0, Math.min(nextX, maxX));

                    stage.setX(nextX);
                })
        );

        moveTimeline.setCycleCount(Timeline.INDEFINITE);
        moveTimeline.play();
    }

    private void stopMove() {
        if (moveTimeline != null) {
            moveTimeline.stop();
            moveTimeline = null;
        }
    }

    // =========================
    // ふわふわ
    // =========================
    private void startFloatAnimation() {
    	stopFloatAnimation();

        floatAnimation = new TranslateTransition(Duration.seconds(2), imageView);

        floatAnimation.setFromY(0);
        floatAnimation.setToY(-20);
        floatAnimation.setCycleCount(TranslateTransition.INDEFINITE);
        floatAnimation.setAutoReverse(true);
        floatAnimation.play();
    }

    private void stopFloatAnimation() {
        if (floatAnimation != null) {
            floatAnimation.stop();
            floatAnimation = null;
        }
    }
}