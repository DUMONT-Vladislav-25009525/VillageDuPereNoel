package buildings.types;

import buildings.Activity;
import buildings.Building;
import buildings.rules.PostmanElfRule;

import java.util.List;

public class PostOffice extends Building {
	
	private static final double SUPERFICIE = 50.0;
	private static final int CAPACITE = 5;

	public PostOffice() {
		super(SUPERFICIE, CAPACITE,List.of(Activity.WORK), List.of(new PostmanElfRule()));
	}

}
