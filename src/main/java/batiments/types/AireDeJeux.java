package batiments.types;

import batiments.Activite;
import batiments.Batiment;
import batiments.regles.RegleDivertissant;
import batiments.regles.RegleFantastique;
import batiments.regles.RegleOu;

import java.util.List;

public class AireDeJeux extends Batiment {
	
	private static final double SUPERFICIE = 250.0;
	private static final int CAPACITE = 50;
	private static final boolean OUVERT = true;

	public AireDeJeux() {
		super(SUPERFICIE, CAPACITE,
				List.of(
					    Activite.SE_DIVERTIR,
					    Activite.COMPORTEMENT_FANTASTIQUE),
				List.of(new RegleOu(new RegleDivertissant(), new RegleFantastique())), OUVERT);
	}

	@Override
	protected void degradation() {
		salir();
	}
}
