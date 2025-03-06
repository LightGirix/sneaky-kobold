package unit.player;

import java.util.ArrayList;
import java.util.TreeMap;

import gui.MapPane;
import gui.MapSquare;
import skills.Skill;
import skills.SkillList;
import unit.BaseUnit;
import unit.Moveable;

public abstract class PlayerUnit extends BaseUnit implements Moveable {
	private TreeMap<SkillList, Skill> skillMap;

	public PlayerUnit(String name, String URL) {
		super(name, URL, "Player");
		skillMap = new TreeMap<>();
	}

	protected void addSkill(SkillList skillKist, String name, String description, int cooldownTurn) {
		Skill sk = new Skill(name, description, cooldownTurn);
		skillMap.put(skillKist, sk);
	}

	public abstract PlayerUnit clone();

	@Override
	public ArrayList<MapSquare> getMoveableSquare(MapPane mapPane) {
		ArrayList<ArrayList<MapSquare>> all = mapPane.getAllCells();
		ArrayList<MapSquare> tmp = new ArrayList<MapSquare>();
		int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 }, // Left, Right, Up, Down
				{ -1, -1 }, { -1, 1 }, { 1, -1 }, { 1, 1 } // NW, SW, NE, SE
		};

		for (int[] direction : directions) {
			int newX = getPosX() + direction[0];
			int newY = getPosY() + direction[1];

			if (newX >= 0 && newX < all.get(0).size() && newY >= 0 && newY < all.size()) {
				MapSquare sq = all.get(newY).get(newX);
				if (sq.isPlayerValidMove()) {
					tmp.add(sq);
				}
				;
			}
		}
		return tmp;
	}

	public TreeMap<SkillList, Skill> getSkillMap() {
		return skillMap;
	}
	
	public boolean isSkillActivated(SkillList skillList) {
		if (!skillMap.containsKey(skillList)) return false;
		return skillMap.get(skillList).isActivated();
	}

	public void activateSkill(SkillList skillList) {
		skillMap.get(skillList).setActivated(true);
	}

	public void deactivateSkill(SkillList skillList) {
		skillMap.get(skillList).setActivated(false);
	}

	public void deactivateAllSkill() {
		for (SkillList sl : skillMap.keySet()) {
			deactivateSkill(sl);
		}
	}

}
