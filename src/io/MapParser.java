package io;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import logic.Map;
import unit.enemy.*;
import unit.player.PlayerUnit;
import unit.utils.TreasureUnit;

public class MapParser {
	public static Map readFile(String fileName, PlayerUnit playerUnit) {
		try  {
			
			InputStream inputStream = ClassLoader.getSystemResourceAsStream(fileName);
			try (Scanner scanner = new Scanner(inputStream)) {
				Map map = new Map();
				while (scanner.hasNextLine()) {
					String header = scanner.nextLine().trim();
					if (header.equals("<Map>")) {
						List<List<Integer>> tiles = new ArrayList<>();	
						
						while (scanner.hasNextLine()) {
							String line = scanner.nextLine().trim();
							if (line.equals("")) break;
							
							String[] values = line.split(",");
							List<Integer> row = new ArrayList<>();
							for (String value : values) {
								row.add(Integer.parseInt(value.trim()));
							}
							tiles.add(row);
						}
						
						map.setTiles(tiles);
					}  else if (header.equals("<ZoomOutScaleLimit>")) {
						Double zoomOutScaleLimit = Double.valueOf(scanner.nextLine().trim());
						
						map.setZoomOutScaleLimit(zoomOutScaleLimit);
					}  else if (header.equals("<ZoomInScaleLimit>")) {
						Double zoomInScaleLimit = Double.valueOf(scanner.nextLine().trim());
						
						map.setZoomInScaleLimit(zoomInScaleLimit);
					} else if (header.equals("<Player>")) {
						String line = scanner.nextLine().trim();
						String[] values = line.split(",");
						int posX = Integer.parseInt(values[0].trim());
						int posY = Integer.parseInt(values[1].trim());
						playerUnit.setMove(posX, posY);
						
						map.setPlayerUnit(playerUnit);
					} else if (header.equals("<Enemy>")) {
						List<EnemyUnit> enemyUnits = new ArrayList<>();	
						
						while (scanner.hasNextLine()) {
							String line = scanner.nextLine().trim();
							if (line.equals("")) break;
							
							String[] values = line.split(",");
							EnemyUnit enemyUnit = getEnemyUnit(values[0].trim());
							int posX = Integer.parseInt(values[1].trim());
							int posY = Integer.parseInt(values[2].trim());
							enemyUnit.setMove(posX, posY);
							
							enemyUnits.add(enemyUnit);
						}
						
						map.setEnemyUnit(enemyUnits);
					} else if (header.equals("<Treasure>")) {
						String line = scanner.nextLine().trim();
						String[] values = line.split(",");
						int posX = Integer.parseInt(values[0].trim());
						int posY = Integer.parseInt(values[1].trim());
						TreasureUnit t = new TreasureUnit();
						t.setMove(posX, posY);
						
						map.setTreasureUnit(t);
					}
				}

				return map;
			}
			
		} catch (Exception e) {
			System.out.println("There was an error parsing the file: " + fileName);
			e.printStackTrace();
			return null;
		}
	}
	
	private static EnemyUnit getEnemyUnit(String enemyName) {
		if (enemyName.equals("PatrolScout")) {
			return new PatrolScout();
		} else if (enemyName.equals("PatrolSoldier")) {
			return new PatrolSoldier();
		} else if (enemyName.equals("Ward")) {
			return new Ward();
		}
		return null;
	}
}
