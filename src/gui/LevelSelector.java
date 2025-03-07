package gui;

import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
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
		
		addLevel(1, "Forest Clearing 1", "maps/1.txt");
		addLevel(2, "Forest Clearing 2", "maps/2.txt");
		addLevel(3, "Forest Chasm", "maps/3.txt");
		addLevel(4, "Forest Labyrinth", "maps/4.txt");
		addLevel(5, "Forest Lush Cave", "maps/5.txt");
		
		getChildren().add(a);
	}
	
	private void addLevel(int level, String description, String mapUrl) {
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
				-fx-font-size: 40px;
                -fx-fill: white;
                -fx-font-weight: bold;
                -fx-stroke: black;
                -fx-stroke-width: 1px;
				""");
		
		Label desc = new Label(description);
		desc.setStyle("""
				-fx-font-size: 20px;
                -fx-fill: white;
				""");
		
		AnchorPane.setTopAnchor(desc, 50.0);
		AnchorPane.setLeftAnchor(desc, -30.0);
		
		box.getChildren().addAll(text, desc);
		
		AudioClip hoverSound = new AudioClip(ClassLoader.getSystemResource(HOVER_SFX).toExternalForm());
		
		box.setOnMouseEntered((_) -> {
			box.setCursor(Cursor.HAND);
			hoverSound.play();
		});
		
		
		box.setOnMouseClicked((_) -> onSelectHandler(mapUrl));
		
		AnchorPane.setTopAnchor(text, 0.0);
		AnchorPane.setLeftAnchor(text, -30.0);
		
		container.getChildren().add(box);
	}
	
	private void onSelectHandler(String mapUrl) {
		mainMenu.getChildren().clear();
		mainMenu.getChildren().add(new CharacterSelector(mainMenu, mapUrl));
	}
	
}
