package logic;

import java.util.ArrayList;

import gui.MapPane;
import gui.MapSquare;

public class Utils {
	// DDA Algorithm
	public static ArrayList<MapSquare> getWalkable(MapPane mapPane, int posX, int posY, int r) {
		ArrayList<ArrayList<MapSquare>> all = mapPane.getAllCells();
		ArrayList<MapSquare> tmp = new ArrayList<>();
		
		int maxX = all.get(0).size();
		int maxY = all.size();

		for (int y = -r; y <= r; y++) {
			for (int x = -r; x <= r; x++) {
				int dx = x;
				int dy = y;
				
				int step = Math.max(Math.abs(dx), Math.abs(dy));
				
				double xInc = dx / (double) step;
				double yInc = dy / (double) step;
				
				double baseX = posX;
				double baseY = posY;
				
				for (int i = 0; i < step; i++) {
					baseX = baseX + xInc;
					baseY = baseY + yInc;
					
					int xIdx = (int) Math.round(baseX);
					int yIdx = (int) Math.round(baseY);
					
					
					if (xIdx < 0 || xIdx >= maxX || yIdx < 0 || yIdx >= maxY) break;
					if (!all.get(yIdx).get(xIdx).isUsable()) break;
					
					tmp.add(all.get(yIdx).get(xIdx));
				}
			}
		}
		
		return tmp;
	}
}
