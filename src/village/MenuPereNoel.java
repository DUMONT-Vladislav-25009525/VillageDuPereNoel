package village;

import personnages.Personnage;

import java.util.List;
import java.util.Scanner;

/**
 * Interface console permettant à l'utilisateur de diriger le {@link PereNoel}
 * avec un nombre limité d'actions par tour.
 */
public class MenuPereNoel {
    private final Scanner scanner;
    private final int actionsMaxParTour;

    public MenuPereNoel(Scanner scanner, int actionsMaxParTour) {
        if (scanner == null) {
            throw new IllegalArgumentException("Le Scanner ne peut pas être null.");
        }
        if (actionsMaxParTour <= 0) {
            throw new IllegalArgumentException("Le nombre d'actions par tour doit être strictement positif.");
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
            System.out.println("\n=== Tour du Père Noël (actions restantes : " + actionsRestantes + ") ===");
            System.out.println("Magie totale du village : " + village.calculerMagieTotale());
            System.out.println("1. Examiner un bâtiment");
            System.out.println("2. Demander l'entretien d'un bâtiment");
            System.out.println("3. Transférer un personnage d'un bâtiment à un autre");
            System.out.println("4. Afficher l'état global du village (gratuit)");
            System.out.println("0. Terminer le tour");
            System.out.print("Votre choix : ");

            int choix = lireEntier();
            switch (choix) {
                case 0:
                    System.out.println("Fin du tour du Père Noël.");
                    return;
                case 1: {
                    BatimentSimulable batiment = choisirBatiment(village, "Quel bâtiment examiner ?");
                    if (batiment != null) {
                        System.out.println(pereNoel.examinerBatiment(batiment));
                        actionsRestantes--;
                    }
                    break;
                }
                case 2: {
                    BatimentSimulable batiment = choisirBatiment(village, "Quel bâtiment entretenir ?");
                    if (batiment != null) {
                        boolean ok = pereNoel.demanderEntretien(batiment);
                        System.out.println(ok
                                ? "Entretien effectué pour " + batiment.getNom() + "."
                                : "Impossible d'entretenir " + batiment.getNom() + " (doit être sale et vide).");
                        actionsRestantes--;
                    }
                    break;
                }
                case 3: {
                    BatimentSimulable origine = choisirBatiment(village, "Bâtiment d'origine ?");
                    if (origine == null) {
                        break;
                    }
                    Personnage personnage = choisirPersonnage(origine);
                    if (personnage == null) {
                        break;
                    }
                    BatimentSimulable destination = choisirBatiment(village, "Bâtiment de destination ?");
                    if (destination == null) {
                        break;
                    }
                    boolean ok = pereNoel.transfererPersonnage(personnage, origine, destination);
                    System.out.println(ok
                            ? personnage.getNom() + " a été transféré vers " + destination.getNom() + "."
                            : "Transfert impossible vers " + destination.getNom() + ".");
                    actionsRestantes--;

                    if (origine == destination) {
                        actionsRestantes++;
                    }
                    break;
                }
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
            System.out.println("Aucun bâtiment disponible dans le village.");
            return null;
        }
        System.out.println(message);
        for (int i = 0; i < batiments.size(); i++) {
            BatimentSimulable b = batiments.get(i);
            System.out.println((i + 1) + ". " + b.getNom() + " (" + b.getPersonnages().size() + "/" + b.getCapaciteAccueil() + ")");
        }
        System.out.print("Numéro du bâtiment (0 pour annuler) : ");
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
            System.out.println("Aucun personnage dans " + batiment.getNom() + ".");
            return null;
        }
        System.out.println("Quel personnage transférer ?");
        for (int i = 0; i < personnages.size(); i++) {
            Personnage p = personnages.get(i);
            System.out.println((i + 1) + ". " + p.getNom() + " (" + p.getClass().getSimpleName() + ")");
        }
        System.out.print("Numéro du personnage (0 pour annuler) : ");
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
        String ligne = scanner.nextLine().trim();
        try {
            return Integer.parseInt(ligne);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
