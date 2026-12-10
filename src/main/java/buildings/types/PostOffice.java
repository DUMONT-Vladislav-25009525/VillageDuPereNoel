package buildings.types;

import buildings.Activity;
import buildings.Building;
import buildings.rules.PostmanElfRule;

import java.util.List;

/** Represents PostOffice in the Santa's Village simulation. */
public class PostOffice extends Building {
	
	private static final double SUPERFICIE = 50.0;
	private static final int CAPACITE = 5;

	/** Creates a new PostOffice instance. */
	public PostOffice() {
		super(SUPERFICIE, CAPACITE,List.of(Activity.WORK), List.of(new PostmanElfRule()));
	}

}
