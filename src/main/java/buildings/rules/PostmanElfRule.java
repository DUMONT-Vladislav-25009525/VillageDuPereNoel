package buildings.rules;

import buildings.Building;
import characters.humanoids.PostmanElf;
import characters.Npc;

/** Represents PostmanElfRule in the Santa's Village simulation. */
public class PostmanElfRule implements AdmissionRule{
	 
	@Override
	/** Executes allows. */
	public boolean allows(Building b, Npc p) {
		return p instanceof PostmanElf;
	}

}
