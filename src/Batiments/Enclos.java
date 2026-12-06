package Batiments;

import java.util.List;

public class Enclos extends Batiment{

	private static final double SUPERFICIE = 120.0;
	private static final int CAPACITE = 15;
	
	// définir si l'état d'ouverture des enclos peut évoluer
	
	protected Enclos() {
		super(SUPERFICIE, CAPACITE, List.of(Activite.SE_REPOSER), List.of(new RegleMemeEspece()));
	}
	
	protected Enclos(boolean ouvert) {
		super(SUPERFICIE, CAPACITE, List.of(Activite.SE_REPOSER), List.of(new RegleMemeEspece()), ouvert);
	}
	
	

}
