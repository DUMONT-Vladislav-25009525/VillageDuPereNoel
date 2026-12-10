package village;

import buildings.Building;
import characters.Npc;

// Singleton : un seul PereNoel sans caractéristiques métier
/** Represents Santa in the Santa's Village simulation. */
public class Santa {
    private static final Santa INSTANCE = new Santa();

    private Santa() {
    }

    /** Executes getInstance. */
    public static Santa getInstance() {
        return INSTANCE;
    }

    /** Executes examineBuilding. */
    public void examineBuilding(Building building) {
        if (building == null) {
            throw new IllegalArgumentException("Building cannot be null");
        }
        building.display();
    }

    /** Executes requestMaintenance. */
    public boolean requestMaintenance(Building building) {
        if (building == null) {
            throw new IllegalArgumentException("Building cannot be null");
        }
        return building.maintain();
    }

    /** Executes transferCharacter. */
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
