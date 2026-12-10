package buildings.rules;

import buildings.Building;
import characters.interfaces.FantasticBeing;
import characters.Npc;

/** Represents FantasticRule in the Santa's Village simulation. */
public class FantasticRule implements AdmissionRule {
	 
	@Override
	/** Executes allows. */
	public boolean allows(Building b, Npc p) {
		return p instanceof FantasticBeing;
	}
	
}
