package village;

import batiments.Batiment;
import personnages.Personnage;

// Singleton : un seul PereNoel sans caractéristiques métier
public class PereNoel {
    private static final PereNoel INSTANCE = new PereNoel();

    private PereNoel() {
    }

    public static PereNoel getInstance() {
        return INSTANCE;
    }

    public void examineBuilding(Batiment building) {
        if (building == null) {
            throw new IllegalArgumentException("Building cannot be null");
        }
        building.afficher();
    }

    public boolean requestMaintenance(Batiment building) {
        if (building == null) {
            throw new IllegalArgumentException("Building cannot be null");
        }
        return building.entretenir();
    }

    public boolean transferCharacter(Personnage character, Batiment origin, Batiment destination) {
        if (character == null || origin == null || destination == null) {
            throw new IllegalArgumentException("Invalid transfer parameters");
        }
        if (origin == destination) {
            return false;
        }
        return origin.transferer(character, destination);
    }
}
