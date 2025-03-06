package skills;

public enum SkillList {
	CAMOUFLAGE, //V Enemy can't see but can move
	ROARING_POD, //C Enemy can't walk to that tile and its surroundings
	DISTRACT_POD, //C Enemy aims for a tile instead of the player
	SLEEP_SPELL, //A Enemy can't move and can't see
	DASH, //V You move 2 tiles
	INCAPACITATE, //C Enemy can't move but can see
	FLASH, //Cast a blinding light within 3 block radius, enemies hit will move randomly
}
