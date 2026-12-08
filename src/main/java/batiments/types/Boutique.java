package batiments.types;

import batiments.Activite;
import batiments.Batiment;
import batiments.regles.RegleHumanoide;

import java.util.List;

public class Boutique extends Batiment {
	
	private static final double SUPERFICIE = 50.0;
	private static final int CAPACITE = 5;

	public Boutique() {
		super(SUPERFICIE, CAPACITE, List.of(Activite.SE_DIVERTIR),
				List.of(new RegleHumanoide()));
	}

}
