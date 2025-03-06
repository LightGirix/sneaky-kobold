package logic;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;

public class Utils {
	public static ArrayList<MapSquare> getWalkable(MapPane mapPane, int posX, int posY) {
		ArrayList<ArrayList<MapSquare>> all = mapPane.getAllCells();
		ArrayList<MapSquare> tmp = new ArrayList<>();
		
		int maxX = all.get(0).size();
		int maxY = all.size();

		for (int y = -1; y <= 1; y++) {
			for (int x = -1; x <= 1; x++) {
				int newX = posX + x;
				int newY = posY + y;

				if (newX >= 0 && newX < maxX && newY >= 0 && newY < maxY) {

					MapSquare sq = all.get(newY).get(newX);
					if (x != 0 && y != 0) {
						if (sq.isUsable()) {
							tmp.add(sq);

							if (newY + y >= 0 && newY + y < maxY && newX + x >= 0 && newX + x < maxX
									&& all.get(newY + y).get(newX + x).isUsable())
								tmp.add(all.get(newY + y).get(newX + x));
						}
					}

					if (x != 0 || y != 0) {
						if (sq.isUsable()) {
							tmp.add(sq);

							if (x != 0) {
								
								if (newX + x >= 0 && newX + x < maxX && all.get(newY).get(newX + x).isUsable())
									tmp.add(all.get(newY).get(newX + x));
							}
							if (y != 0) {
								if (newY + y >= 0 && newY + y < maxY && all.get(newY + y).get(newX).isUsable())
									tmp.add(all.get(newY + y).get(newX));
							}
						}
					}
				}
			} // end for
		} // end for
		return tmp;
	}
}
