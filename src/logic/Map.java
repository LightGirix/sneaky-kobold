package logic;

import java.util.List;

import unit.BaseUnit;
import unit.enemy.EnemyUnit;
import unit.player.PlayerUnit;
import unit.utils.TreasureUnit;

public class Map {
	private List<List<Integer>> tiles;
	private PlayerUnit playerUnit;
	private List<EnemyUnit> enemyUnit;
	private TreasureUnit treasureUnit;
	
	private Double zoomOutScaleLimit;
	private Double zoomInScaleLimit;
	
	public Map() {
		
	}

	public List<List<Integer>> getTiles() {
		return tiles;
	}

	public void setTiles(List<List<Integer>> tiles) {
		this.tiles = tiles;
	}

	public PlayerUnit getPlayerUnit() {
		return playerUnit;
	}

	public void setPlayerUnit(PlayerUnit playerUnit) {
		this.playerUnit = playerUnit;
	}

	public List<EnemyUnit> getEnemyUnit() {
		return enemyUnit;
	}

	public void setEnemyUnit(List<EnemyUnit> enemyUnit) {
		this.enemyUnit = enemyUnit;
	}

	public TreasureUnit getTreasureUnit() {
		return treasureUnit;
	}

	public void setTreasureUnit(TreasureUnit treasure) {
		this.treasureUnit = treasure;
	}

	public Double getZoomOutScaleLimit() {
		return zoomOutScaleLimit;
	}

	public void setZoomOutScaleLimit(Double zoomOutScaleLimit) {
		this.zoomOutScaleLimit = zoomOutScaleLimit;
	}

	public Double getZoomInScaleLimit() {
		return zoomInScaleLimit;
	}

	public void setZoomInScaleLimit(Double zoomInScaleLimit) {
		this.zoomInScaleLimit = zoomInScaleLimit;
	}

}
