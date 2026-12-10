package buildings.rules;

import buildings.Building;
import characters.Npc;

public interface AdmissionRule {
    boolean allows(Building b, Npc p);
}