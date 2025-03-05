package unit.player;

public class Azure extends PlayerUnit {
	public static final String URL = "Azure.png";
	
	public Azure() {
		super("Azure", URL);
	}
	
	@Override
	public PlayerUnit clone() {
		return new Azure();
	}
}
