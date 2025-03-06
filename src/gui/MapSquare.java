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
import unit.BaseUnit;
import unit.enemy.EnemyUnit;

public class MapSquare extends StackPane {
	public static final String SFX_GRASS = "sfx/grass.mp3";
	public static final String SFX_WOOD = "sfx/wood.mp3";

	private int posX;
	private int posY;

	private Pane overlayYellow;
	private Pane overlayRed;
	private Pane overlayGreen;

	private boolean isClickable;
	private MapPane mapPane;
	private int tileCode;
	private boolean usable;

	private boolean isPlayerMoveable;
	private boolean isActionRequested;

	private BaseUnit unitOccupied;

	private AudioClip sfx;

	public MapSquare(int tileCode, int x, int y, MapPane mapPane) {
		super();
		this.tileCode = tileCode;
		this.mapPane = mapPane;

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
			setBackground(new Background(new BackgroundFill(Color.DARKOLIVEGREEN, null, null)));
			sfx = new AudioClip(ClassLoader.getSystemResource(SFX_GRASS).toExternalForm());
			usable = true;
		}
		case 2 -> { // wood
			setBackground(new Background(new BackgroundFill(Color.SADDLEBROWN, null, null)));
			sfx = new AudioClip(ClassLoader.getSystemResource(SFX_WOOD).toExternalForm());
			usable = true;
		}
		}

		overlayYellow = new Pane();
		overlayYellow.setOpacity(0.5);
		overlayYellow.setBackground(new Background(new BackgroundFill(Color.YELLOW, CornerRadii.EMPTY, Insets.EMPTY)));
		overlayYellow.setVisible(false);

		overlayRed = new Pane();
		overlayRed.setOpacity(0.5);
		overlayRed.setBackground(new Background(new BackgroundFill(Color.RED, CornerRadii.EMPTY, Insets.EMPTY)));
		overlayRed.setVisible(false);

		overlayGreen = new Pane();
		overlayGreen.setOpacity(0.5);
		overlayGreen
				.setBackground(new Background(new BackgroundFill(Color.LIGHTGREEN, CornerRadii.EMPTY, Insets.EMPTY)));
		overlayGreen.setVisible(false);

		setOnMouseEntered((e) -> {
			setCursor(Cursor.HAND);
		});

		setOnMousePressed((e) -> {
			mapPane.setMouseClick(true);
		});

		setOnMouseClicked(this::handleMouseClick);

		getChildren().addAll(overlayRed, overlayYellow, overlayGreen);
	}

	private void handleMouseClick(Event e) {
		if (isActionRequested) {
			mapPane.onMapAction(this);
		} else {
			sfx.play();
			mapPane.onPlayerMoved(this);
		}
	}

	public void setCanTakeMove() {
		if (usable && unitOccupied == null) {
			isPlayerMoveable = true;
			setDisable(false);
			setClickable(true);
			overlayYellow.setVisible(true);
		}
	}

	// request map action
	public void requestMapAction() {
		isActionRequested = true;

		setDisable(false);
		setClickable(true);
		overlayGreen.setVisible(true);
	}

	public void unrequestMapAction() {
		isActionRequested = false;

		setDisable(true);
		setClickable(false);
		overlayGreen.setVisible(false);
	}

	public void unsetCanTakeMove() {
		isPlayerMoveable = false;
		setDisable(true);
		setClickable(false);
		overlayYellow.setVisible(false);
	}

	public boolean isPlayerValidMove() {
		return usable && unitOccupied == null;
	}

	public boolean isEnemyValidPath() {
		return usable && !(unitOccupied instanceof EnemyUnit);
	}

	// -- Enemy --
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

	public BaseUnit getUnitOccupied() {
		return unitOccupied;
	}

	public void setUnitOccupied(BaseUnit unitOccupied) {
		this.unitOccupied = unitOccupied;
	}

	public boolean isUsable() {
		return usable;
	}

	public void setUsable(boolean usable) {
		this.usable = usable;
	}

	

}