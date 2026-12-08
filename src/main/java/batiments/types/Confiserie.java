package batiments.types;

import batiments.Activite;
import batiments.Batiment;
import batiments.regles.RegleTous;

import java.util.List;

public class Confiserie extends Batiment {
	
	private static final double SUPERFICIE = 150.0;
	private static final int CAPACITE = 20;
    
	public Confiserie() {
		super(SUPERFICIE, CAPACITE, List.of(Activite.SE_RESTAURER), List.of(new RegleTous()));
	}

}
