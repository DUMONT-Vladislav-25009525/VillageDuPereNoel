package buildings.rules;

import java.util.List;

import buildings.Building;
import characters.Npc;

/** Represents OrRule in the Santa's Village simulation. */
public class OrRule implements AdmissionRule {

	private final List<AdmissionRule> rules;

	/** Creates a new OrRule instance. */
	public OrRule(AdmissionRule... rules) {
		this.rules = List.of(rules);
	}

	@Override
	/** Executes allows. */
	public boolean allows(Building batiment, Npc personnage) {
		for (AdmissionRule regle : rules) {
			if (regle.allows(batiment, personnage)) {
				return true;
			}
		}
		return false;
	}
}
