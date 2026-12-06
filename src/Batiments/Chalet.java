package Batiments;

import java.util.List;

public class Chalet extends Batiment{
	
	private static final double SUPERFICIE = 200.0;
	private static final int CAPACITE = 10;
	
	protected Chalet() {
		super(SUPERFICIE, CAPACITE, List.of(Activite.SE_REPOSER), List.of(new RegleMemeSexe()));
		
	}
}
