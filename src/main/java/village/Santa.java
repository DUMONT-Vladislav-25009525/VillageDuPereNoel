package village;

import buildings.Building;
import characters.Npc;

// Singleton : un seul PereNoel sans caractéristiques métier
public class Santa {
    private static final Santa INSTANCE = new Santa();

    private Santa() {
    }

    public static Santa getInstance() {
        return INSTANCE;
    }

    public void examineBuilding(Building building) {
        if (building == null) {
            throw new IllegalArgumentException("Building cannot be null");
        }
        building.display();
    }

    public boolean requestMaintenance(Building building) {
        if (building == null) {
            throw new IllegalArgumentException("Building cannot be null");
        }
        return building.maintain();
    }

    public boolean transferCharacter(Npc character, Building origin, Building destination) {
        if (character == null || origin == null || destination == null) {
            throw new IllegalArgumentException("Invalid transfer parameters");
        }
        if (origin == destination) {
            return false;
        }
        return origin.transfer(character, destination);
    }
}
