package buildings.rules;

import buildings.Building;
import characters.Npc;

/** Represents SameSpeciesRule in the Santa's Village simulation. */
public class SameSpeciesRule implements AdmissionRule {
	
	@Override
	/** Executes allows. */
	public boolean allows(Building b, Npc p) {
		for (Npc present : b.getCharacters()) {
		    if (present.getClass() != p.getClass()) {
		    	return false;
		    }
		}
		return true;
	}
	
}
