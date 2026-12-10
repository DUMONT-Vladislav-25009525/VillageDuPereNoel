package buildings.rules;
import buildings.Building;
import characters.Npc;

/** Represents AllRule in the Santa's Village simulation. */
public class AllRule implements AdmissionRule {
	
	@Override
	/** Executes allows. */
	public boolean allows(Building b, Npc p) {
		return true;
	}
	
}
