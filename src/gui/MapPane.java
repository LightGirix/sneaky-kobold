package gui;

import java.util.ArrayList;
import java.util.List;

import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;
import logic.GameLogic;
import unit.enemy.EnemyUnit;
import unit.player.PlayerUnit;
import unit.utils.TreasureUnit;

public class MapPane extends Pane {
	public static final double ZOOM_IN_FACTOR = 1.1;
	public static final double ZOOM_OUT_FACTOR = 0.9;
	public static final double ZOOM_IN_SCALE_LIMIT = 4;
	public static final double ZOOM_OUT_SCALE_LIMIT = 0.75;

	private PlayerUnit playerUnit;

	private double mouseX, mouseY;
	private double scaleFactor = 1.0; // Default scale

	private GridPane gridPane;

	private ArrayList<ArrayList<MapSquare>> allCells;

	private boolean isMouseClick = false;
	private GameUI gameUI;

	public MapPane(GameUI gameUI) {
		super();
		setPrefSize(600, 400);
		setBackground(new Background(new BackgroundFill(Color.BLACK, null, null)));
//		Border border = new Border(new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, null, null, null));

//		setBorder(border);

		this.gameUI = gameUI;

		// Setup GridPane
		gridPane = new GridPane();
		gridPane.setHgap(1);
		gridPane.setVgap(1);
		getChildren().add(gridPane);
	}

	public void setupInteraction(Double zoomOutScaleLimit, Double zoomInScaleLimit) {
		Double zoomOutScaleLimit2 = zoomOutScaleLimit != null ? zoomOutScaleLimit : ZOOM_OUT_SCALE_LIMIT;
		Double zoomInScaleLimit2 = zoomInScaleLimit != null ? zoomInScaleLimit : ZOOM_IN_SCALE_LIMIT;

		setOnMousePressed(event -> {
			mouseX = event.getSceneX();
			mouseY = event.getSceneY();
		});

		setOnMouseReleased((e) -> {
			isMouseClick = false;
		});

		setOnMouseDragged(event -> {
			if (isMouseClick)
				return;

			double deltaX = event.getSceneX() - mouseX;
			double deltaY = event.getSceneY() - mouseY;
			gridPane.setTranslateX(gridPane.getTranslateX() + deltaX);
			gridPane.setTranslateY(gridPane.getTranslateY() + deltaY);
			mouseX = event.getSceneX();
			mouseY = event.getSceneY();

			ensureGridPanePosition();
		});

		setOnScroll((ScrollEvent event) -> {
			double mouseX = event.getSceneX();
			double mouseY = event.getSceneY();

			double scaleFactorBefore = scaleFactor;

			double zoomFactor = (event.getDeltaY() > 0) ? ZOOM_IN_FACTOR : ZOOM_OUT_FACTOR;
			scaleFactor *= zoomFactor;

			// Limit zooming
			scaleFactor = Math.max(zoomOutScaleLimit2, Math.min(zoomInScaleLimit2, scaleFactor));

			// Apply zooming
			gridPane.setScaleX(scaleFactor);
			gridPane.setScaleY(scaleFactor);

			double centerX = getNodePos(gridPane).getMinX() + ((gridPane.getWidth() * scaleFactor) / 2);
			double centerY = getNodePos(gridPane).getMinY() + ((gridPane.getHeight() * scaleFactor) / 2);

			if (scaleFactorBefore - scaleFactor != 0) {
				gridPane.setTranslateX(gridPane.getTranslateX() + (centerX - mouseX) * (zoomFactor - 1));
				gridPane.setTranslateY(gridPane.getTranslateY() + (centerY - mouseY) * (zoomFactor - 1));
			}

			ensureGridPanePosition();

			event.consume();
		});
	}

	public void setupMapSquare(List<List<Integer>> tiles) {
		allCells = new ArrayList<>();

		for (int y = 0; y < tiles.size(); y++) {
			ArrayList<MapSquare> tmp = new ArrayList<>();
			for (int x = 0; x < tiles.get(y).size(); x++) {
				MapSquare mapSquare = new MapSquare(tiles.get(y).get(x), x, y, this);
				gridPane.add(mapSquare, x, y);
				tmp.add(mapSquare);
			}
			allCells.add(tmp);
		}

	}

	public MapSquare getCellByPos(int x, int y) {
		return allCells.get(y).get(x);
	}

	public ArrayList<ArrayList<MapSquare>> getAllCells() {
		return allCells;
	}

	public void setAllCells(ArrayList<ArrayList<MapSquare>> allCells) {
		this.allCells = allCells;
	}

	public void mapSetCenter() {
		Platform.runLater(() -> {
			gridPane.setTranslateX(getWidth() / 2 - gridPane.getWidth() / 2);
			gridPane.setTranslateY(getHeight() / 2 - gridPane.getHeight() / 2);
		});
	}

	private Bounds getNodePos(Node n) {
		return n.localToScene(n.getBoundsInLocal());
//		return new Point2D(boundsInScene.getMinX(), boundsInScene.getMinY());
	}

	private void ensureGridPanePosition() {
		Bounds gp = getNodePos(gridPane);
		Bounds p = getNodePos(this);

		double offsetX = gridPane.getWidth() * (scaleFactor - 1) / 2;
		double overflowX = (gridPane.getWidth() * scaleFactor) - this.getWidth();

		if (this.getWidth() <= gridPane.getWidth() * scaleFactor) {
			if (gp.getMinX() > p.getMinX()) {
				gridPane.setTranslateX(offsetX);
			} else if (gp.getMaxX() - p.getMaxX() < -0.1) {
				gridPane.setTranslateX(offsetX - overflowX);
			}
		} else {
			if (gp.getMinX() <= p.getMinX() || gp.getMaxX() >= p.getMaxX()) {
				gridPane.setTranslateX(offsetX - ((gp.getMaxX() >= p.getMaxX()) ? overflowX : 0));
			}
		}

		double offsetY = gridPane.getHeight() * (scaleFactor - 1) / 2;
		double overflowY = (gridPane.getHeight() * scaleFactor) - this.getHeight();

		if (this.getHeight() <= gridPane.getHeight() * scaleFactor) {
			if (gp.getMinY() > p.getMinY()) {
				gridPane.setTranslateY(offsetY);
			} else if (gp.getMaxY() - p.getMaxY() < -0.1) {
				gridPane.setTranslateY(offsetY - overflowY);
			}
		} else {
			if (gp.getMinY() <= p.getMinY() || gp.getMaxY() >= p.getMaxY()) {
				gridPane.setTranslateY(offsetY - ((gp.getMaxY() >= p.getMaxY()) ? overflowY : 0));
			}
		}
	}

	public GridPane getGridPane() {
		return gridPane;
	}

	public void addPlayerUnit(PlayerUnit playerUnit) {
		this.playerUnit = playerUnit;
		MapSquare cell = getCellByPos(playerUnit.getPosX(), playerUnit.getPosY());
//		cell.addNode(playerUnit);
		gridPane.add(playerUnit, playerUnit.getPosX(), playerUnit.getPosY());
		playerUnit.toFront();

		cell.setPlayerOccupied(true);
	}

	public void addEnemyUnit(EnemyUnit enemyUnit) {
		MapSquare cell = getCellByPos(enemyUnit.getPosX(), enemyUnit.getPosY());
		gridPane.add(enemyUnit, enemyUnit.getPosX(), enemyUnit.getPosY());
		cell.setEnemyOccupied(true);
	}

	public void addTreasureUnit(TreasureUnit treasureUnit) {
		MapSquare cell = getCellByPos(treasureUnit.getPosX(), treasureUnit.getPosY());
		cell.addNode(treasureUnit);
	}

	public void onTileClicked(MapSquare mapSquare) {
		for (MapSquare m : playerUnit.getMoveableSquare(this)) {
			m.unsetCanTakeMove();
		}

		MapSquare oldCell = getCellByPos(playerUnit.getPosX(), playerUnit.getPosY());
		oldCell.setPlayerOccupied(false);

		double xdiff = getNodePos(mapSquare).getMinX() - getNodePos(oldCell).getMinX();
		double ydiff = getNodePos(mapSquare).getMinY() - getNodePos(oldCell).getMinY();

		TranslateTransition trans = new TranslateTransition(Duration.millis(200), playerUnit);
		trans.setToX(xdiff / scaleFactor); // Move to another position
		trans.setToY(ydiff / scaleFactor); // Move to another position
		trans.play();

		trans.setOnFinished((e) -> {
			playerUnit.setTranslateX(0);
			playerUnit.setTranslateY(0);
			gridPane.getChildren().remove(playerUnit);

			gridPane.add(playerUnit, mapSquare.getPosX(), mapSquare.getPosY());
			playerUnit.toFront();

			mapSquare.setPlayerOccupied(true);
			GameLogic.getInstance().handlePlayerUnitMove(mapSquare.getPosX(), mapSquare.getPosY());
		});
	}

	public void enemyMove(EnemyUnit enemyUnit, MapSquare mapSquare) {
		MapSquare oldCell = getCellByPos(enemyUnit.getPosX(), enemyUnit.getPosY());
		oldCell.setEnemyOccupied(false);

		double xdiff = getNodePos(mapSquare).getMinX() - getNodePos(oldCell).getMinX();
		double ydiff = getNodePos(mapSquare).getMinY() - getNodePos(oldCell).getMinY();

		TranslateTransition trans = new TranslateTransition(Duration.millis(200), enemyUnit);
		trans.setToX(xdiff / scaleFactor); // Move to another position
		trans.setToY(ydiff / scaleFactor); // Move to another position
		trans.play();

		trans.setOnFinished((e) -> {
			enemyUnit.setTranslateX(0);
			enemyUnit.setTranslateY(0);
			gridPane.getChildren().remove(enemyUnit);

			gridPane.add(enemyUnit, mapSquare.getPosX(), mapSquare.getPosY());
			enemyUnit.toFront();

		});
		mapSquare.setEnemyOccupied(true);
	}

	public void setMouseClick(boolean isMouseClick) {
		this.isMouseClick = isMouseClick;
	}

}

class Position2 {
	private double x;
	private double y;

	public Position2() {
	}

	public Position2(double x, double y) {
		setX(x);
		setY(y);
	}

	public Position2 add(Position2 p2) {
		return new Position2(getX() + p2.getX(), getY() + p2.getY());
	}

	public double getX() {
		return x;
	}

	public void setX(double x) {
		this.x = x;
	}

	public double getY() {
		return y;
	}

	public void setY(double y) {
		this.y = y;
	}
}
