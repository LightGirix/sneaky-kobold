package unit.enemy;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;
import logic.GameLogic;

public class Ward extends EnemyUnit {
	public static final String URL = "Ward.png";
//	public static final int[][][] directions = {
//			{{-1, -1}, {0, -1}, {1, -1}}, // Up
//			{{-1, -1}, {-1, 0}, {-1, 1}}, // Left
//			{{-1, 1}, {0, 1}, {1, 1}}, // Bottom
//			{{1, 1}, {1, 0}, {1, -1}} // Right
//	};
	public static final int[][][] directions = {
			{{0, -1}}, // Up
			{{-1, 0}}, // Left
			{{0, 1}}, // Bottom
			{{1, 0}} // Right
	};
	
	public Ward() {
		super("Ward", URL);
	}

	@Override
	public ArrayList<MapSquare> getSeeableSquare(MapPane mapPane) {
		int turn = GameLogic.getInstance().getGameTurnCount();
		if (unseeableTurn >= turn) return new ArrayList<MapSquare>();
		
		ArrayList<ArrayList<MapSquare>> all = mapPane.getAllCells();
		ArrayList<MapSquare> tmp = new ArrayList<MapSquare>();
		/*int[][] cardinal = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}}; // Left, Right, Up, Down
		int[][] non_cardinal = {{-1, -1}, {-1, 1}, {1, -1}, {1, 1}}; // NW, SW, NE, SE
		
		int[][] directions = (turn % 2 == 0) ? cardinal : non_cardinal;
		*/
		
		int idx = turn % 4;
		
        for (int[] direction : directions[idx]) {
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
		return new ArrayList<MapSquare>();
	}

}
