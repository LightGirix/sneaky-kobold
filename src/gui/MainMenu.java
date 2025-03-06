package gui;

import components.MyButton;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.text.Text;

public class MainMenu extends VBox {
	public static final String BGM = "music/mainmenu.mp3";
	private AudioClip bgmAudioClip;
	
	public MainMenu() {
		
		setAlignment(Pos.CENTER);
		setSpacing(30);
		
		Image img = new Image(ClassLoader.getSystemResource("bg.png").toExternalForm());

		BackgroundSize bgSize = new BackgroundSize(1792,1024,false,false,false,false);
		BackgroundImage bgImg = new BackgroundImage(img,
				BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				bgSize);
		BackgroundImage[] bgImgA = {bgImg};
		
		setBackground(new Background(bgImgA));
				
		Text title = new Text("SneakyKobold");
		title.setStyle("""
				-fx-font-size: 90px;
                -fx-fill: white;
                -fx-font-weight: bold;
                -fx-stroke: black;
                -fx-stroke-width: 2px;
                -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.7), 5, 0, 2, 2);
				""");
		
		Button play = new MyButton("Play");
		play.setStyle("""
				-fx-font-size: 50px;
				-fx-font-weight: bold;
                -fx-background-color: rgba(0, 0, 0, 0.5);
                -fx-text-fill: White;
                -fx-border-color: black;
                -fx-border-width: 2px;
                -fx-border-radius: 10px;
                -fx-padding: 0px 40px;
                -fx-background-radius: 10px;
                """);
		
		Button exit = new MyButton("Exit");
		exit.setStyle(
				"-fx-font-size: 40px; " +
				"-fx-font-weight: bold; " +
                "-fx-background-color: rgba(0, 0, 0, 0.5);" + 
                "-fx-text-fill: white; " +
                "-fx-border-color: black; " +
                "-fx-border-width: 2px; " +
                "-fx-border-radius: 10px; " +
                "-fx-padding: 0px 40px;" +
                "-fx-background-radius: 10px;");
		
		play.setOnMouseClicked(this::onPlayButtonHandler);
		exit.setOnMouseClicked(this::onExitButtonHandler);
		
		
		getChildren().addAll(title, play, exit);
		
		bgmAudioClip = new AudioClip(ClassLoader.getSystemResource(BGM).toExternalForm());
		bgmAudioClip.setVolume(0.1);
		bgmAudioClip.setCycleCount(AudioClip.INDEFINITE);
		bgmAudioClip.play();
		
	}
	
	private void onPlayButtonHandler(Event e) {
		getChildren().clear();
		getChildren().add(new LevelSelector(this));
	}
	
	private void onExitButtonHandler(Event e) {	
		Platform.exit();
	}
	
	public void stopBGM() {
		bgmAudioClip.stop();
	}
}
