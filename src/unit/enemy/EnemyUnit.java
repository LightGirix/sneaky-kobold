package unit.enemy;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;
import unit.*;

public abstract class EnemyUnit extends BaseUnit implements Moveable, Seeable {
	protected int unmovableTurn = -1;
	protected int unseeableTurn = -1;
	
	public EnemyUnit(String name, String URL) {
		super(name, URL, "Enemy");
	}
	
	public void setUnmovableTurn(int unmovableTurn) {
		this.unmovableTurn = unmovableTurn;
	}
	
	public void setUnseeableTurn(int unseeableTurn) {
		this.unseeableTurn = unseeableTurn;
	}

	@Override
	public abstract ArrayList<MapSquare> getSeeableSquare(MapPane mapPane);

	@Override
	public abstract ArrayList<MapSquare> getMoveableSquare(MapPane mapPane);
}
