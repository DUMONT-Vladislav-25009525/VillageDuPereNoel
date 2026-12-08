package batiments.regles;

import java.util.List;

import batiments.Batiment;
import personnages.Personnage;

public class RegleEt implements RegleAdmission {

	private final List<RegleAdmission> regles;

	public RegleEt(RegleAdmission... regles) {
		this.regles = List.of(regles);
	}

	@Override
	public boolean autorise(Batiment batiment, Personnage personnage) {
		for (RegleAdmission regle : regles) {
			if (!regle.autorise(batiment, personnage)) {
				return false;
			}
		}
		return true;
	}
}
