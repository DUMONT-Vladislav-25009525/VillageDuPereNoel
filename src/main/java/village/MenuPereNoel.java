package village;

import batiments.Batiment;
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
                    Batiment bat = choisirBatiment(village, "Quel bâtiment examiner ?");
                    if (bat != null) {
                        pereNoel.examinerBatiment(bat);
                        actionsRestantes--;
                    }
                    break;
                case 2:
                    Batiment batEntretien = choisirBatiment(village, "Quel bâtiment entretenir ?");
                    if (batEntretien != null) {
                        String nomBat = batEntretien.getClass().getSimpleName();
                        if (pereNoel.demanderEntretien(batEntretien)) {
                            System.out.println(nomBat + " a été nettoyé.");
                        } else {
                            System.out.println("Impossible d'entretenir " + nomBat + " (il doit être sale et vide).");
                        }
                        actionsRestantes--;
                    }
                    break;
                case 3:
                    Batiment origine = choisirBatiment(village, "Bâtiment de départ ?");
                    if (origine == null) break;

                    Personnage perso = choisirPersonnage(origine);
                    if (perso == null) break;

                    Batiment destination = choisirBatiment(village, "Bâtiment d'arrivée ?");
                    if (destination == null) break;

                    if (origine == destination) {
                        System.out.println("C'est déjà le même bâtiment.");
                        break;
                    }

                    String nomDest = destination.getClass().getSimpleName();
                    if (pereNoel.transfererPersonnage(perso, origine, destination)) {
                        System.out.println(perso.getNom() + " a été déplacé vers " + nomDest + ".");
                    } else {
                        System.out.println("Transfert refusé par " + nomDest + ".");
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

    private Batiment choisirBatiment(Village village, String message) {
        List<Batiment> batiments = village.getBatiments();
        if (batiments.isEmpty()) {
            System.out.println("Il n'y a aucun bâtiment dans le village.");
            return null;
        }
        System.out.println(message);
        for (int i = 0; i < batiments.size(); i++) {
            Batiment b = batiments.get(i);
            System.out.println((i + 1) + ". " + b.getClass().getSimpleName() + " (" + b.getPersonnages().size() + "/" + b.getCapaciteAccueil() + ")");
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

    private Personnage choisirPersonnage(Batiment batiment) {
        List<Personnage> personnages = batiment.getPersonnages();
        if (personnages.isEmpty()) {
            System.out.println("Il n'y a personne dans " + batiment.getClass().getSimpleName() + ".");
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
