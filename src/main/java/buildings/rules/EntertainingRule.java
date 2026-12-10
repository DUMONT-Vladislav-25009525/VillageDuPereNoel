package buildings.rules;

import buildings.Building;
import characters.interfaces.Entertainable;
import characters.Npc;


/** Represents EntertainingRule in the Santa's Village simulation. */
public class EntertainingRule implements AdmissionRule {

    @Override
    /** Executes allows. */
    public boolean allows(Building b, Npc p) {
        return p instanceof Entertainable;
    }
}
