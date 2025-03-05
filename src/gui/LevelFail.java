package gui;

import Application.Main;
import components.MyButton;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class LevelFail extends VBox {
	public LevelFail(GameUI gameUI) {
		super();
		setAlignment(Pos.CENTER);
		setMaxHeight(300);
		setMaxWidth(600);
		setSpacing(20);
		
		setStyle(
            "-fx-background-color: rgba(0, 0, 0, 0.8);" + 
            "-fx-border-color: black; " +
            "-fx-border-width: 2px; " +
            "-fx-border-radius: 10px; " +
            "-fx-padding: 0px 40px;" +
            "-fx-background-radius: 10px;");
		
		Text title = new Text("Level Failed");
		title.setStyle("""
				-fx-font-size: 60px;
                -fx-fill: white;
                -fx-font-weight: bold;
                -fx-stroke: black;
                -fx-stroke-width: 2px;
                -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.7), 5, 0, 2, 2);
				""");
		
		HBox hBox = new HBox();
		hBox.setSpacing(20);
		hBox.setAlignment(Pos.CENTER);
		
		Button Restart = new MyButton("Restart");
		Restart.setStyle(
				"-fx-font-size: 30px; " +
				"-fx-font-weight: bold; " +
                "-fx-background-color: rgba(255, 255, 255, 0.5);" + 
                "-fx-text-fill: white; " +
                "-fx-border-color: white; " +
                "-fx-border-width: 2px; " +
                "-fx-border-radius: 10px; " +
                "-fx-padding: 0px 40px;" +
                "-fx-background-radius: 10px;");
		Button mainMenu = new MyButton("Main Menu");
		mainMenu.setStyle(
				"-fx-font-size: 30px; " +
				"-fx-font-weight: bold; " +
				"-fx-background-color: rgba(255, 255, 255, 0.5);" + 
                "-fx-text-fill: white; " +
                "-fx-border-color: white; " +
                "-fx-border-width: 2px; " +
                "-fx-border-radius: 10px; " +
                "-fx-padding: 0px 40px;" +
                "-fx-background-radius: 10px;");
		
		Restart.setOnMouseClicked((e) -> {
			gameUI.restartGame();
		});
		
		mainMenu.setOnMouseClicked((e) -> {
			gameUI.stopBGM();
			Main.changeScene(new MainMenu());
		});
		
		hBox.getChildren().addAll(Restart, mainMenu);
		
		
		getChildren().addAll(title, hBox);
		setVisible(false);
	}
	
	public void show() {
		setVisible(true);
	}
}
