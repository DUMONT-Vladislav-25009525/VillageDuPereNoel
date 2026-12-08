package batiments.types;

import batiments.Activite;
import batiments.Batiment;
import batiments.regles.RegleCreature;
import batiments.regles.RegleEt;
import batiments.regles.RegleMemeEspece;

import java.util.List;

public class Enclos extends Batiment {

	private static final double SUPERFICIE = 120.0;
	private static final int CAPACITE = 15;
	
	public Enclos() {
		super(SUPERFICIE, CAPACITE, List.of(Activite.SE_REPOSER),
				List.of(new RegleEt(new RegleCreature(), new RegleMemeEspece())));
	}

	public Enclos(boolean ouvert) {
		super(SUPERFICIE, CAPACITE, List.of(Activite.SE_REPOSER),
				List.of(new RegleEt(new RegleCreature(), new RegleMemeEspece())), ouvert);
	}
	

}
