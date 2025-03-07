package skills;

import gui.MapSquare;

public class Skill {
	private String name;
	private String description;
	private int cooldown;
	private boolean activated;
	
	private MapSquare targetSquare;
	private int activateTurnLeft = 0;
	private Runnable callback;
	

	public Skill(String name, String description, int cooldownTurn) {
		setName(name);
		setDescription(description);
		setCooldown(cooldownTurn);
	}

	public void activate(int turnCount) {
		this.activated = true;
		setActivateTurnLeft(turnCount);
	}
	
	public void deactivate() {
		this.activated = false;
		setActivateTurnLeft(0);
	}
	
	public void updateSkillTurn() {
		if (activateTurnLeft > 0) {
			activateTurnLeft--;
			
			if (activateTurnLeft == 0) {
				activated = false;
				if (callback != null) {
					callback.run();
					callback = null;
				}
			}
		}
	}
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getCooldown() {
		return cooldown;
	}

	public void setCooldown(int cooldown) {
		this.cooldown = cooldown;
	}

	public boolean isActivated() {
		return activated;
	}

	public MapSquare getTargetSquare() {
		return targetSquare;
	}

	public void setTargetSquare(MapSquare targetSquare) {
		this.targetSquare = targetSquare;
	}

	public void setActivateTurnLeft(int activateTurnLeft) {
		this.activateTurnLeft = activateTurnLeft;
	}
	
	public void setCallback(Runnable callback) {
		this.callback = callback;
	}

}
