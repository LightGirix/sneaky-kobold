package gui;

import javafx.event.Event;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.text.Text;

public class LevelSelector extends VBox {
	public static final String HOVER_SFX = "sfx/hover.wav";
	
	private VBox container;
	private MainMenu mainMenu;
	
	public LevelSelector(MainMenu mainMenu) {
		this.mainMenu = mainMenu;
		setAlignment(Pos.TOP_CENTER);
		
		Text title = new Text("Select Level");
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
		
		ScrollPane a = new ScrollPane();
		a.setMaxWidth(600);
		a.setFitToWidth(true);
		a.setPrefHeight(600);
		a.setStyle(
            "-fx-background-color: transparent; " +
                    "-fx-border-color: transparent; " +
                    "-fx-vbar-policy: always; " +
                    "-fx-background: transparent;"
                );
	
		
		container = new VBox();
		container.setSpacing(20);
		container.setStyle("""
				-fx-background-color: rgba(0, 0, 0, 0);
				""");
		
		container.setAlignment(Pos.TOP_CENTER);
		
		a.setContent(container);
		
		addLevel(1, "maps/1.txt");
		addLevel(2, "maps/2.txt");
		addLevel(3, "maps/3.txt");
		addLevel(4, "maps/4.txt");
		addLevel(5, "maps/5.txt");
		
		getChildren().add(a);
	}
	
	private void addLevel(int level, String mapUrl) {
		AnchorPane box = new AnchorPane();
		box.setPrefHeight(150);
		box.setMaxWidth(500);
		box.setStyle("""
                -fx-background-color: rgba(0, 0, 0, 0.5);
                -fx-border-color: black;
                -fx-border-width: 2px;
                -fx-border-radius: 10px;
                -fx-padding: 0px 40px;
                -fx-background-radius: 10px;
                """);
		
		Text text = new Text("Level " + level);
		text.setStyle("""
				-fx-font-size: 35px;
                -fx-fill: white;
                -fx-font-weight: bold;
                -fx-stroke: black;
                -fx-stroke-width: 1px;
                -fx-padding: 0px 0px;
				""");
		box.getChildren().add(text);
		
		AudioClip hoverSound = new AudioClip(ClassLoader.getSystemResource(HOVER_SFX).toExternalForm());
		
		box.setOnMouseEntered((e) -> {
			box.setCursor(Cursor.HAND);
			hoverSound.play();
		});
		
		
		box.setOnMouseClicked((e) -> onSelectHandler(mapUrl));
		
		AnchorPane.setTopAnchor(text, 0.0);
		AnchorPane.setLeftAnchor(text, -30.0);
		
		container.getChildren().add(box);
	}
	
	private void onSelectHandler(String mapUrl) {
		mainMenu.getChildren().clear();
		mainMenu.getChildren().add(new CharacterSelector(mainMenu, mapUrl));
	}
	
}
