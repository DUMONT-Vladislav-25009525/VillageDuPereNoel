package village;

import personnages.Personnage;
import java.util.List;
import java.util.Scanner;

public class MenuPereNoel {
    private final Scanner scanner;
    private final int actionsMaxParTour;

    public MenuPereNoel(Scanner scanner, int actionsMaxParTour) {
        if (scanner == null || actionsMaxParTour <= 0) {
            throw new IllegalArgumentException("Menu invalide");
        }
        this.scanner = scanner;
        this.actionsMaxParTour = actionsMaxParTour;
    }

    public int getActionsMaxParTour() {
        return actionsMaxParTour;
    }

    public void jouerTour(Village village) {
        PereNoel pereNoel = village.getPereNoel();
        int actionsRestantes = actionsMaxParTour;

        while (actionsRestantes > 0) {
            System.out.println("\n--- Tour du Père Noël (actions restantes : " + actionsRestantes + ") ---");
            System.out.println("Magie totale du village : " + village.calculerMagieTotale());
            System.out.println("1. Examiner un bâtiment");
            System.out.println("2. Demander l'entretien d'un bâtiment");
            System.out.println("3. Transférer un personnage");
            System.out.println("4. Afficher le village (ne coûte pas d'action)");
            System.out.println("0. Passer son tour");
            System.out.print("Choix : ");

            int choix = lireEntier();
            switch (choix) {
                case 0:
                    System.out.println("Fin du tour.");
                    return;
                case 1:
                    BatimentSimulable bat = choisirBatiment(village, "Quel bâtiment examiner ?");
                    if (bat != null) {
                        System.out.println(pereNoel.examinerBatiment(bat));
                        actionsRestantes--;
                    }
                    break;
                case 2:
                    BatimentSimulable batEntretien = choisirBatiment(village, "Quel bâtiment entretenir ?");
                    if (batEntretien != null) {
                        if (pereNoel.demanderEntretien(batEntretien)) {
                            System.out.println(batEntretien.getNom() + " a été nettoyé.");
                        } else {
                            System.out.println("Impossible d'entretenir " + batEntretien.getNom() + " (il doit être sale et vide).");
                        }
                        actionsRestantes--;
                    }
                    break;
                case 3:
                    BatimentSimulable origine = choisirBatiment(village, "Bâtiment de départ ?");
                    if (origine == null) break;

                    Personnage perso = choisirPersonnage(origine);
                    if (perso == null) break;

                    BatimentSimulable destination = choisirBatiment(village, "Bâtiment d'arrivée ?");
                    if (destination == null) break;

                    if (origine == destination) {
                        System.out.println("C'est déjà le même bâtiment.");
                        break;
                    }

                    if (pereNoel.transfererPersonnage(perso, origine, destination)) {
                        System.out.println(perso.getNom() + " a été déplacé vers " + destination.getNom() + ".");
                    } else {
                        System.out.println("Transfert refusé par " + destination.getNom() + ".");
                    }
                    actionsRestantes--;
                    break;
                case 4:
                    village.afficherNombrePersonnages();
                    village.afficherPersonnagesDeTousLesBatiments();
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        }
    }

    private BatimentSimulable choisirBatiment(Village village, String message) {
        List<BatimentSimulable> batiments = village.getBatiments();
        if (batiments.isEmpty()) {
            System.out.println("Il n'y a aucun bâtiment dans le village.");
            return null;
        }
        System.out.println(message);
        for (int i = 0; i < batiments.size(); i++) {
            BatimentSimulable b = batiments.get(i);
            System.out.println((i + 1) + ". " + b.getNom() + " (" + b.getPersonnages().size() + "/" + b.getCapaciteAccueil() + ")");
        }
        System.out.print("Numéro (0 pour annuler) : ");
        int index = lireEntier();
        if (index == 0) {
            return null;
        }
        if (index < 0 || index > batiments.size()) {
            System.out.println("Choix invalide.");
            return null;
        }
        return batiments.get(index - 1);
    }

    private Personnage choisirPersonnage(BatimentSimulable batiment) {
        List<Personnage> personnages = batiment.getPersonnages();
        if (personnages.isEmpty()) {
            System.out.println("Il n'y a personne dans " + batiment.getNom() + ".");
            return null;
        }
        System.out.println("Quel personnage transférer ?");
        for (int i = 0; i < personnages.size(); i++) {
            Personnage p = personnages.get(i);
            System.out.println((i + 1) + ". " + p.getNom() + " (" + p.getClass().getSimpleName() + ")");
        }
        System.out.print("Numéro (0 pour annuler) : ");
        int index = lireEntier();
        if (index == 0) {
            return null;
        }
        if (index < 0 || index > personnages.size()) {
            System.out.println("Choix invalide.");
            return null;
        }
        return personnages.get(index - 1);
    }

    private int lireEntier() {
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
