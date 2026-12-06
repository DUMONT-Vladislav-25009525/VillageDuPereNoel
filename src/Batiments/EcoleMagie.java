package Batiments;

import java.util.List;

public class EcoleMagie extends Batiment{
	
	private static final double SUPERFICIE = 1000.0;
	private static final int CAPACITE = 1500;

	protected EcoleMagie() {
		super(SUPERFICIE, CAPACITE, List.of(Activite.COMPORTEMENT_FANTASTIQUE), List.of(new RegleFantastique()));
	}

}
