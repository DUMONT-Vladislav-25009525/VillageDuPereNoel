package Batiments;

import personnages.Personnage;
import personnages.Travailleur;

public class RegleTravailleur implements RegleAdmission{
	 
	@Override
	public boolean autorise(Batiment b, Personnage p) {
		return p instanceof Travailleur;
	}
	
}
