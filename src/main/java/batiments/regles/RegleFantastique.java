package batiments.regles;

import batiments.Batiment;
import personnages.interfaces.EtreFantastique;
import personnages.Personnage;

public class RegleFantastique implements RegleAdmission {
	 
	@Override
	public boolean autorise(Batiment b, Personnage p) {
		return p instanceof EtreFantastique;
	}
	
}
