package gui;

import Application.Main;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.media.AudioClip;
import logic.GameLogic;
import unit.player.PlayerUnit;

public class GameUI extends StackPane {
	public static final String BGM = "music/game.mp3";
	public static final String FAIL = "sfx/fail.mp3";
	public static final String COMPLETED = "sfx/completed.mp3";
	
	public AudioClip bgmNode;
	
	private MapPane mapPane;
	private InfoSidebar infoSidebar;
	private LevelCompleted levelCompleted;
	private LevelFail levelFailed;
	private GameMenu gameMenu;
	private PlayerUnit playerUnit;
	private String mapUrl;
	
	public GameUI() {
//    	borderPane.setPrefSize(400, 400);
		
		BorderPane borderPane = new BorderPane();
    	
    	mapPane = new MapPane(this);
    	borderPane.setCenter(mapPane);
    	
    	infoSidebar = new InfoSidebar();
    	borderPane.setLeft(infoSidebar);
    	
    	ControlSidebar cb = new ControlSidebar();
    	borderPane.setRight(cb);
    	
    	levelCompleted = new LevelCompleted(this);
    	levelFailed = new LevelFail(this);
    	gameMenu = new GameMenu(this);
    	
    	getChildren().addAll(borderPane, gameMenu, levelFailed, levelCompleted);
    	
    	setOnKeyPressed((KeyEvent e) -> {
    		if (e.getCode().equals(KeyCode.ESCAPE)) {
    			if (gameMenu.isVisible()) {
    				gameMenu.hide();
    			} else {
    				gameMenu.show();
    			}
    		}
    	});
    	
    	bgmNode = new AudioClip(ClassLoader.getSystemResource(BGM).toExternalForm());
		bgmNode.setVolume(0.2);
		bgmNode.setCycleCount(AudioClip.INDEFINITE);
		bgmNode.play();
	}
	
	public void startGame(String mapUrl, PlayerUnit playerUnit) {
		this.mapUrl = mapUrl;
		this.playerUnit = playerUnit;
		GameLogic.getInstance().startGame(this, mapPane, mapUrl, playerUnit);
		mapPane.mapSetCenter();
		
		infoSidebar.setupUI();
	}
	
	public void restartGame() {
		stopBGM();
		
		GameUI gameUINew = new GameUI();
		Main.changeScene(gameUINew);
		gameUINew.startGame(mapUrl, playerUnit.clone());
	}
	
	public void handleLevelCompleted() {
		AudioClip completedAudio = new AudioClip(ClassLoader.getSystemResource(COMPLETED).toExternalForm());
		completedAudio.setVolume(0.5);
		completedAudio.play();
		levelCompleted.show();
	}
	
	public void handleLevelFail() {
		AudioClip failAudio = new AudioClip(ClassLoader.getSystemResource(FAIL).toExternalForm());
		failAudio.play();
		levelFailed.show();
	}
	
	public void showGameMenu() {
		gameMenu.show();
	}
	
	public void hideGameMenu() {
		gameMenu.hide();
	}
	
	public void stopBGM() {
		bgmNode.stop();
	}

	public PlayerUnit getPlayerUnit() {
		return playerUnit;
	}
	
	
}
