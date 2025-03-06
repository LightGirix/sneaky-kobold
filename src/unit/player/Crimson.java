package unit.player;

import skills.SkillList;

public class Crimson extends PlayerUnit {
	public static final String URL = "Crimson.png";
	
	public Crimson() {
		super("Crimson", URL);
		addSkill(SkillList.DISTRACT_POD, "Distract", "Fire a soundpod to a tile to distract the enemies into that tile, last 2 turns", 3);
		addSkill(SkillList.ROARING_POD, "Fake Roar", "Fire a soundpod to a tile to frighten the enemies, making them avoid that tile, last 2 turns", 3);
	}

	@Override
	public PlayerUnit clone() {
		return new Crimson();
	}
	
	
}
