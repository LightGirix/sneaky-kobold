package skills;

public enum SkillList {
	CAMOUFLAGE, //V Enemy can't see but can move
	DASH, //V You move 2 tiles
	
	ROARING_POD, //C Enemy can't walk to that tile and its surroundings
	DISTRACT_POD, //C Enemy aims for a tile instead of the player
//	INCAPACITATE, //C Enemy can't move but can see
	
	SLEEP_SPELL, //A Enemy can't move and can't see
	FLASH, //Cast a blinding light within 3 block radius, enemies hit will move randomly
}
