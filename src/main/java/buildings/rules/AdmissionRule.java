package buildings.rules;

import buildings.Building;
import characters.Npc;

/** Represents AdmissionRule in the Santa's Village simulation. */
public interface AdmissionRule {
    boolean allows(Building b, Npc p);
}
