package buildings.rules;

import buildings.Building;
import characters.interfaces.Entertainable;
import characters.Npc;


public class EntertainingRule implements AdmissionRule {

    @Override
    public boolean allows(Building b, Npc p) {
        return p instanceof Entertainable;
    }
}
