package gui;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import logic.GameLogic;
import skills.Skill;
import skills.SkillList;

public class ControlSidebar extends VBox {
	private TreeMap<SkillList, SkillUIManager> skillMap = new TreeMap<>();
	private SkillUIManager skillUsed;

	public ControlSidebar() {
		super();
		setMaxWidth(250);
		setBackground(new Background(new BackgroundFill(Color.web("#919191"), null, null)));
		setSpacing(10);
		setPadding(new Insets(10));
		setAlignment(Pos.TOP_CENTER);

	}

	public void setupSkill(TreeMap<SkillList, Skill> skillMap) {
		for (Map.Entry<SkillList, Skill> a : skillMap.entrySet()) {
			createSkill(a.getKey(), a.getValue());
		}
	}

	public void createSkill(SkillList sl, Skill sk) {
		// TODO: //
		StackPane st = new StackPane();
		st.setMaxWidth(230);

		// Popup
		StackPane popup = new StackPane();
		popup.setStyle("""
				-fx-background-color: rgba(0, 0, 0, 0.7);
				-fx-border-radius: 10px;
				-fx-background-radius: 10px;
				""");

		Text cooldown = new Text("Cooldown: 3 Turn(s)");
		cooldown.setStyle("""
				-fx-font-size: 24px;
				            -fx-fill: white;
				            -fx-font-weight: bold;
				            -fx-stroke: black;
				            -fx-stroke-width: 1px;
				            -fx-padding: 0px 0px;
				""");
		popup.getChildren().add(cooldown);
		popup.setVisible(false);

		AnchorPane box = new AnchorPane();
		box.setPrefHeight(120);
		box.setMaxWidth(200);
		box.setStyle("""
				-fx-background-color: rgba(0, 0, 0, 0.5);
				-fx-border-color: black;
				-fx-border-width: 2px;
				-fx-border-radius: 10px;
				-fx-background-radius: 10px;
				""");

		Text text = new Text(sk.getName());
		text.setStyle("""
				-fx-font-size: 24px;
				            -fx-fill: white;
				            -fx-font-weight: bold;
				            -fx-stroke: black;
				            -fx-stroke-width: 1px;
				            -fx-padding: 0px 0px;
				""");

		AnchorPane.setTopAnchor(text, 0.0);
		AnchorPane.setLeftAnchor(text, 10.0);

		Label text2 = new Label(sk.getDescription());
		text2.setMaxWidth(230);
		text2.setTextFill(Color.WHITE);
		text2.setWrapText(true);
		text2.setStyle("""
				-fx-font-size: 18px;
				            -fx-fill: white;
				            -fx-padding: 0px 0px;
				""");

		AnchorPane.setTopAnchor(text2, 30.0);
		AnchorPane.setLeftAnchor(text2, 10.0);

		box.getChildren().addAll(text, text2);

		st.getChildren().addAll(box, popup);

		getChildren().add(st);
		
		SkillUIManager sum = new SkillUIManager(sk, popup, box);
		
		skillMap.put(sl, sum);

		box.setOnMouseClicked((e) -> {
			skillUsed = sum;
			for (SkillUIManager a : skillMap.values()) {
				a.box.setDisable(true);
			}
			GameLogic.getInstance().handlePlayerSkill(sl);
		});
		
		box.setOnMouseEntered((e) -> {
			box.setCursor(Cursor.HAND);
		});
	}
	
	public void onPlayerUnitMoving() {
		for (SkillUIManager a : skillMap.values()) {
			a.box.setDisable(true);
		}
	}

	
	public void onNewTurn() { // + count turn
		if (skillUsed != null) {
			skillUsed.setCooldown(skillUsed.skill.getCooldown() + 1);
			System.out.println(skillUsed.cooldownleft);
		}
		
		skillUsed = null;
		for (Map.Entry<SkillList, SkillUIManager> a : skillMap.entrySet()) {
			a.getValue().decreaseCooldownTurn();
			
			a.getValue().box.setDisable(false);
		}
	}
	
}

class SkillUIManager {
	public Skill skill;
	public StackPane popup;
	public AnchorPane box;
	public int cooldownleft;
	
	public SkillUIManager(Skill skill, StackPane popup, AnchorPane box) {
		this.skill = skill;
		this.popup = popup;
		this.box = box;
	}
	
	public void decreaseCooldownTurn() {
		if (cooldownleft > 0) {
			cooldownleft--;
			if (cooldownleft > 0) {
				popup.setVisible(true);
				Text a = (Text) popup.getChildren().get(0);
				a.setText("Cooldown: " + cooldownleft + " Turn(s)");
			} else {
				popup.setVisible(false);
			}
		}
	}
	
	public void setCooldown(int cooldown) {
		cooldownleft = cooldown;
		Text a = (Text) popup.getChildren().get(0);
		a.setText("Cooldown: " + cooldownleft + " Turn(s)");
		popup.setVisible(true);
	}
}
