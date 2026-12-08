package batiments.regles;

import batiments.Batiment;
import personnages.interfaces.Divertissable;
import personnages.Personnage;


public class RegleDivertissant implements RegleAdmission {

    @Override
    public boolean autorise(Batiment b, Personnage p) {
        return p instanceof Divertissable;
    }
}
