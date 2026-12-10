package buildings.rules;
import buildings.Building;
import characters.Npc;

public class AllRule implements AdmissionRule {
	
	@Override
	public boolean allows(Building b, Npc p) {
		return true;
	}
	
}