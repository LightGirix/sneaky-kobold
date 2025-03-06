package unit.enemy;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;
import logic.GameLogic;

public class PatrolScout extends EnemyUnit {
	public static final String URL = "PatrolScout.png";
	
	public PatrolScout() {
		super("Patrol Scout", URL);
	}

	@Override
	public ArrayList<MapSquare> getSeeableSquare(MapPane mapPane) {
		int turn = GameLogic.getInstance().getGameTurnCount();
		if (unseeableTurn >= turn) return new ArrayList<MapSquare>();
		
		ArrayList<ArrayList<MapSquare>> all = mapPane.getAllCells();
		ArrayList<MapSquare> tmp = new ArrayList<MapSquare>();
		int[][] directions = {
				{-1, 0}, {1, 0}, {0, -1}, {0, 1},
				{-2, 0}, {2, 0}, {0, -2}, {0, 2}
				}; // Left, Right, Up, Down
		
//		int[][] directions = {{-1, -1}, {-1, 1}, {1, -1}, {1, 1}}; // NW, SW, NE, SE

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
		int turn = GameLogic.getInstance().getGameTurnCount();
		if (unmovableTurn >= turn) return new ArrayList<MapSquare>();
		
		ArrayList<ArrayList<MapSquare>> all = mapPane.getAllCells();
		ArrayList<MapSquare> tmp = new ArrayList<MapSquare>();
//		int[][] directions = {
//				{-1, 0}, {1, 0}, {0, -1}, {0, 1},
//				{-2, 0}, {2, 0}, {0, -2}, {0, 2}
//				}; // Left, Right, Up, Down
		
		if (turn % 2 == 0) {
			return tmp;
		}
		
		int[][] directions = {
				{-1, 0}, {1, 0}, {0, -1}, {0, 1}, // Left, Right, Up, Down
				{-1, -1}, {-1, 1}, {1, -1}, {1, 1} // NW, SW, NE, SE
			}; 
		

        for (int[] direction : directions) {
            int newX = getPosX() + direction[0];
            int newY = getPosY() + direction[1];
            
            if (newX >= 0 && newX < all.get(0).size() && newY >= 0 && newY < all.size()) {
            	MapSquare sq = all.get(newY).get(newX);
            	if (sq.isPlayerValidMove()) {
            		tmp.add(sq);
            	};
            }
        }
		return tmp;
	}

}
