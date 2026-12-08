package batiments.types;

import batiments.Activite;
import batiments.Batiment;
import batiments.regles.RegleFantastique;

import java.util.List;

public class EcoleMagie extends Batiment {
	
	private static final double SUPERFICIE = 350.0;
	private static final int CAPACITE = 50;

	public EcoleMagie() {
		super(SUPERFICIE, CAPACITE, List.of(Activite.COMPORTEMENT_FANTASTIQUE), List.of(new RegleFantastique()));
	}

}
