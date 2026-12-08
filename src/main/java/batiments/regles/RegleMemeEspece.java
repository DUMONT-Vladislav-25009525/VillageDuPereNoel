package batiments.regles;

import batiments.Batiment;
import personnages.Personnage;

public class RegleMemeEspece implements RegleAdmission {
	
	@Override
	public boolean autorise(Batiment b, Personnage p) {
		for (Personnage present : b.getPersonnages()) {
		    if (present.getClass() != p.getClass()) {
		    	return false;
		    }
		}
		return true;
	}
	
}
