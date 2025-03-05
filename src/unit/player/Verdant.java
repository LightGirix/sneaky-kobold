package unit.player;

public class Verdant extends PlayerUnit {
	public static final String URL = "Verdant.png";
	
	public Verdant() {
		super("Verdant", URL);
	}
	
	@Override
	public PlayerUnit clone() {
		return new Verdant();
	}
}
