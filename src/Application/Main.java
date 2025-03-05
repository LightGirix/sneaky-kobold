package Application;

import gui.ControlSidebar;
import gui.InfoSidebar;
import gui.MainMenu;
import gui.MapPane;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import logic.GameLogic;

public class Main extends Application {
	public static Stage primaryStage;

    @Override
    public void start(Stage primaryStage) {
    	Main.primaryStage = primaryStage;
    	
    	BorderPane borderPane = new BorderPane();
//    	borderPane.setPrefSize(400, 400);
        
        Scene scene2 = new Scene(new MainMenu());
       

        primaryStage.setTitle("SneakyKobold");
//        primaryStage.setScene(scene);
        primaryStage.setScene(scene2);
        primaryStage.show();
        primaryStage.setMaximized(true);
        
//        game.getMapPane().mapSetCenter();
    }
    
    public static void changeScene(Parent node) {
    	double currentWidth = primaryStage.getWidth();
    	double currentHeight = primaryStage.getHeight();

    	// Change the scene
    	Scene newScene = new Scene(node);
    	primaryStage.setScene(newScene);

    	// Set the stage size back to the original values
    	primaryStage.setWidth(currentWidth);
    	primaryStage.setHeight(currentHeight);
    	
		newScene.getRoot().requestFocus();
		primaryStage.setScene(newScene);
		
		System.gc();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
