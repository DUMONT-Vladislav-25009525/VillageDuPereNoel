package buildings.rules;

import buildings.Building;
import characters.Humanoid;
import characters.Npc;

/** Represents SameGenderRule in the Santa's Village simulation. */
public class SameGenderRule implements AdmissionRule{
	
	@Override
	/** Executes allows. */
	public boolean allows(Building b, Npc p) {
		if (!(p instanceof Humanoid)) return false;

		for (Npc present : b.getCharacters()) {
		    if (present.getGender() != p.getGender()) return false;
		}
		return true;
	}

}
