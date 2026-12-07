package batiments;

import personnages.Personnage;

public interface RegleAdmission {
    boolean autorise(Batiment b, Personnage p);
}