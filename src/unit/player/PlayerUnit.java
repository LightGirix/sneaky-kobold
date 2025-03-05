package unit.player;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;
import unit.BaseUnit;
import unit.Moveable;

public abstract class PlayerUnit extends BaseUnit implements Moveable {
	
	public PlayerUnit (String name, String URL) {
		super(name, URL, "Player");
	}
	
	public abstract PlayerUnit clone();
	
	@Override
	public ArrayList<MapSquare> getMoveableSquare(MapPane mapPane) {
		ArrayList<ArrayList<MapSquare>> all = mapPane.getAllCells();
		ArrayList<MapSquare> tmp = new ArrayList<MapSquare>();
		int[][] directions = {
			{-1, 0}, {1, 0}, {0, -1}, {0, 1}, // Left, Right, Up, Down
			{-1, -1}, {-1, 1}, {1, -1}, {1, 1} // NW, SW, NE, SE
		};

        for (int[] direction : directions) {
            int newX = getPosX() + direction[0];
            int newY = getPosY() + direction[1];
            
            if (newX >= 0 && newX < all.get(0).size() && newY >= 0 && newY < all.size()) {
            	MapSquare sq = all.get(newY).get(newX);
            	if (sq.validMove()) {
            		tmp.add(sq);
            	};
            }
        }
		return tmp;
	}
}
