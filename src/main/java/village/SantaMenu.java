package village;

import buildings.Building;
import characters.Npc;
import java.util.List;
import java.util.Scanner;

/** Represents SantaMenu in the Santa's Village simulation. */
public class SantaMenu {
    private final Scanner scanner;
    private final int maxActionsPerTurn;

    /** Creates a new SantaMenu instance. */
    public SantaMenu(Scanner scanner, int maxActionsPerTurn) {
        if (scanner == null || maxActionsPerTurn <= 0) {
            throw new IllegalArgumentException("Invalid menu configuration");
        }
        this.scanner = scanner;
        this.maxActionsPerTurn = maxActionsPerTurn;
    }

    /** Executes getMaxActionsPerTurn. */
    public int getMaxActionsPerTurn() {
        return maxActionsPerTurn;
    }

    /** Executes playTurn. */
    public void playTurn(Village village) {
        Santa santa = village.getSanta();
        int remainingActions = maxActionsPerTurn;

        while (remainingActions > 0) {
            System.out.println("\n--- Tour du Père Noël (actions : " + remainingActions + ") ---");
            System.out.println("Magie : " + village.formatMagicBar());
            System.out.println("1. Examiner un bâtiment");
            System.out.println("2. Demander l'entretien d'un bâtiment");
            System.out.println("3. Transférer un personnage");
            System.out.println("4. Afficher le village (gratuit)");
            System.out.println("0. Passer au tour suivant");
            System.out.print("Choix : ");

            int choice = readInt();
            switch (choice) {
                case 0:
                    System.out.println("Fin du tour.");
                    return;
                case 1:
                    Building examined = chooseBuilding(village, "Quel bâtiment examiner ?");
                    if (examined != null) {
                        santa.examineBuilding(examined);
                        remainingActions--;
                    }
                    break;
                case 2:
                    Building maintained = chooseBuilding(village, "Quel bâtiment entretenir ?");
                    if (maintained != null) {
                        String buildingName = village.getBuildingName(maintained);
                        if (santa.requestMaintenance(maintained)) {
                            System.out.println(buildingName + " a été nettoyé.");
                        } else {
                            System.out.println("Impossible d'entretenir " + buildingName + " (il doit être sale et vide).");
                        }
                        remainingActions--;
                    }
                    break;
                case 3:
                    Building origin = chooseBuilding(village, "Bâtiment de départ ?");
                    if (origin == null) break;

                    Npc character = chooseCharacter(village, origin);
                    if (character == null) break;

                    Building destination = chooseBuilding(village, "Bâtiment d'arrivée ?");
                    if (destination == null) break;

                    if (origin == destination) {
                        System.out.println("C'est déjà le même bâtiment.");
                        break;
                    }

                    String destinationName = village.getBuildingName(destination);
                    if (santa.transferCharacter(character, origin, destination)) {
                        System.out.println(character.getName() + " a été déplacé vers " + destinationName + ".");
                    } else {
                        System.out.println("Transfert refusé par " + destinationName + ".");
                    }
                    remainingActions--;
                    break;
                case 4:
                    village.displayCharacterCount();
                    village.displayAllBuildingCharacters();
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        }
    }

    private Building chooseBuilding(Village village, String message) {
        List<Building> buildings = village.getBuildings();
        if (buildings.isEmpty()) {
            System.out.println("Il n'y a aucun bâtiment dans le village.");
            return null;
        }
        System.out.println(message);
        for (int i = 0; i < buildings.size(); i++) {
            Building building = buildings.get(i);
            System.out.println((i + 1) + ". " + village.getBuildingName(building)
                    + " (" + building.getCharacters().size() + "/" + building.getCapacity()
                    + ", " + building.getCleanliness() + ")");
        }
        System.out.print("Numéro (0 pour annuler) : ");
        int index = readInt();
        if (index == 0) {
            return null;
        }
        if (index < 0 || index > buildings.size()) {
            System.out.println("Choix invalide.");
            return null;
        }
        return buildings.get(index - 1);
    }

    private Npc chooseCharacter(Village village, Building building) {
        List<Npc> characters = building.getCharacters();
        if (characters.isEmpty()) {
            System.out.println("Il n'y a personne dans " + village.getBuildingName(building) + ".");
            return null;
        }
        System.out.println("Quel personnage transférer ?");
        for (int i = 0; i < characters.size(); i++) {
            Npc character = characters.get(i);
            System.out.println((i + 1) + ". " + character.getName()
                    + " (" + character.getClass().getSimpleName()
                    + ", magie=" + character.getMagic()
                    + ", faim=" + character.getHunger()
                    + ", fatigue=" + character.getFatigue() + ")");
        }
        System.out.print("Numéro (0 pour annuler) : ");
        int index = readInt();
        if (index == 0) {
            return null;
        }
        if (index < 0 || index > characters.size()) {
            System.out.println("Choix invalide.");
            return null;
        }
        return characters.get(index - 1);
    }

    private int readInt() {
        if (!scanner.hasNextLine()) {
            return 0;
        }
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
