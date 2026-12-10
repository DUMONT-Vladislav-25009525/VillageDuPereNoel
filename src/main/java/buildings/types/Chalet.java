package buildings.types;

import buildings.Activity;
import buildings.Building;
import buildings.rules.AndRule;
import buildings.rules.HumanoidRule;
import buildings.rules.SameGenderRule;

import java.util.List;

/** Represents Chalet in the Santa's Village simulation. */
public class Chalet extends Building {
	
	private static final double SUPERFICIE = 200.0;
	private static final int CAPACITE = 10;
	
	/** Creates a new Chalet instance. */
	public Chalet() {
		super(SUPERFICIE, CAPACITE, List.of(Activity.REST), List.of(
				new AndRule(new HumanoidRule(), new SameGenderRule())));
		
	}
}
