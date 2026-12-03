package village;

import personnages.Creature;
import personnages.EnfantVisiteur;
import personnages.Humanoide;
import personnages.Nourriture;
import personnages.Personnage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Représente le Village du Père Noël et gère la boucle temporelle de simulation.
 */
public class Village {
    private static final int PENALITE_RENCONTRE_FUNEBRE = 25;

    private final String nom;
    private final PereNoel pereNoel;
    private final double superficieMaximale;
    private final int capaciteAccueilMaximale;
    private final List<BatimentSimulable> batiments;
    private final int seuilVictoire;
    private final int seuilDefaite;
    private final Random random;

    public Village(
            String nom,
            double superficieMaximale,
            int capaciteAccueilMaximale,
            int seuilVictoire,
            int seuilDefaite
    ) {
        this(nom, superficieMaximale, capaciteAccueilMaximale, seuilVictoire, seuilDefaite, new Random());
    }

    public Village(
            String nom,
            double superficieMaximale,
            int capaciteAccueilMaximale,
            int seuilVictoire,
            int seuilDefaite,
            Random random
    ) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom du village ne peut pas être vide.");
        }
        if (superficieMaximale <= 0 || capaciteAccueilMaximale <= 0) {
            throw new IllegalArgumentException("La superficie et la capacité maximales doivent être positives.");
        }
        if (seuilDefaite >= seuilVictoire) {
            throw new IllegalArgumentException("Le seuil de défaite doit être strictement inférieur au seuil de victoire.");
        }
        this.nom = nom;
        this.pereNoel = PereNoel.getInstance();
        this.superficieMaximale = superficieMaximale;
        this.capaciteAccueilMaximale = capaciteAccueilMaximale;
        this.batiments = new ArrayList<>();
        this.seuilVictoire = seuilVictoire;
        this.seuilDefaite = seuilDefaite;
        this.random = (random != null) ? random : new Random();
    }

    public String getNom() {
        return nom;
    }

    public PereNoel getPereNoel() {
        return pereNoel;
    }

    public double getSuperficieMaximale() {
        return superficieMaximale;
    }

    public int getCapaciteAccueilMaximale() {
        return capaciteAccueilMaximale;
    }

    public int getSeuilVictoire() {
        return seuilVictoire;
    }

    public int getSeuilDefaite() {
        return seuilDefaite;
    }

    public List<BatimentSimulable> getBatiments() {
        return Collections.unmodifiableList(batiments);
    }

    /**
     * Ajoute un bâtiment si la superficie totale et la capacité totale du village le permettent.
     */
    public boolean ajouterBatiment(BatimentSimulable batiment) {
        if (batiment == null || batiments.contains(batiment)) {
            return false;
        }
        double superficieUtilisee = batiments.stream().mapToDouble(BatimentSimulable::getSuperficie).sum();
        int capaciteUtilisee = batiments.stream().mapToInt(BatimentSimulable::getCapaciteAccueil).sum();
        if (superficieUtilisee + batiment.getSuperficie() > superficieMaximale) {
            return false;
        }
        if (capaciteUtilisee + batiment.getCapaciteAccueil() > capaciteAccueilMaximale) {
            return false;
        }
        return batiments.add(batiment);
    }

    public int getNombrePersonnages() {
        int total = 0;
        for (BatimentSimulable batiment : batiments) {
            total += batiment.getPersonnages().size();
        }
        return total;
    }

    public void afficherNombrePersonnages() {
        System.out.println("Nombre de personnages présents dans " + nom + " : " + getNombrePersonnages());
    }

    public void afficherPersonnagesDeTousLesBatiments() {
        System.out.println("=== Personnages du village " + nom + " ===");
        if (batiments.isEmpty()) {
            System.out.println("(Aucun bâtiment dans le village)");
            return;
        }
        for (BatimentSimulable batiment : batiments) {
            System.out.println("- " + batiment.getNom() + " :");
            List<Personnage> occupants = batiment.getPersonnages();
            if (occupants.isEmpty()) {
                System.out.println("  (vide)");
            } else {
                for (Personnage p : occupants) {
                    System.out.println("  * " + p);
                }
            }
        }
    }

    /**
     * Calcule la magie totale du village (la magie des enfants visiteurs compte double).
     */
    public int calculerMagieTotale() {
        int total = 0;
        for (BatimentSimulable batiment : batiments) {
            for (Personnage p : batiment.getPersonnages()) {
                int magie = p.getIndicateurMagie();
                total += (p instanceof EnfantVisiteur) ? magie * 2 : magie;
            }
        }
        return total;
    }

    public boolean estVictoire() {
        return calculerMagieTotale() >= seuilVictoire;
    }

    public boolean estDefaite() {
        return calculerMagieTotale() <= seuilDefaite;
    }

    public boolean estPartieTerminee() {
        return estVictoire() || estDefaite();
    }

    /**
     * Exécute les événements aléatoires d'un intervalle de temps :
     * faim/fatigue des personnages, dégradation de propreté, réapprovisionnement des réserves,
     * émissions de sons et rencontres funèbres éventuelles.
     */
    public void executerEvenementsAleatoires() {
        Nourriture[] nourritures = Nourriture.values();

        for (BatimentSimulable batiment : batiments) {
            if (random.nextDouble() < 0.30) {
                batiment.degraderProprete();
            }

            if (batiment.estReserve() && nourritures.length > 0 && random.nextDouble() < 0.50) {
                Nourriture nourriture = nourritures[random.nextInt(nourritures.length)];
                int quantite = 1 + random.nextInt(5);
                batiment.reapprovisionner(nourriture, quantite);
                System.out.println("[Réserve] +" + quantite + " " + nourriture.getNom() + " dans " + batiment.getNom());
            }

            List<Personnage> occupants = new ArrayList<>(batiment.getPersonnages());
            for (Personnage p : occupants) {
                if (random.nextDouble() < 0.35) {
                    p.setIndicateurFaim(Math.max(0, p.getIndicateurFaim() - 5));
                    p.setIndicateurFatigue(Math.max(0, p.getIndicateurFatigue() - 5));
                }
                if (random.nextDouble() < 0.25) {
                    System.out.println("[Son] " + p.getNom() + " : " + p.emettreSon());
                }
            }

            declencherRencontreFunebreSiPossible(batiment);
        }
    }

    private void declencherRencontreFunebreSiPossible(BatimentSimulable batiment) {
        if (random.nextDouble() >= 0.15) {
            return;
        }
        List<Creature> creatures = new ArrayList<>();
        List<Humanoide> humanoides = new ArrayList<>();
        for (Personnage p : batiment.getPersonnages()) {
            if (p instanceof Creature c) {
                creatures.add(c);
            } else if (p instanceof Humanoide h) {
                humanoides.add(h);
            }
        }
        if (creatures.isEmpty() || humanoides.isEmpty()) {
            return;
        }

        Creature predateur = creatures.get(random.nextInt(creatures.size()));
        Humanoide victime = humanoides.get(random.nextInt(humanoides.size()));
        if (batiment.retirer(victime)) {
            System.out.println("[Rencontre funèbre] " + predateur.getNom()
                    + " a dévoré " + victime.getNom() + " dans " + batiment.getNom() + " !");
            for (Humanoide temoin : humanoides) {
                if (temoin != victime) {
                    temoin.baisserMagie(PENALITE_RENCONTRE_FUNEBRE);
                }
            }
        }
    }

    /**
     * Boucle principale de la simulation du village.
     */
    public void lancerSimulation(MenuPereNoel menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Le menu ne peut pas être null.");
        }
        System.out.println("=== Bienvenue dans le " + nom + " ===");
        int tour = 1;

        while (!estPartieTerminee()) {
            System.out.println("\n--- Tour " + tour + " ---");
            executerEvenementsAleatoires();

            if (estPartieTerminee()) {
                break;
            }

            menu.jouerTour(this);
            tour++;
        }

        if (estVictoire()) {
            System.out.println("\nVICTOIRE ! Magie totale = " + calculerMagieTotale()
                    + " (>= " + seuilVictoire + "). La tournée du Père Noël est lancée !");
        } else {
            System.out.println("\nDÉFAITE... Magie totale = " + calculerMagieTotale()
                    + " (<= " + seuilDefaite + "). La magie de Noël s'est éteinte.");
        }
    }
}
