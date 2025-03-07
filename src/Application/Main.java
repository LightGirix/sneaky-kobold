package Application;

import gui.MainMenu;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
	public static Stage primaryStage;

    @Override
    public void start(Stage primaryStage) {
    	Main.primaryStage = primaryStage;
        Scene scene = new Scene(new MainMenu());
        
        primaryStage.setTitle("SneakyKobold");
        primaryStage.setScene(scene);
        primaryStage.show();
        primaryStage.setMaximized(true);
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
