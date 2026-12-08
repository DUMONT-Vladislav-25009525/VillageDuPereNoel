package batiments;
import personnages.Personnage;

public class RegleTous implements RegleAdmission {
	
	@Override
	public boolean autorise(Batiment b, Personnage p) {
		return true;
	}
	
}