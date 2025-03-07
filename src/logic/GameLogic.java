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
import unit.enemy.EnemyUnit;
import unit.player.PlayerUnit;
import unit.utils.TreasureUnit;

public class GameLogic {
	public static GameLogic instance;
	private GameUI gameUI;
	private MapPane mapPane;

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

			playerUnit.updateSkillTurn();
			skill = null;

			ArrayList<MapSquare> clickable = playerUnit.getMoveableSquare(mapPane);
			mapPane.setPlayerMoveableTiles(clickable);

			gameUI.getControlSidebar().onNewTurn();

		} else if (gameTurn == GameTurn.ENEMY) {

			for (EnemyUnit eu : enemyUnits) {
				// Enemy Walk
				ArrayList<MapSquare> walkable = eu.getMoveableSquare(mapPane);
				if (walkable.size() > 0) {

					MapSquare targetSquare = mapPane.getCellByPos(playerUnit.getPosX(), playerUnit.getPosY());

					// Distract;
					if (playerUnit.isSkillActivated(SkillList.DISTRACT_POD)) {
						targetSquare = playerUnit.getSkill(SkillList.DISTRACT_POD).getTargetSquare();
					}

					int minDistance = Integer.MAX_VALUE;
					MapSquare minSquare;

					if (playerUnit.isSkillActivated(SkillList.CAMOUFLAGE)
							|| playerUnit.isSkillActivated(SkillList.FLASH)) {
						minSquare = walkable.get(new Random().nextInt(walkable.size()));
					} else {
						minSquare = walkable.get(0);
						for (MapSquare sq : walkable) {
							int dist = bfsSquarePane(sq, targetSquare);
							if (dist < minDistance && dist >= 0) {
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
		Skill sk = playerUnit.getSkill(sl);
		skill = sl;

		switch (sl) {
			case CAMOUFLAGE -> {
				playerUnit.activateSkill(sl, 1);
				playerUnit.setOpacity(0.5);
				sk.setCallback(() -> {
					playerUnit.setOpacity(1);
				});
			}
			case DASH -> {
				playerUnit.activateSkill(sl, 1);
				ArrayList<MapSquare> clickable = playerUnit.getMoveableSquare(mapPane);
				mapPane.setPlayerMoveableTiles(clickable);
			}
			case ROARING_POD -> {
				playerUnit.activateSkill(sl, 2);
				ArrayList<MapSquare> mapSqArr = Utils.getWalkable(mapPane, playerUnit.getPosX(), playerUnit.getPosY(), 3);
				mapPane.requestMapAction(mapSqArr);
			}
			case DISTRACT_POD -> {
				playerUnit.activateSkill(sl, 2);
				ArrayList<MapSquare> mapSqArr = Utils.getWalkable(mapPane, playerUnit.getPosX(), playerUnit.getPosY(), 3);
				mapPane.requestMapAction(mapSqArr);
			}
			case SLEEP_SPELL -> {
				playerUnit.activateSkill(sl, 2);
				ArrayList<MapSquare> tmp = new ArrayList<>();
				for (EnemyUnit eu : this.enemyUnits) {
					tmp.add(mapPane.getCellByPos(eu.getPosX(), eu.getPosY()));
				}
				mapPane.requestMapAction(tmp);
			}
			case FLASH -> {
				playerUnit.activateSkill(sl, 2);
				ArrayList<MapSquare> mapSqArr = Utils.getWalkable(mapPane, playerUnit.getPosX(), playerUnit.getPosY(), 2);
				for (MapSquare mapSquare : mapSqArr) {
					if (mapSquare.getUnitOccupied() instanceof EnemyUnit) {
						EnemyUnit eu = (EnemyUnit) mapSquare.getUnitOccupied();
						eu.setSeeable(false);
						sk.setCallback(() -> {
							eu.setSeeable(true);
						});
						mapPane.setEnemySeeableTiles();
					}
				}
			}
		}
	}

	public void onMapAction(MapSquare mapSqaure) {
		Skill sk = playerUnit.getSkill(skill);
		
		switch (skill) {
			case SLEEP_SPELL -> {
				EnemyUnit eu = (EnemyUnit) mapSqaure.getUnitOccupied();
				eu.setMovable(false);
				eu.setSeeable(false);
				
				sk.setCallback(() -> {
					eu.setMovable(true);
					eu.setSeeable(true);
				});
	
				mapPane.setEnemySeeableTiles();
			}
			case DISTRACT_POD -> {
				sk.setTargetSquare(mapSqaure);
			}
			case ROARING_POD -> {
				mapSqaure.setEnemyCanWalk(true);
				sk.setCallback(() -> {
					mapSqaure.setEnemyCanWalk(false);
				});
			}
			default -> {}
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

	public int bfsSquarePane(MapSquare from, MapSquare to) {
		int[][] directions = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } }; // Right, Left, Down, Up
		ArrayList<ArrayList<MapSquare>> cellList = mapPane.getAllCells();

		int toX = to.getPosX();
		int toY = to.getPosY();

		int rows = cellList.size();
		int cols = cellList.get(0).size();

		Queue<int[]> queue = new LinkedList<>();
		boolean[][] visited = new boolean[rows][cols];

		queue.add(new int[]{from.getPosX(), from.getPosY(), 0}); // Start from MapSquare "from" with 0 steps
		visited[from.getPosY()][from.getPosX()] = true;

		while (!queue.isEmpty()) {
			int[] current = queue.poll();

			if (current[0] == toX && current[1] == toY) {
				return current[2];
			}

			for (int[] dir : directions) {
				int newX = current[0] + dir[1];
				int newY = current[1] + dir[0];

				if (newY >= 0 && newY < rows && newX >= 0 && newX < cols) {
					MapSquare newCell = mapPane.getCellByPos(newX, newY);
					if (newCell.isEnemyValidPath() && !visited[newY][newX]) {
						queue.add(new int[]{newX, newY, current[2] + 1});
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

	public PlayerUnit getPlayerUnit() {
		return playerUnit;
	}

}