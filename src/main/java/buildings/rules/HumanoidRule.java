package buildings.rules;
import buildings.Building;
import characters.Npc;
import characters.Humanoid;

public class HumanoidRule implements AdmissionRule {

    @Override
    public boolean allows(Building b, Npc p) {
        return p instanceof Humanoid;
    }
}
