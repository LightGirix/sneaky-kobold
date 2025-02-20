package gui;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class CardContainer extends Pane {
	public CardContainer() {
		super();
		setPrefHeight(200);
		setBackground(new Background(new BackgroundFill(
				Color.ALICEBLUE,
				null,
				null
				)));
	}
}
