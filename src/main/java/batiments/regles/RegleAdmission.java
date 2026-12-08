package batiments.regles;

import batiments.Batiment;
import personnages.Personnage;

public interface RegleAdmission {
    boolean autorise(Batiment b, Personnage p);
}