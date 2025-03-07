package gui;

import javafx.event.Event;
import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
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
	private Pane overlayGray;

	private boolean isClickable;
	private MapPane mapPane;
	private int tileCode;
	private boolean usable;

	private boolean isPlayerMoveable;
	private boolean isActionRequested;
	
	private boolean enemyCanWalk;

	private BaseUnit unitOccupied;

	private AudioClip moveSfx;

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
			moveSfx = new AudioClip(ClassLoader.getSystemResource(SFX_GRASS).toExternalForm());
			usable = true;
		}
		case 2 -> { // wood
			setBackground(new Background(new BackgroundFill(Color.SADDLEBROWN, null, null)));
			moveSfx = new AudioClip(ClassLoader.getSystemResource(SFX_WOOD).toExternalForm());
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
		
		overlayGray = new Pane();
		overlayGray.setOpacity(0.5);
		overlayGray
				.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, CornerRadii.EMPTY, Insets.EMPTY)));
		overlayGray.setVisible(false);

		setOnMouseEntered((_) -> {
			setCursor(Cursor.HAND);
		});

		setOnMousePressed((_) -> {
			mapPane.setMouseClick(true);
		});

		setOnMouseClicked(this::handleMouseClick);

		getChildren().addAll(overlayRed, overlayYellow, overlayGreen, overlayGray);
	}

	private void handleMouseClick(Event e) {
		if (isActionRequested) {
			mapPane.onMapAction(this);
		} else if (isPlayerMoveable) {
			moveSfx.play();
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
	
	public boolean isEnemyValidMove() {
		return usable && unitOccupied == null && !enemyCanWalk;
	}

	public boolean isEnemyValidPath() {
		return usable && !(unitOccupied instanceof EnemyUnit) && !enemyCanWalk;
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

	public void setEnemyCanWalk(boolean enemyCanWalk) {
		this.enemyCanWalk = enemyCanWalk;
		if (enemyCanWalk) {
			overlayGray.setVisible(true);
		} else {
			overlayGray.setVisible(false);
		}
	}
	
	
	
}