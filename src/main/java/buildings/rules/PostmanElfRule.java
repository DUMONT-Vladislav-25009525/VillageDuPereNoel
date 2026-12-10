package buildings.rules;

import buildings.Building;
import characters.humanoids.PostmanElf;
import characters.Npc;

public class PostmanElfRule implements AdmissionRule{
	 
	@Override
	public boolean allows(Building b, Npc p) {
		return p instanceof PostmanElf;
	}

}