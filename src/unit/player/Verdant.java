package unit.player;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;
import logic.Utils;
import skills.SkillList;

public class Verdant extends PlayerUnit {
	public static final String URL = "Verdant.png";

	public Verdant() {
		super("Verdant", URL);
		addSkill(SkillList.CAMOUFLAGE, "Camouflage",
				"Enemies can't see you even within their eyesight, wears off on your next turn.", 4);
		addSkill(SkillList.DASH, "Dash", "You can move two tiles instead of one for once this turn.", 5);
	}

	@Override
	public ArrayList<MapSquare> getMoveableSquare(MapPane mapPane) {
		if (getSkill(SkillList.DASH).isActivated()) {
			return Utils.getWalkable(mapPane, getPosX(), getPosY(), 2);
		} else {
			return super.getMoveableSquare(mapPane);
		}
	}

	@Override
	public Verdant clone() {
		return new Verdant();
	}
}
