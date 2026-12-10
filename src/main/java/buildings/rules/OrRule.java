package buildings.rules;

import java.util.List;

import buildings.Building;
import characters.Npc;

public class OrRule implements AdmissionRule {

	private final List<AdmissionRule> rules;

	public OrRule(AdmissionRule... rules) {
		this.rules = List.of(rules);
	}

	@Override
	public boolean allows(Building batiment, Npc personnage) {
		for (AdmissionRule regle : rules) {
			if (regle.allows(batiment, personnage)) {
				return true;
			}
		}
		return false;
	}
}
