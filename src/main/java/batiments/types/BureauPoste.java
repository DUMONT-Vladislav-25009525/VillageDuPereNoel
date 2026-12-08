package batiments.types;

import batiments.Activite;
import batiments.Batiment;
import batiments.regles.RegleElfePostier;

import java.util.List;

public class BureauPoste extends Batiment {
	
	private static final double SUPERFICIE = 50.0;
	private static final int CAPACITE = 5;

	public BureauPoste() {
		super(SUPERFICIE, CAPACITE,List.of(Activite.TRAVAILLER), List.of(new RegleElfePostier()));
	}

}
