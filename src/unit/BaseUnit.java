package unit;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Pane;


public abstract class BaseUnit extends Pane {
	private int posX;
	private int posY;
	private String name;
	private String imageUrl;
	private String unitType;
	
	public BaseUnit(String name, String imageUrl, String unitType) {
		super();
		this.name = name;
		this.imageUrl = imageUrl;
		this.unitType = unitType;
		Image img = new Image(ClassLoader.getSystemResource(getCharacterUrl()).toExternalForm());

		BackgroundSize bgSize = new BackgroundSize(60,60,false,false,false,false);
		BackgroundImage bgImg = new BackgroundImage(img,
				BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT,
				BackgroundPosition.CENTER,
				bgSize);
		BackgroundImage[] bgImgA = {bgImg};
		
		setBackground(new Background(bgImgA));
	}
	
	public String getCharacterUrl() {
		if (unitType == "Player") {
			return "kobold/" + imageUrl;
		} else if (unitType == "Enemy") {
			return "enemy/" + imageUrl;
		} else if (unitType == "utils") {
			return "utils/" + imageUrl;
		}
		
		return null;
	}
	
	public String getCharacterCardUrl() {
		return "card/" + imageUrl;
	}
	
	public void setMove(int x, int y) {
		setPosX(x);
		setPosY(y);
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}	
	
	
}
