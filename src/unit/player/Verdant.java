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
		addSkill(SkillList.DASH, "Dash", "You can move two tiles instead of one for once this turn.", 4);
	}

	@Override
	public void activateSkill(SkillList skillList) {
		if (skillList == SkillList.CAMOUFLAGE) {
			setOpacity(0.5);
		}
		super.activateSkill(skillList);
	}

	@Override
	public void deactivateSkill(SkillList skillList) {
		if (skillList == SkillList.CAMOUFLAGE) {
			setOpacity(1);
		}
		super.deactivateSkill(skillList);
	}

	@Override
	public ArrayList<MapSquare> getMoveableSquare(MapPane mapPane) {
		if (getSkillMap().get(SkillList.DASH).isActivated()) {
			return Utils.getWalkable(mapPane, getPosX(), getPosY());
		} else {
			return super.getMoveableSquare(mapPane);
		}
	}

	@Override
	public PlayerUnit clone() {
		return new Verdant();
	}
}
