package unit;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;

public interface Moveable {
	public ArrayList<MapSquare> getMoveableSquare(MapPane mapPane);
}
