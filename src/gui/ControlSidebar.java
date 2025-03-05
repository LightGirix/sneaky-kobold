package gui;

import java.util.ArrayList;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class ControlSidebar extends VBox {
	
	public ArrayList<Button> controls = new ArrayList<Button>();
	
	public ControlSidebar() {
		super();
		setPrefWidth(250);
		setBackground(new Background(new BackgroundFill(Color.web("#919191"), null, null)));
		setSpacing(10);
		setPadding(new Insets(10));
		
		GridPane controller = new GridPane();
//		controller.setPrefWidth(250);
		controller.setAlignment(Pos.CENTER);
		controller.setHgap(5);
		controller.setVgap(5);
		
//		Button north = createButton();
//		north.setRotate(-90);
//		controller.add(north, 1, 0);
//		controls.add(north);
//		
//		Button west = createButton();
//		west.setRotate(180);
//		controller.add(west, 0, 1);
//		controls.add(west);
//		
//		Button east = createButton();
//		controller.add(east, 2, 1);
//		controls.add(east);
//		
//		Button south = createButton();
//		south.setRotate(90);
//		controller.add(south, 1, 2);
//		controls.add(south);
		
		getChildren().add(controller);
	}
	
	private Button createButton() {
		Image img = new Image(ClassLoader.getSystemResource("arrow.png").toExternalForm());

		Button r = new Button();
		r.setPrefSize(75, 75);
		
		BackgroundFill bgFill = new BackgroundFill(Color.MOCCASIN, new CornerRadii(10), Insets.EMPTY);
		BackgroundFill[] bgFillA = {bgFill};
		BackgroundSize bgSize = new BackgroundSize(50,50,false,false,false,false);
		BackgroundImage bgImg = new BackgroundImage(img,
				BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				bgSize);
		BackgroundImage[] bgImgA = {bgImg};
		
		r.setBackground(new Background(bgFillA, bgImgA));
		
		r.setOnMouseEntered((e) -> {
			BackgroundFill bgFill2 = new BackgroundFill(Color.GRAY, new CornerRadii(10), Insets.EMPTY);
			BackgroundFill[] bgFillA2 = {bgFill2};
			r.setCursor(Cursor.HAND);
			r.setBackground(new Background(bgFillA2, bgImgA));
		});
		
		r.setOnMouseExited((e) -> {
			r.setCursor(Cursor.DEFAULT);
			r.setBackground(new Background(bgFillA, bgImgA));
		});
		
		return r;
	}
	
}
