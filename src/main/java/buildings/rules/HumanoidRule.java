package buildings.rules;
import buildings.Building;
import characters.Npc;
import characters.Humanoid;

/** Represents HumanoidRule in the Santa's Village simulation. */
public class HumanoidRule implements AdmissionRule {

    @Override
    /** Executes allows. */
    public boolean allows(Building b, Npc p) {
        return p instanceof Humanoid;
    }
}
