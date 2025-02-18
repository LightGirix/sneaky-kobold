import java.util.ArrayList;

public class Welcome {

	public static void main(String[] args) {
		ArrayList<String> teamMembers = new ArrayList<String>();
		teamMembers.add("Neab");
		teamMembers.add("Boss");
		teamMembers.add("Moo");
		
		for (String member : teamMembers) {
			System.out.println("Welcome " + member + " to the team!");
		}
	}

}
