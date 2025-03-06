package logic;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;

import gui.GameUI;
import gui.MapPane;
import gui.MapSquare;
import io.MapParser;
import skills.Skill;
import skills.SkillList;
import unit.BaseUnit;
import unit.enemy.EnemyUnit;
import unit.enemy.PatrolScout;
import unit.enemy.PatrolSoldier;
import unit.enemy.Ward;
import unit.player.PlayerUnit;
import unit.utils.TreasureUnit;

public class GameLogic {
	public static GameLogic instance;
	private GameUI gameUI;
	private MapPane mapPane;

	private int mapWidth;
	private int mapHeight;
	private PlayerUnit playerUnit;
	private List<EnemyUnit> enemyUnits;
	private TreasureUnit treasureUnit;

	private SkillList skill;

	private int gameTurnCount;

	private GameTurn gameTurn;

	private GameLogic() {
		instance = this;
	}

	public void startGame(GameUI gameUI, MapPane mapPane, String mapfile, PlayerUnit playerUnit) {
		this.gameUI = gameUI;
		this.mapPane = mapPane;
		Map map = MapParser.readFile(mapfile, playerUnit);
		mapPane.setupInteraction(map.getZoomOutScaleLimit(), map.getZoomInScaleLimit());
		mapPane.setupMapSquare(map.getTiles());

		this.playerUnit = map.getPlayerUnit();
		mapPane.addPlayerUnit(playerUnit);

		// Add Enemy Unit
		this.enemyUnits = map.getEnemyUnit();
		for (EnemyUnit eu : this.enemyUnits) {
			mapPane.addEnemyUnit(eu);
		}

		// Setup Treasure
		if (map.getTreasureUnit() != null) {
			this.treasureUnit = map.getTreasureUnit();
			mapPane.addTreasureUnit(treasureUnit);
		}

		gameTurnCount = 1;
		gameTurn = GameTurn.PLAYER;
		updateGameTurn();

	}

	public void updateGameTurn() {

		if (gameTurn == GameTurn.PLAYER) {
			// Update Enemy Seeable
//			System.out.println(gameTurnCount);
			mapPane.setEnemySeeableTiles();

			if (checkPlayerFail()) { // check after enemy move
				gameUI.handleLevelFail();
				return;
			}

			playerUnit.deactivateAllSkill();
			skill = null;

			ArrayList<MapSquare> clickable = playerUnit.getMoveableSquare(mapPane);
			mapPane.setPlayerMoveableTiles(clickable);

			gameUI.getControlSidebar().onNewTurn();

		} else if (gameTurn == GameTurn.ENEMY) {
			// TODO: Add Enemy Logic

			for (EnemyUnit eu : enemyUnits) {
				// unset last Seeable tile
//				for (MapSquare mapSquare : eu.getSeeableSquare(mapPane)) {
//					mapSquare.unsetEnemyCanSee();
//				}
				// Enemy Walk
				MapSquare targetSquare = mapPane.getCellByPos(playerUnit.getPosX(), playerUnit.getPosY());

				ArrayList<MapSquare> walkable = eu.getMoveableSquare(mapPane);
				if (walkable.size() > 0) {

					int minDistance = Integer.MAX_VALUE;
					MapSquare minSquare;

					if (playerUnit.isSkillActivated(SkillList.CAMOUFLAGE)
							|| playerUnit.isSkillActivated(SkillList.FLASH)) {
						minSquare = walkable.get(new Random().nextInt(walkable.size()));
					} else {
						minSquare = walkable.get(0);
						for (MapSquare sq : walkable) {
							int dist = bfsSquarePane(sq, targetSquare);
							if (dist < minDistance && dist > 0) {
								minDistance = dist;
								minSquare = sq;
							}
						}
					}
					mapPane.enemyMove(eu, minSquare);
					eu.setMove(minSquare.getPosX(), minSquare.getPosY());
				}
			}

			gameTurn = GameTurn.PLAYER;
			gameTurnCount++;
			updateGameTurn();
		}
	}

	public void handlePlayerSkill(SkillList sl) {
		skill = sl;
		playerUnit.activateSkill(sl);

		switch (sl) {
			case DASH -> {
				ArrayList<MapSquare> clickable = playerUnit.getMoveableSquare(mapPane);
				mapPane.setPlayerMoveableTiles(clickable);
			}
			case ROARING_POD -> {
	
			}
			case DISTRACT_POD -> {
			}
			case SLEEP_SPELL -> {
				ArrayList<MapSquare> tmp = new ArrayList<>();
				for (EnemyUnit eu : this.enemyUnits) {
					tmp.add(mapPane.getCellByPos(eu.getPosX(), eu.getPosY()));
				}
				mapPane.requestMapAction(tmp);
			}
			case INCAPACITATE -> {
	
			}
			case FLASH -> {
				ArrayList<MapSquare> mapSqArr = Utils.getWalkable(mapPane, playerUnit.getPosX(), playerUnit.getPosY());
				for (MapSquare mapSquare : mapSqArr) {
					if (mapSquare.getUnitOccupied() instanceof EnemyUnit) {
						EnemyUnit eu = (EnemyUnit) mapSquare.getUnitOccupied();
						eu.setUnseeableTurn(gameTurnCount + 2);
						mapPane.setEnemySeeableTiles();
					}
				}
			}
		}
	}

	public void onMapAction(MapSquare mapSqaure) {
		switch (skill) {
			case SLEEP_SPELL -> {
				EnemyUnit eu = (EnemyUnit) mapSqaure.getUnitOccupied();
				eu.setUnmovableTurn(gameTurnCount + 2);
				eu.setUnseeableTurn(gameTurnCount + 2);
	
				mapPane.setEnemySeeableTiles();
			}
		}
	}

	public void handlePlayerUnitMoving() {
		gameUI.getControlSidebar().onPlayerUnitMoving();
	}

	public void handlePlayerUnitMoved(int x, int y) {
		playerUnit.setPosX(x);
		playerUnit.setPosY(y);

		if (checkPlayerFail()) { // check after player move
			gameUI.handleLevelFail();
			return;
		} else if (checkPlayerCompleted()) {
			gameUI.handleLevelCompleted();
			return;
		}

		gameTurn = GameTurn.ENEMY;
		updateGameTurn();
	}

	public boolean checkPlayerCompleted() {
		int playerX = playerUnit.getPosX();
		int playerY = playerUnit.getPosY();

		if (playerX == treasureUnit.getPosX() && playerY == treasureUnit.getPosY()) {
			return true;
		}

		return false;
	}

	public boolean checkPlayerFail() {
		if (playerUnit.isSkillActivated(SkillList.CAMOUFLAGE))
			return false;

		int playerX = playerUnit.getPosX();
		int playerY = playerUnit.getPosY();

		for (EnemyUnit eu : enemyUnits) {
			for (MapSquare mapSquare : eu.getSeeableSquare(mapPane)) {
				int seeX = mapSquare.getPosX();
				int seeY = mapSquare.getPosY();

				if (playerX == seeX && playerY == seeY) {
					return true;
				}
			}
		}

		return false;
	}

	static class Cell {
		int x, y, steps;

		Cell(int x, int y, int s) {
			this.x = x;
			this.y = y;
			this.steps = s;
		}
	}

	public int bfsSquarePane(MapSquare from, MapSquare to) {
		int[][] directions = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } }; // Right, Left, Down, Up
		ArrayList<ArrayList<MapSquare>> cellList = mapPane.getAllCells();

		int toX = to.getPosX();
		int toY = to.getPosY();

		int rows = cellList.size();
		int cols = cellList.get(0).size();

		Queue<Cell> queue = new LinkedList<>();
		boolean[][] visited = new boolean[rows][cols];

		queue.add(new Cell(from.getPosX(), from.getPosY(), 0)); // Start from MapSquare "from" with 0 steps
		visited[from.getPosY()][from.getPosX()] = true;

		while (!queue.isEmpty()) {
			Cell current = queue.poll();

			if (current.x == toX && current.y == toY) {
				return current.steps;
			}

			for (int[] dir : directions) {
				int newX = current.x + dir[1];
				int newY = current.y + dir[0];

				if (newY >= 0 && newY < rows && newX >= 0 && newX < cols) {
					MapSquare newCell = mapPane.getCellByPos(newX, newY);
					if (newCell.isEnemyValidPath() && !visited[newY][newX]) {
						queue.add(new Cell(newX, newY, current.steps + 1));
						visited[newY][newX] = true;
					}
				}
			}
		}

		return -1;
	}

	public static GameLogic getInstance() {
		if (instance == null) {
			return new GameLogic();
		}

		return instance;
	}

	public int getGameTurnCount() {
		return gameTurnCount;
	}

	public int getMapWidth() {
		return mapWidth;
	}

	public int getMapHeight() {
		return mapHeight;
	}

	public MapPane getMapPane() {
		return mapPane;
	}

	public void setMapPane(MapPane mapPane) {
		this.mapPane = mapPane;
	}

	public PlayerUnit getPlayerUnit() {
		return playerUnit;
	}

	public void setPlayerUnit(PlayerUnit playerUnit) {
		this.playerUnit = playerUnit;
	}

	public List<EnemyUnit> getEnemyUnits() {
		return enemyUnits;
	}

	public void setEnemyUnits(List<EnemyUnit> enemyUnits) {
		this.enemyUnits = enemyUnits;
	}

}