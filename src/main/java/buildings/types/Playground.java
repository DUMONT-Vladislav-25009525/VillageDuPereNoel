package buildings.types;

import buildings.Activity;
import buildings.Building;
import buildings.rules.EntertainingRule;
import buildings.rules.FantasticRule;
import buildings.rules.OrRule;

import java.util.List;

/** Represents Playground in the Santa's Village simulation. */
public class Playground extends Building {
	
	private static final double SUPERFICIE = 250.0;
	private static final int CAPACITE = 50;
	private static final boolean OUVERT = true;

	/** Creates a new Playground instance. */
	public Playground() {
		super(SUPERFICIE, CAPACITE,
				List.of(
					    Activity.ENTERTAIN,
					    Activity.FANTASTIC_BEHAVIOR),
				List.of(new OrRule(new EntertainingRule(), new FantasticRule())), OUVERT);
	}

	@Override
	/** Executes degrade. */
	protected void degrade() {
		dirty();
	}
}
