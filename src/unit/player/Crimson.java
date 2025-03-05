package unit.player;

public class Crimson extends PlayerUnit {
	public static final String URL = "Crimson.png";
	
	public Crimson() {
		super("Crimson", URL);
	}

	@Override
	public PlayerUnit clone() {
		return new Crimson();
	}
}
