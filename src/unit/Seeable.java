package unit;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;

public interface Seeable {
	public ArrayList<MapSquare> getSeeableSquare(MapPane mapPane);
}
