package buildings.types;

import java.util.List;

import buildings.Activity;
import buildings.Building;
import buildings.rules.OrRule;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;

/** Represents Workshop in the Santa's Village simulation. */
public class Workshop extends Building {
	
	private static final double SUPERFICIE = 150.0;
	private static final int CAPACITE = 20;
	
	/** Creates a new Workshop instance. */
	public Workshop() {
		super(SUPERFICIE, CAPACITE, List.of(Activity.WORK), List.of(
				new OrRule(
						(batiment, personnage) -> personnage instanceof Elf,
						(batiment, personnage) -> personnage instanceof ChristmasFairy)));
    }
}
