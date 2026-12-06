package Batiments;

import personnages.Personnage;
import personnages.Creature;

public class RegleCreature implements RegleAdmission {

    @Override
    public boolean autorise(Batiment b, Personnage p) {
        return p instanceof Creature;
    }
}

