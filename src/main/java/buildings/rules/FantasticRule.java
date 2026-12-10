package buildings.rules;

import buildings.Building;
import characters.interfaces.FantasticBeing;
import characters.Npc;

public class FantasticRule implements AdmissionRule {
	 
	@Override
	public boolean allows(Building b, Npc p) {
		return p instanceof FantasticBeing;
	}
	
}
