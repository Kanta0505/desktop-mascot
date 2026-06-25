package com.mascot.view;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class MascotView {

    private Pane root;

    private ImageView imageView;

    private Label speechLabel;

    private Image normalImage;
    private Image happyImage;
    private Image sleepImage;
    private Image talkingImage;
    private Image thinkingImage;
    private Image inputtingImage;
    

    public MascotView() {

        normalImage = new Image(
                getClass().getResourceAsStream("/images/Normal.JPG"));

        happyImage = new Image(
                getClass().getResourceAsStream("/images/Happy.JPG"));

        sleepImage = new Image(
                getClass().getResourceAsStream("/images/Sleep.JPG"));
        
        talkingImage = new Image(
        		getClass().getResourceAsStream("/images/Talking.JPG"));

        thinkingImage = new Image(
                getClass().getResourceAsStream("/images/Thinking.JPG"));
        
        inputtingImage = new Image(
                getClass().getResourceAsStream("/images/Inputting.JPG"));

        imageView = new ImageView(normalImage);

        imageView.setFitWidth(250);
        imageView.setPreserveRatio(true);

        speechLabel = new Label();

        speechLabel.setVisible(false);

        speechLabel.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: black;" +
                "-fx-padding: 10;"
        );

        speechLabel.setLayoutX(10);
        speechLabel.setLayoutY(20);

        root = new Pane(
                imageView,
                speechLabel
        );
    }

    public void setHappyFace() {
        imageView.setImage(happyImage);
    }

    public void setNormalFace() {
        imageView.setImage(normalImage);
    }

    public void setSleepFace() {
        imageView.setImage(sleepImage);
    }

    public void setThinkingFace() {
        imageView.setImage(thinkingImage);
    }
    
    public void setInputtingFace() {
        imageView.setImage(inputtingImage);
    }

    public void setTalkingFace() {
        imageView.setImage(talkingImage);
    }

    public Pane getRoot() {
        return root;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public Label getSpeechLabel() {
        return speechLabel;
    }
}