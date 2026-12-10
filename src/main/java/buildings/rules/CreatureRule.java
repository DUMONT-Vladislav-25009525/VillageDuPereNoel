package buildings.rules;

import buildings.Building;
import characters.Npc;
import characters.Creature;

/** Represents CreatureRule in the Santa's Village simulation. */
public class CreatureRule implements AdmissionRule {

    @Override
    /** Executes allows. */
    public boolean allows(Building b, Npc p) {
        return p instanceof Creature;
    }
}

