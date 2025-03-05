package unit.enemy;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;

public class WarriorBoss extends EnemyUnit {
	public static final String URL = "WarriorBoss.png";

	public WarriorBoss(String URL) {
		super("Warrior Boss", URL);
	}

	@Override
	public ArrayList<MapSquare> getSeeableSquare(MapPane mapPane) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ArrayList<MapSquare> getMoveableSquare(MapPane mapPane) {
		// TODO Auto-generated method stub
		return null;
	}

}
