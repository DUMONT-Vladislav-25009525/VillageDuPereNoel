package buildings.rules;

import buildings.Building;
import characters.Npc;

public class SameSpeciesRule implements AdmissionRule {
	
	@Override
	public boolean allows(Building b, Npc p) {
		for (Npc present : b.getCharacters()) {
		    if (present.getClass() != p.getClass()) {
		    	return false;
		    }
		}
		return true;
	}
	
}
