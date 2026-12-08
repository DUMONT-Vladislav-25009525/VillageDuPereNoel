package batiments.regles;

import batiments.Batiment;
import personnages.Humanoide;
import personnages.Personnage;

public class RegleMemeSexe implements RegleAdmission{
	
	@Override
	public boolean autorise(Batiment b, Personnage p) {
		if (!(p instanceof Humanoide)) return false;

		for (Personnage present : b.getPersonnages()) {
		    if (present.getSexe() != p.getSexe()) return false;
		}
		return true;
	}

}
