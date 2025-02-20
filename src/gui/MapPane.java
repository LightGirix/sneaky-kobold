package gui;

import java.util.ArrayList;

import javafx.geometry.Bounds;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class MapPane extends Pane {
	public static final double ZoomInFactor = 1.1;
	public static final double ZoomOutFactor = 0.9;
	public static final double MaxZoomInScale = 2.5;
	public static final double MaxZoomOutScale = 0.5;
	
	private double mouseX, mouseY;
	private double scaleFactor = 1.0; // Default scale
	private ArrayList<MapSquare> allCells;
	
	private GridPane gridPane;
	
	public MapPane() {
		super();
		setPrefSize(600, 400);
		setBackground(new Background(new BackgroundFill(Color.BLACK, null, null)));
//		Border border = new Border(new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, null, null, null));

//		setBorder(border);
		
		gridPane = new GridPane();
		getChildren().add(gridPane);
		
		for (int row = 0; row < 10; row++) {
			for (int col = 0; col < 10; col++) {
				MapSquare mapSquare = new MapSquare();
				gridPane.add(mapSquare, col, row);
			}
		}
		setOnMousePressed(event -> {
            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
        });

		setOnMouseDragged(event -> {
            double deltaX = event.getSceneX() - mouseX;
            double deltaY = event.getSceneY() - mouseY;
            gridPane.setTranslateX(gridPane.getTranslateX() + deltaX);
            gridPane.setTranslateY(gridPane.getTranslateY() + deltaY);
            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
           
        });
		
		setOnScroll((ScrollEvent event) -> {
			double mouseX = event.getSceneX();
			double mouseY = event.getSceneY();
			
			double scaleFactorBefore = scaleFactor;
		
            double zoomFactor = (event.getDeltaY() > 0) ? ZoomInFactor : ZoomOutFactor;
            scaleFactor *= zoomFactor;

            // Limit zooming
            scaleFactor = Math.max(MaxZoomOutScale, Math.min(MaxZoomInScale, scaleFactor));

            // Apply zooming
            gridPane.setScaleX(scaleFactor);
            gridPane.setScaleY(scaleFactor);
            
            double centerX = getNodePos(gridPane).getX() + ((gridPane.getWidth() * scaleFactor)/2);
            double centerY = getNodePos(gridPane).getY() + ((gridPane.getHeight() * scaleFactor)/2);
            
            if (scaleFactorBefore - scaleFactor != 0) {
            	 gridPane.setTranslateX(gridPane.getTranslateX() + (centerX - mouseX) * (zoomFactor - 1));
                 gridPane.setTranslateY(gridPane.getTranslateY() + (centerY - mouseY) * (zoomFactor - 1));
            }
           
            event.consume();
        });
	}
	
	public void mapSetCenter() {
		gridPane.setTranslateX(getWidth()/2 - gridPane.getWidth()/2);
		gridPane.setTranslateY(getHeight()/2 - gridPane.getHeight()/2);
	}
	
	private Point2D getNodePos(Node n) {
		Bounds boundsInScene = n.localToScene(n.getBoundsInLocal());
		return new Point2D(boundsInScene.getMinX(), boundsInScene.getMinY());
	}
}

class Position2 {
	private double x;
	private double y;
	
	public Position2() {}
	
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
