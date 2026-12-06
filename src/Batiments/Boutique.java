package Batiments;

import java.util.List;

public class Boutique extends Batiment{
	
	private static final double SUPERFICIE = 50.0;
	private static final int CAPACITE = 5;

	protected Boutique(double superficie, int capaciteAccueil, List<Activite> activites, List<RegleAdmission> regles) {
		super(SUPERFICIE, CAPACITE, List.of(Activite.SE_DIVERTIR), List.of(new RegleDivertissant()));
	}

}
