package unit.enemy;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;

public class PatrolSoldier extends EnemyUnit {
	public static final String URL = "PatrolSoldier.png";
	
	public PatrolSoldier() {
		super("Patrol Soldier", URL);
	}

	@Override
	public ArrayList<MapSquare> getSeeableSquare(MapPane mapPane) {
		if (!isSeeable) return new ArrayList<MapSquare>();
		
		ArrayList<ArrayList<MapSquare>> all = mapPane.getAllCells();
		ArrayList<MapSquare> tmp = new ArrayList<MapSquare>();
		int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}}; // Left, Right, Up, Down

        for (int[] direction : directions) {
            int newX = getPosX() + direction[0];
            int newY = getPosY() + direction[1];
            
            if (newX >= 0 && newX < all.get(0).size() && newY >= 0 && newY < all.size()) {
            	tmp.add(all.get(newY).get(newX));
            }
        }
		return tmp;
	}

	@Override
	public ArrayList<MapSquare> getMoveableSquare(MapPane mapPane) {
		if (!isMovable) return new ArrayList<MapSquare>();
		
		ArrayList<ArrayList<MapSquare>> all = mapPane.getAllCells();
		ArrayList<MapSquare> tmp = new ArrayList<MapSquare>();
		int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}}; // Left, Right, Up, Down

        for (int[] direction : directions) {
            int newX = getPosX() + direction[0];
            int newY = getPosY() + direction[1];
            
            if (newX >= 0 && newX < all.get(0).size() && newY >= 0 && newY < all.size()) {
            	MapSquare sq = all.get(newY).get(newX);
            	if (sq.isEnemyValidMove()) {
            		tmp.add(sq);
            	};
            }
        }
		return tmp;
	}

}
