package gui;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.scene.text.TextFlow;
import logic.GameLogic;
import unit.player.PlayerUnit;

public class InfoSidebar extends VBox {
	
	public InfoSidebar() {
		super();
		setPrefWidth(250);
		setBackground(new Background(new BackgroundFill(Color.web("#919191"), null, null)));
	}
	
	public void setupUI() {
		GameLogic.getInstance().getPlayerUnit();
		PlayerUnit playerUnit = GameLogic.getInstance().getPlayerUnit();
		String playerUrl = playerUnit.getCharacterUrl();
		
		Image player = new Image(playerUrl);
		ImageView playerProfile = new ImageView(player);
		Background playerBg = new Background(new BackgroundFill(
			Color.SIENNA,
			new CornerRadii(125),
			Insets.EMPTY
		));
		Label playerProfileLabel = new Label();
		playerProfileLabel.setGraphic(playerProfile);
		playerProfileLabel.setBackground(playerBg);
		
		playerProfile.setFitHeight(250);
		playerProfile.setFitWidth(250);
		Text playerName = new Text(playerUnit.getName());
		playerName.setFont(new Font(30));
		TextFlow tf = new TextFlow(playerName);
		tf.setTextAlignment(TextAlignment.CENTER);
//		tf.setBackground(playerBg);
		
		this.getChildren().addAll(playerProfileLabel, tf);
	}
}
