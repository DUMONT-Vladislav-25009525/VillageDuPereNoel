package buildings.types;

import buildings.Activity;
import buildings.Building;
import buildings.rules.AllRule;

import java.util.List;

/** Represents CandyShop in the Santa's Village simulation. */
public class CandyShop extends Building {
	
	private static final double SUPERFICIE = 150.0;
	private static final int CAPACITE = 20;
    
	/** Creates a new CandyShop instance. */
	public CandyShop() {
		super(SUPERFICIE, CAPACITE, List.of(Activity.EAT), List.of(new AllRule()));
	}

}
