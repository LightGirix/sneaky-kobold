package gui;

import Application.Main;
import components.MyButton;
import javafx.animation.Interpolator;
import javafx.animation.ScaleTransition;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.text.Text;
import javafx.util.Duration;

import unit.player.*;

public class CharacterSelector extends VBox {
	private HBox container;
	private String mapUrl;
	private MainMenu mainMenu;
	
	public CharacterSelector(MainMenu mainMenu, String mapUrl) {
		super();
		this.mainMenu = mainMenu;
		this.mapUrl = mapUrl;
		setAlignment(Pos.TOP_CENTER);
		
		Text title = new Text("Select Kobold");
		title.setStyle("""
				-fx-font-size: 70px;
                -fx-fill: white;
                -fx-font-weight: bold;
                -fx-stroke: black;
                -fx-stroke-width: 2px;
                -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.7), 5, 0, 2, 2);
				""");
		
		getChildren().add(title);
		setSpacing(50);
		
		container = new HBox();
		container.setSpacing(20);
		container.setAlignment(Pos.CENTER);
		
		getChildren().add(container);
		
		addCard(new Verdant());
		addCard(new Crimson());
		addCard(new Azure());

	}
	
	private void addCard(PlayerUnit playerUnit) {
		Button card = new MyButton("");
		
		Image img = new Image(ClassLoader.getSystemResource(playerUnit.getCharacterCardUrl()).toExternalForm());

		BackgroundSize bgSize = new BackgroundSize(310,500,false,false,false,false);
		BackgroundImage bgImg = new BackgroundImage(img,
				BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				bgSize);
		BackgroundImage[] bgImgA = {bgImg};
		
		card.setBackground(new Background(bgImgA));
		card.setPrefHeight(500);
		card.setPrefWidth(310);
		card.setStyle("""
                -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.6), 10, 0, 4, 4);
				""");
				
		ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(100), card);
        scaleTransition.setFromX(1);
        scaleTransition.setFromY(1);
        scaleTransition.setToX(1.05);
        scaleTransition.setToY(1.05);
        scaleTransition.setInterpolator(Interpolator.EASE_BOTH);
		
        ScaleTransition scaleTransitionBack = new ScaleTransition(Duration.millis(100), card);
		scaleTransitionBack.setFromX(1.05);   
		scaleTransitionBack.setFromY(1.05);
		scaleTransitionBack.setToX(1);
		scaleTransitionBack.setToY(1);
		scaleTransitionBack.setInterpolator(Interpolator.EASE_BOTH);
		
		card.setOnMouseEntered((e) -> {
			scaleTransition.play();
		});
		
		card.setOnMouseExited((e) -> {
			scaleTransitionBack.play();
		});
		
		card.setOnMouseClicked((e) -> {
			GameUI gameUI = new GameUI();
			Main.changeScene(gameUI);
			gameUI.startGame(mapUrl, playerUnit);
			mainMenu.stopBGM();
		});
		
		container.getChildren().add(card);
	}
		
}
