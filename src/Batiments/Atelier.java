package Batiments;

import java.util.List;

public class Atelier extends Batiment{
	
	private static final double SUPERFICIE = 150.0;
	private static final int CAPACITE = 20;
	
	public Atelier() {
		super(SUPERFICIE, CAPACITE, List.of(Activite.TRAVAILLER), List.of(new RegleTravailleur()) );
    }
}
