package buildings.types;

import buildings.Activity;
import buildings.Building;
import buildings.rules.FantasticRule;

import java.util.List;

public class MagicSchool extends Building {
	
	private static final double SUPERFICIE = 350.0;
	private static final int CAPACITE = 50;

	public MagicSchool() {
		super(SUPERFICIE, CAPACITE, List.of(Activity.FANTASTIC_BEHAVIOR), List.of(new FantasticRule()));
	}

}
