package buildings.rules;

import buildings.Building;
import characters.Npc;
import characters.Creature;

public class CreatureRule implements AdmissionRule {

    @Override
    public boolean allows(Building b, Npc p) {
        return p instanceof Creature;
    }
}

