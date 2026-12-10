package buildings.rules;

import buildings.Building;
import characters.Humanoid;
import characters.Npc;

public class SameGenderRule implements AdmissionRule{
	
	@Override
	public boolean allows(Building b, Npc p) {
		if (!(p instanceof Humanoid)) return false;

		for (Npc present : b.getCharacters()) {
		    if (present.getGender() != p.getGender()) return false;
		}
		return true;
	}

}
