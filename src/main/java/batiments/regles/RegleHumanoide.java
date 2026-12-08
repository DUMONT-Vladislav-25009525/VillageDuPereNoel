package batiments.regles;
import batiments.Batiment;
import personnages.Personnage;
import personnages.Humanoide;

public class RegleHumanoide implements RegleAdmission {

    @Override
    public boolean autorise(Batiment b, Personnage p) {
        return p instanceof Humanoide;
    }
}
