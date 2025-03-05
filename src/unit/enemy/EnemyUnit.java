package unit.enemy;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;
import unit.*;

public abstract class EnemyUnit extends BaseUnit implements Moveable, Seeable {
	public EnemyUnit(String name, String URL) {
		super(name, URL, "Enemy");
	}

	@Override
	public abstract ArrayList<MapSquare> getSeeableSquare(MapPane mapPane);

	@Override
	public abstract ArrayList<MapSquare> getMoveableSquare(MapPane mapPane);
}
