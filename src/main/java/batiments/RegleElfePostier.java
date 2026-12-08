package batiments;

import personnages.ElfePostier;
import personnages.Personnage;

public class RegleElfePostier implements RegleAdmission{
	 
	@Override
	public boolean autorise(Batiment b, Personnage p) {
		return p instanceof ElfePostier;
	}

}