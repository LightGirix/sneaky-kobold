package skills;

public class Skill {
	private String name;
	private String description;
	private int cooldown;
	private boolean activated;

	public Skill(String name, String description, int cooldownTurn) {
		setName(name);
		setDescription(description);
		setCooldown(cooldownTurn);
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

	public void setActivated(boolean activated) {
		this.activated = activated;
	}

}
