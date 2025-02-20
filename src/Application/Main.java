package Application;

import gui.CardContainer;
import gui.MapPane;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
    	BorderPane borderPane = new BorderPane();
//    	borderPane.setPrefSize(400, 400);
    	
    	MapPane mp = new MapPane();
    	borderPane.setCenter(mp);
    	
    	Pane left = new Pane();
    	left.setPrefWidth(200);
    	left.setBackground(new Background(new BackgroundFill(Color.BEIGE, null, null)));
    	borderPane.setLeft(left);
    	
    	Pane right = new Pane();
    	right.setPrefWidth(200);
    	right.setBackground(new Background(new BackgroundFill(Color.BEIGE, null, null)));
    	borderPane.setRight(right);
    	
    	borderPane.setBottom(new CardContainer());

        Scene scene = new Scene(borderPane);

        primaryStage.setTitle("JavaFX Application");
        primaryStage.setScene(scene);
        primaryStage.show();
        
        mp.mapSetCenter();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
