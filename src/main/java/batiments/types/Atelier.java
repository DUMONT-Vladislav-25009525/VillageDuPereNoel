package batiments.types;

import java.util.List;

import batiments.Activite;
import batiments.Batiment;
import batiments.regles.RegleOu;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;

public class Atelier extends Batiment {
	
	private static final double SUPERFICIE = 150.0;
	private static final int CAPACITE = 20;
	
	public Atelier() {
		super(SUPERFICIE, CAPACITE, List.of(Activite.TRAVAILLER), List.of(
				new RegleOu(
						(batiment, personnage) -> personnage instanceof Lutin,
						(batiment, personnage) -> personnage instanceof FeeDeNoel)));
    }
}
