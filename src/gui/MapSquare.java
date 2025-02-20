package gui;

import java.util.ArrayList;

import javafx.geometry.Insets;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class MapSquare extends Pane {
	public MapSquare () {
		setPrefHeight(50);
		setPrefWidth(50);
		setBackground(new Background(new BackgroundFill(
					Color.MOCCASIN,
					CornerRadii.EMPTY,
					new Insets(2, 2, 2, 2)
				)));
	}
	
}
