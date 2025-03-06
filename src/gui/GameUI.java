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
	
	private AudioClip bgmAudioClip;
	
	private MapPane mapPane;
	private InfoSidebar infoSidebar;
	private ControlSidebar controlSidebar;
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
    	
    	controlSidebar = new ControlSidebar();
    	borderPane.setRight(controlSidebar);
    	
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
    	
    	bgmAudioClip = new AudioClip(ClassLoader.getSystemResource(BGM).toExternalForm());
    	bgmAudioClip.setVolume(0.2);
    	bgmAudioClip.setCycleCount(AudioClip.INDEFINITE);
    	bgmAudioClip.play();
	}
	
	public void startGame(String mapUrl, PlayerUnit playerUnit) {
		this.mapUrl = mapUrl;
		this.playerUnit = playerUnit;
		GameLogic.getInstance().startGame(this, mapPane, mapUrl, playerUnit);
		mapPane.mapSetCenter();
		
		infoSidebar.setupUI();
		controlSidebar.setupSkill(playerUnit.getSkillMap());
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
		bgmAudioClip.stop();
	}

	public PlayerUnit getPlayerUnit() {
		return playerUnit;
	}

	public ControlSidebar getControlSidebar() {
		return controlSidebar;
	}

	public void setControlSidebar(ControlSidebar controlSidebar) {
		this.controlSidebar = controlSidebar;
	}
	
	
}
