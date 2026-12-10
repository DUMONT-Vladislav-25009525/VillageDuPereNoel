package buildings.types;

import buildings.Activity;
import buildings.Building;
import buildings.rules.HumanoidRule;

import java.util.List;

public class Shop extends Building {
	
	private static final double SUPERFICIE = 50.0;
	private static final int CAPACITE = 5;

	public Shop() {
		super(SUPERFICIE, CAPACITE, List.of(Activity.ENTERTAIN),
				List.of(new HumanoidRule()));
	}

}
