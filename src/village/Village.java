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

public class Village {
    private static final int TOURS_MAX_PAR_DEFAUT = 30;

    private final String nom;
    private final PereNoel pereNoel;
    private final double superficieMaximale;
    private final int capaciteAccueilMaximale;
    private final List<BatimentSimulable> batiments;
    private final int seuilVictoire;
    private final int seuilDefaite;
    private final int toursMax;
    private final Random random;

    public Village(String nom, double superficieMaximale, int capaciteAccueilMaximale, int seuilVictoire, int seuilDefaite) {
        this(nom, superficieMaximale, capaciteAccueilMaximale, seuilVictoire, seuilDefaite, TOURS_MAX_PAR_DEFAUT);
    }

    public Village(String nom, double superficieMaximale, int capaciteAccueilMaximale, int seuilVictoire, int seuilDefaite, int toursMax) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Nom du village vide");
        }
        if (superficieMaximale <= 0 || capaciteAccueilMaximale <= 0 || toursMax <= 0) {
            throw new IllegalArgumentException("Valeurs maximales invalides");
        }
        if (seuilDefaite >= seuilVictoire) {
            throw new IllegalArgumentException("Le seuil de défaite doit être inférieur au seuil de victoire");
        }
        this.nom = nom;
        this.pereNoel = PereNoel.getInstance();
        this.superficieMaximale = superficieMaximale;
        this.capaciteAccueilMaximale = capaciteAccueilMaximale;
        this.batiments = new ArrayList<>();
        this.seuilVictoire = seuilVictoire;
        this.seuilDefaite = seuilDefaite;
        this.toursMax = toursMax;
        this.random = new Random();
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

    public int getToursMax() {
        return toursMax;
    }

    public List<BatimentSimulable> getBatiments() {
        return Collections.unmodifiableList(batiments);
    }

    public boolean ajouterBatiment(BatimentSimulable batiment) {
        if (batiment == null || batiments.contains(batiment)) {
            return false;
        }
        double superficieActuelle = 0;
        int capaciteActuelle = 0;
        for (BatimentSimulable b : batiments) {
            superficieActuelle += b.getSuperficie();
            capaciteActuelle += b.getCapaciteAccueil();
        }
        if (superficieActuelle + batiment.getSuperficie() > superficieMaximale) {
            return false;
        }
        if (capaciteActuelle + batiment.getCapaciteAccueil() > capaciteAccueilMaximale) {
            return false;
        }
        return batiments.add(batiment);
    }

    public int getNombrePersonnages() {
        int total = 0;
        for (BatimentSimulable b : batiments) {
            total += b.getPersonnages().size();
        }
        return total;
    }

    public void afficherNombrePersonnages() {
        System.out.println("Personnages dans " + nom + " : " + getNombrePersonnages());
    }

    public void afficherPersonnagesDeTousLesBatiments() {
        System.out.println("=== Bâtiments de " + nom + " ===");
        if (batiments.isEmpty()) {
            System.out.println("(aucun bâtiment)");
            return;
        }
        for (BatimentSimulable b : batiments) {
            System.out.println("- " + b.getNom() + " :");
            if (b.getPersonnages().isEmpty()) {
                System.out.println("  (vide)");
            } else {
                for (Personnage p : b.getPersonnages()) {
                    System.out.println("  * " + p);
                }
            }
        }
    }

    public int calculerMagieTotale() {
        int total = 0;
        for (BatimentSimulable b : batiments) {
            for (Personnage p : b.getPersonnages()) {
                int magie = p.getIndicateurMagie();
                // La magie des enfants visiteurs compte double
                if (p instanceof EnfantVisiteur) {
                    total += magie * 2;
                } else {
                    total += magie;
                }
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

    public void executerEvenementsAleatoires() {
        Nourriture[] nourritures = Nourriture.values();

        for (BatimentSimulable b : batiments) {
            b.tourDeSimulation();

            if (random.nextDouble() < 0.30) {
                b.degraderProprete();
            }

            if (b.estReserve() && random.nextDouble() < 0.50) {
                Nourriture n = nourritures[random.nextInt(nourritures.length)];
                int qte = 1 + random.nextInt(5);
                b.reapprovisionner(n, qte);
                System.out.println("[Réserve] +" + qte + " " + n.getNom() + " dans " + b.getNom());
            }

            for (Personnage p : new ArrayList<>(b.getPersonnages())) {
                if (random.nextDouble() < 0.35) {
                    p.setIndicateurFaim(p.getIndicateurFaim() + 5);
                    p.setIndicateurFatigue(p.getIndicateurFatigue() + 5);
                }
                // Si le personnage a trop faim ou est épuisé, sa magie baisse un peu
                if (p.getIndicateurFaim() >= 80 || p.getIndicateurFatigue() >= 80) {
                    p.baisserMagie(2);
                }
                if (random.nextDouble() < 0.25) {
                    System.out.println("[Son] " + p.getNom() + " : " + p.emettreSon());
                }
            }

            rencontreFunebre(b);
        }
    }

    private void rencontreFunebre(BatimentSimulable b) {
        if (random.nextDouble() >= 0.15) {
            return;
        }
        List<Creature> creatures = new ArrayList<>();
        List<Humanoide> humanoides = new ArrayList<>();
        for (Personnage p : b.getPersonnages()) {
            if (p instanceof Creature) {
                creatures.add((Creature) p);
            } else if (p instanceof Humanoide) {
                humanoides.add((Humanoide) p);
            }
        }
        if (creatures.isEmpty() || humanoides.isEmpty()) {
            return;
        }

        Creature predateur = creatures.get(random.nextInt(creatures.size()));
        Humanoide victime = humanoides.get(random.nextInt(humanoides.size()));
        if (b.retirer(victime)) {
            System.out.println("[Rencontre funèbre] " + predateur.getNom() + " a dévoré " + victime.getNom() + " dans " + b.getNom() + " !");
            for (Humanoide temoin : humanoides) {
                if (temoin != victime) {
                    temoin.baisserMagie(25);
                }
            }
        }
    }

    public void lancerSimulation(MenuPereNoel menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Menu null");
        }
        System.out.println("=== Bienvenue dans le " + nom + " ===");
        int tour = 1;

        // Condition d'arrêt de sécurité (toursMax) pour éviter une boucle infinie si la magie stagne
        while (!estPartieTerminee() && tour <= toursMax) {
            System.out.println("\n=== Tour " + tour + "/" + toursMax + " ===");
            executerEvenementsAleatoires();

            if (estPartieTerminee()) {
                break;
            }

            menu.jouerTour(this);
            tour++;
        }

        if (estVictoire()) {
            System.out.println("\nVICTOIRE ! Magie totale : " + calculerMagieTotale() + " -> La tournée du Père Noël est lancée !");
        } else if (estDefaite()) {
            System.out.println("\nDÉFAITE... Magie totale : " + calculerMagieTotale() + " -> La magie de Noël s'est éteinte.");
        } else {
            System.out.println("\nTEMPS ÉCOULÉ... La nuit de Noël est arrivée avec " + calculerMagieTotale() + " de magie (objectif : " + seuilVictoire + ").");
        }
    }
}
