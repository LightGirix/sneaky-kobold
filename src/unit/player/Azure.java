package unit.player;

import skills.SkillList;

public class Azure extends PlayerUnit {
	public static final String URL = "Azure.png";

	public Azure() {
		super("Azure", URL);
		addSkill(SkillList.FLASH, "Flash", "Cast a blinding light within a 2-block radius from player, enemies who hit by this light won't be able to see you and their movements will be random for 2 turns", 10);
		addSkill(SkillList.SLEEP_SPELL, "Sleep Spell", "Cast a spell to make an enemy sleep for 2 turns, they won't be able to move or see you.", 10);
	}

	@Override
	public PlayerUnit clone() {
		return new Azure();
	}
}
