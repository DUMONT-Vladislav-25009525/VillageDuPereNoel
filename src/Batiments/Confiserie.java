package Batiments;

import java.util.List;

public class Confiserie extends Batiment{
	
	private static final double SUPERFICIE = 150.0;
	private static final int CAPACITE = 20;
    
	protected Confiserie() {
		super(SUPERFICIE, CAPACITE, List.of(Activite.SE_RESTAURER), List.of(new RegleTous()));
	}

}
