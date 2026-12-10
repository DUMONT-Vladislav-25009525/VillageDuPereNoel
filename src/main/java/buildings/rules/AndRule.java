package buildings.rules;

import java.util.List;

import buildings.Building;
import characters.Npc;

/** Represents AndRule in the Santa's Village simulation. */
public class AndRule implements AdmissionRule {

	private final List<AdmissionRule> rules;

	/** Creates a new AndRule instance. */
	public AndRule(AdmissionRule... rules) {
		this.rules = List.of(rules);
	}

	@Override
	/** Executes allows. */
	public boolean allows(Building batiment, Npc personnage) {
		for (AdmissionRule regle : rules) {
			if (!regle.allows(batiment, personnage)) {
				return false;
			}
		}
		return true;
	}
}
