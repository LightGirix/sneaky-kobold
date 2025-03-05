package gui;

import java.util.ArrayList;

import javafx.event.Event;
import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;

public class MapSquare extends StackPane {
	public static final String SFX_GRASS = "sfx/grass.mp3";
	public static final String SFX_WOOD = "sfx/wood.mp3";
	
	private int posX;
	private int posY;
	
	private Pane overlayYellow;
	private Pane overlayRed;
	
	private boolean isClickable;
	private MapPane mapPane;
	private int tileCode;
	private boolean usable;
	
	private boolean playerOccupied;
	private boolean enemyOccupied;
	
	private AudioClip sfx;
	
	public MapSquare (int tileCode, int x, int y, MapPane mapPane) {
		super();
		this.tileCode = tileCode;
		this.mapPane = mapPane;
		playerOccupied = false;
		enemyOccupied = false;
		
		setPosX(x);
		setPosY(y);
		
		setDisable(true);
		setPrefHeight(60);
		setPrefWidth(60);
		
		switch (tileCode) {
			case 0 -> { // void
				usable = false;
			}
			case 1 -> { // grass
				setBackground(new Background(new BackgroundFill(
					Color.DARKOLIVEGREEN,
					null,
					null
				)));
				sfx = new AudioClip(ClassLoader.getSystemResource(SFX_GRASS).toExternalForm());
				usable = true;
			}
			case 2 -> { // wood
				setBackground(new Background(new BackgroundFill(
					Color.SADDLEBROWN,
					null,
					null
				)));
				sfx = new AudioClip(ClassLoader.getSystemResource(SFX_WOOD).toExternalForm());
				usable = true;
			}
		}
		
		overlayYellow = new Pane();
		overlayYellow.setOpacity(0.5);
		overlayYellow.setBackground(new Background(new BackgroundFill(
				Color.YELLOW,
				CornerRadii.EMPTY,
				Insets.EMPTY
			)));
		overlayYellow.setVisible(false);
		
		overlayRed = new Pane();
		overlayRed.setOpacity(0.5);
		overlayRed.setBackground(new Background(new BackgroundFill(
				Color.RED,
				CornerRadii.EMPTY,
				Insets.EMPTY
			)));
		overlayRed.setVisible(false);
		
		setOnMouseEntered((e) -> {
			setCursor(Cursor.HAND);
		});
		
		setOnMousePressed((e) -> {
			mapPane.setMouseClick(true);
		});
		
		setOnMouseClicked(this::handleMouseClick);
		
		getChildren().addAll(overlayRed, overlayYellow);
	}
	
	private void handleMouseClick(Event e) {
		sfx.play();
		mapPane.onTileClicked(this);
	}
	
	public void setCanTakeMove() {
		if (usable && !(playerOccupied || enemyOccupied)) {
			setDisable(false);
			setClickable(true);
			overlayYellow.setVisible(true);
		}
	}
	
	public void unsetCanTakeMove() {
		setDisable(true);
		setClickable(false);
		overlayYellow.setVisible(false);
	}
	
	public boolean validMove() {
		return usable && !(playerOccupied || enemyOccupied);
	}
	
	public boolean validMove(boolean excludePlayer) {
		return usable && !((playerOccupied && !excludePlayer) || enemyOccupied);
	}
	
	
	public void setEnemyCanSee() {
		if (usable) {
			overlayRed.setVisible(true);
		}
	}
	
	public void unsetEnemyCanSee() {
		overlayRed.setVisible(false);
	}
	
	
	public void addNode(Node n) {
		getChildren().add(n);
	}
	
	public void removeNode(Node n) {
		getChildren().remove(n);
	}

	public int getPosX() {
		return posX;
	}

	public void setPosX(int posX) {
		this.posX = posX;
	}

	public int getPosY() {
		return posY;
	}

	public void setPosY(int posY) {
		this.posY = posY;
	}

	public boolean isClickable() {
		return isClickable;
	}

	public void setClickable(boolean isClickable) {
		this.isClickable = isClickable;
	}

	public boolean isPlayerOccupied() {
		return playerOccupied;
	}

	public void setPlayerOccupied(boolean playerOccupied) {
		this.playerOccupied = playerOccupied;
	}

	public boolean isEnemyOccupied() {
		return enemyOccupied;
	}

	public void setEnemyOccupied(boolean enemyOccupied) {
		this.enemyOccupied = enemyOccupied;
	}
	
	
}
