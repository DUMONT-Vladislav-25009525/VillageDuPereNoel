package batiments;

import personnages.EtreFantastique;
import personnages.Personnage;

public class RegleFantastique implements RegleAdmission {
	 
	@Override
	public boolean autorise(Batiment b, Personnage p) {
		return p instanceof EtreFantastique;
	}
	
}
