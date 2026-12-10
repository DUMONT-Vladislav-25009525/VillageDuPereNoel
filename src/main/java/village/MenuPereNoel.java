package village;

import batiments.Batiment;
import personnages.Personnage;
import java.util.List;
import java.util.Scanner;

public class MenuPereNoel {
    private final Scanner scanner;
    private final int maxActionsPerTurn;

    public MenuPereNoel(Scanner scanner, int maxActionsPerTurn) {
        if (scanner == null || maxActionsPerTurn <= 0) {
            throw new IllegalArgumentException("Invalid menu configuration");
        }
        this.scanner = scanner;
        this.maxActionsPerTurn = maxActionsPerTurn;
    }

    public int getMaxActionsPerTurn() {
        return maxActionsPerTurn;
    }

    public void playTurn(Village village) {
        PereNoel pereNoel = village.getPereNoel();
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
                    Batiment examined = chooseBuilding(village, "Quel bâtiment examiner ?");
                    if (examined != null) {
                        pereNoel.examineBuilding(examined);
                        remainingActions--;
                    }
                    break;
                case 2:
                    Batiment maintained = chooseBuilding(village, "Quel bâtiment entretenir ?");
                    if (maintained != null) {
                        String buildingName = village.getBuildingName(maintained);
                        if (pereNoel.requestMaintenance(maintained)) {
                            System.out.println(buildingName + " a été nettoyé.");
                        } else {
                            System.out.println("Impossible d'entretenir " + buildingName + " (il doit être sale et vide).");
                        }
                        remainingActions--;
                    }
                    break;
                case 3:
                    Batiment origin = chooseBuilding(village, "Bâtiment de départ ?");
                    if (origin == null) break;

                    Personnage character = chooseCharacter(village, origin);
                    if (character == null) break;

                    Batiment destination = chooseBuilding(village, "Bâtiment d'arrivée ?");
                    if (destination == null) break;

                    if (origin == destination) {
                        System.out.println("C'est déjà le même bâtiment.");
                        break;
                    }

                    String destinationName = village.getBuildingName(destination);
                    if (pereNoel.transferCharacter(character, origin, destination)) {
                        System.out.println(character.getNom() + " a été déplacé vers " + destinationName + ".");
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

    private Batiment chooseBuilding(Village village, String message) {
        List<Batiment> buildings = village.getBuildings();
        if (buildings.isEmpty()) {
            System.out.println("Il n'y a aucun bâtiment dans le village.");
            return null;
        }
        System.out.println(message);
        for (int i = 0; i < buildings.size(); i++) {
            Batiment building = buildings.get(i);
            System.out.println((i + 1) + ". " + village.getBuildingName(building)
                    + " (" + building.getPersonnages().size() + "/" + building.getCapaciteAccueil()
                    + ", " + building.getProprete() + ")");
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

    private Personnage chooseCharacter(Village village, Batiment building) {
        List<Personnage> characters = building.getPersonnages();
        if (characters.isEmpty()) {
            System.out.println("Il n'y a personne dans " + village.getBuildingName(building) + ".");
            return null;
        }
        System.out.println("Quel personnage transférer ?");
        for (int i = 0; i < characters.size(); i++) {
            Personnage character = characters.get(i);
            System.out.println((i + 1) + ". " + character.getNom()
                    + " (" + character.getClass().getSimpleName()
                    + ", magie=" + character.getIndicateurMagie()
                    + ", faim=" + character.getIndicateurFaim()
                    + ", fatigue=" + character.getIndicateurFatigue() + ")");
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
