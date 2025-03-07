package unit.enemy;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;
import unit.*;

public abstract class EnemyUnit extends BaseUnit implements Moveable, Seeable {
	protected boolean isMovable = true;
	protected boolean isSeeable = true;
	
	public EnemyUnit(String name, String URL) {
		super(name, URL, "Enemy");
	}
	
	public void setMovable(boolean isMovable) {
		this.isMovable = isMovable;
	}

	public void setSeeable(boolean isSeeable) {
		this.isSeeable = isSeeable;
	}

	@Override
	public abstract ArrayList<MapSquare> getSeeableSquare(MapPane mapPane);

	@Override
	public abstract ArrayList<MapSquare> getMoveableSquare(MapPane mapPane);
}
