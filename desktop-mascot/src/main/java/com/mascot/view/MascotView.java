package com.mascot.view;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class MascotView {

    private final Pane root = new Pane();

    // ===== Input UI =====
    private final TextField inputField = new TextField();   // YouTube用
    private final TextField cityField = new TextField();    // 天気用
    private final Button weatherButton = new Button("天気を見る");
    private final Button citySubmitButton = new Button("決定");

    // ===== Display =====
    private final ImageView imageView;
    private final Label speechLabel;

    // ===== Images =====
    private final Image normalImage;
    private final Image happyImage;
    private final Image sleepImage;
    private final Image talkingImage;
    private final Image thinkingImage;
    private final Image inputtingImage;
    private final Image sadImage;
    private final Image searchingImage;
    private final Image teachImage;

    public MascotView() {

        // ===== load images =====
        normalImage = load("/images/Normal.JPG");
        happyImage = load("/images/Happy.JPG");
        sleepImage = load("/images/Sleep.JPG");
        talkingImage = load("/images/Talking.JPG");
        thinkingImage = load("/images/Thinking.JPG");
        inputtingImage = load("/images/Inputting.JPG");
        sadImage = load("/images/Sad.JPG");
        searchingImage = load("/images/Searching.JPG");
        teachImage = load("/images/Teach.JPG");

        imageView = new ImageView(normalImage);
        imageView.setFitWidth(250);
        imageView.setPreserveRatio(true);

        speechLabel = new Label();
        speechLabel.setVisible(false);
        speechLabel.setStyle("""
                -fx-background-color: white;
                -fx-border-color: black;
                -fx-padding: 10;
        """);

        speechLabel.setLayoutX(10);
        speechLabel.setLayoutY(20);

        // ===== layout =====
        inputField.setLayoutX(10);
        inputField.setLayoutY(60);
        inputField.setPromptText("動画キーワード");

        cityField.setLayoutX(10);
        cityField.setLayoutY(100);
        cityField.setPromptText("都市名");

        weatherButton.setLayoutX(10);
        weatherButton.setLayoutY(140);

        citySubmitButton.setLayoutX(150);
        citySubmitButton.setLayoutY(100);

        // ===== initial state =====
        inputField.setVisible(false);
        cityField.setVisible(false);
        weatherButton.setVisible(false);
        citySubmitButton.setVisible(false);

        // ===== add all nodes once =====
        root.getChildren().addAll(
                imageView,
                speechLabel,
                inputField,
                cityField,
                weatherButton,
                citySubmitButton
        );
    }

    // ==================================================
    // UI control API（Controllerはこれだけ触る）
    // ==================================================

    public void showVideoInput() {
        inputField.setVisible(true);
        inputField.requestFocus();
    }

    public void hideVideoInput() {
        inputField.clear();
        inputField.setVisible(false);
    }

    public void showWeatherInput() {
        cityField.setVisible(true);
        weatherButton.setVisible(true);
        citySubmitButton.setVisible(true);
    }

    public void hideWeatherInput() {
        cityField.setVisible(false);
        weatherButton.setVisible(false);
        citySubmitButton.setVisible(false);
    }

    public String getCityText() {
        return cityField.getText();
    }

    public String getVideoQuery() {
        return inputField.getText();
    }

    // ==================================================
    // Face control
    // ==================================================

    public void setHappyFace() { imageView.setImage(happyImage); }
    public void setNormalFace() { imageView.setImage(normalImage); }
    public void setSleepFace() { imageView.setImage(sleepImage); }
    public void setThinkingFace() { imageView.setImage(thinkingImage); }
    public void setInputtingFace() { imageView.setImage(inputtingImage); }
    public void setTalkingFace() { imageView.setImage(talkingImage); }
    public void setSadFace() { imageView.setImage(sadImage); }
    public void setSearchingFace() { imageView.setImage(searchingImage); }
    public void setTeachFace() { imageView.setImage(teachImage); }
    public void setCooldownFace() { imageView.setImage(normalImage);}

    // ==================================================
    // Getter
    // ==================================================

    public Pane getRoot() {
        return root;
    }

    public Label getSpeechLabel() {
        return speechLabel;
    }

    public TextField getInputField() {
        return inputField;
    }

    public TextField getCityField() {
        return cityField;
    }
    
    public ImageView getImageView() {
        return imageView;
    }

    public Button getWeatherButton() {
        return weatherButton;
    }

    public Button getCitySubmitButton() {
        return citySubmitButton;
    }

    // ==================================================
    // helper
    // ==================================================

    private Image load(String path) {
        return new Image(getClass().getResourceAsStream(path));
    }
}