package gui;

import Application.Main;
import components.MyButton;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class GameMenu extends VBox {
	public GameMenu(GameUI gameUI) {
		super();
		setAlignment(Pos.CENTER);
		setMaxHeight(400);
		setMaxWidth(500);
		setSpacing(20);
		
		setStyle(
            "-fx-background-color: rgba(0, 0, 0, 0.8);" + 
            "-fx-border-color: black; " +
            "-fx-border-width: 2px; " +
            "-fx-border-radius: 10px; " +
            "-fx-padding: 0px 40px;" +
            "-fx-background-radius: 10px;");
		
		Text title = new Text("Game Menu");
		title.setStyle("""
				-fx-font-size: 60px;
                -fx-fill: white;
                -fx-font-weight: bold;
                -fx-stroke: black;
                -fx-stroke-width: 2px;
                -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.7), 5, 0, 2, 2);
				""");
		
		Button resume = new MyButton("Resume");
		resume.setStyle(
				"-fx-font-size: 30px; " +
				"-fx-font-weight: bold; " +
                "-fx-background-color: rgba(255, 255, 255, 0.5);" + 
                "-fx-text-fill: white; " +
                "-fx-border-color: white; " +
                "-fx-border-width: 2px; " +
                "-fx-border-radius: 10px; " +
                "-fx-padding: 0px 40px;" +
                "-fx-background-radius: 10px;");
		
		Button restart = new MyButton("Restart");
		restart.setStyle(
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
		
		resume.setOnMouseClicked((e) -> {
			hide();
			gameUI.requestFocus();
		});
		
		restart.setOnMouseClicked((e) -> {
			gameUI.restartGame();
		});
		
		mainMenu.setOnMouseClicked((e) -> {
			gameUI.stopBGM();
			Main.changeScene(new MainMenu());
		});
		
		getChildren().addAll(title, resume, restart, mainMenu);
		hide();
	}
	
	public void show() {
		setVisible(true);
	}
	
	public void hide() {
		setVisible(false);
	}
}
