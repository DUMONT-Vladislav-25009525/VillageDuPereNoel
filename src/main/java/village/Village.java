package village;

import batiments.Batiment;
import batiments.Proprete;
import batiments.types.Reserve;
import batiments.types.TourHorloge;
import personnages.Creature;
import personnages.Humanoide;
import personnages.Nourriture;
import personnages.Personnage;
import personnages.RencontreFunebre;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.Farce;
import personnages.humanoides.Lutin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Village {
    private static final int DEFAULT_MAX_TURNS = 25;

    private final String name;
    private final PereNoel pereNoel;
    private final double maxArea;
    private final int maxCapacity;
    private final List<Batiment> buildings;
    private final Map<Batiment, String> buildingNames;
    private final int victoryThreshold;
    private final int defeatThreshold;
    private final int maxTurns;
    private final Random random;

    public Village(String name, double maxArea, int maxCapacity, int victoryThreshold, int defeatThreshold) {
        this(name, maxArea, maxCapacity, victoryThreshold, defeatThreshold, DEFAULT_MAX_TURNS);
    }

    public Village(String name, double maxArea, int maxCapacity, int victoryThreshold, int defeatThreshold, int maxTurns) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Village name cannot be blank");
        }
        if (maxArea <= 0 || maxCapacity <= 0 || maxTurns <= 0) {
            throw new IllegalArgumentException("Maximum limits must be positive");
        }
        if (defeatThreshold >= victoryThreshold) {
            throw new IllegalArgumentException("Defeat threshold must be lower than victory threshold");
        }
        this.name = name;
        this.pereNoel = PereNoel.getInstance();
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.buildings = new ArrayList<>();
        this.buildingNames = new HashMap<>();
        this.victoryThreshold = victoryThreshold;
        this.defeatThreshold = defeatThreshold;
        this.maxTurns = maxTurns;
        this.random = new Random();
    }

    public String getName() {
        return name;
    }

    public PereNoel getPereNoel() {
        return pereNoel;
    }

    public double getMaxArea() {
        return maxArea;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getVictoryThreshold() {
        return victoryThreshold;
    }

    public int getDefeatThreshold() {
        return defeatThreshold;
    }

    public int getMaxTurns() {
        return maxTurns;
    }

    public List<Batiment> getBuildings() {
        return Collections.unmodifiableList(buildings);
    }

    public boolean addBuilding(Batiment building) {
        return addBuilding(building, null);
    }

    public boolean addBuilding(Batiment building, String displayName) {
        if (building == null || buildings.contains(building)) {
            return false;
        }
        double currentArea = 0;
        int currentCapacity = 0;
        for (Batiment b : buildings) {
            currentArea += b.getSuperficie();
            currentCapacity += b.getCapaciteAccueil();
        }
        if (currentArea + building.getSuperficie() > maxArea) {
            return false;
        }
        if (currentCapacity + building.getCapaciteAccueil() > maxCapacity) {
            return false;
        }
        if (displayName != null && !displayName.isBlank()) {
            buildingNames.put(building, displayName.trim());
        }
        return buildings.add(building);
    }

    public String getBuildingName(Batiment building) {
        if (building == null) {
            return "";
        }
        return buildingNames.getOrDefault(building, building.getClass().getSimpleName());
    }

    public int getCharacterCount() {
        int total = 0;
        for (Batiment b : buildings) {
            total += b.getPersonnages().size();
        }
        return total;
    }

    public void displayCharacterCount() {
        System.out.println("Personnages dans " + name + " : " + getCharacterCount());
    }

    public void displayAllBuildingCharacters() {
        System.out.println("=== Bâtiments de " + name + " ===");
        if (buildings.isEmpty()) {
            System.out.println("(aucun bâtiment)");
            return;
        }
        for (Batiment b : buildings) {
            System.out.println("- " + getBuildingName(b) + " [" + b.getProprete() + "] :");
            if (b.getPersonnages().isEmpty()) {
                System.out.println("  (vide)");
            } else {
                for (Personnage p : b.getPersonnages()) {
                    System.out.println("  * " + p);
                }
            }
        }
    }

    public int calculateTotalMagic() {
        int total = 0;
        for (Batiment b : buildings) {
            for (Personnage p : b.getPersonnages()) {
                int magic = p.getIndicateurMagie();
                // La magie des enfants visiteurs compte double
                if (p instanceof EnfantVisiteur) {
                    total += magic * 2;
                } else {
                    total += magic;
                }
            }
        }
        return total;
    }

    public boolean isVictory() {
        return calculateTotalMagic() >= victoryThreshold;
    }

    public boolean isDefeat() {
        return calculateTotalMagic() <= defeatThreshold;
    }

    public boolean isGameOver() {
        return isVictory() || isDefeat();
    }

    public String formatMagicBar() {
        int total = calculateTotalMagic();
        int width = 20;
        int filled = Math.max(0, Math.min(width, (int) Math.round((double) total / victoryThreshold * width)));
        return "[" + "#".repeat(filled) + "-".repeat(width - filled) + "] " + total + " / " + victoryThreshold;
    }

    public void runRandomEvents() {
        Nourriture[] foods = Nourriture.values();
        Farce[] pranks = Farce.values();

        for (Batiment b : buildings) {
            b.tourDeSimulation();

            if (b.getCapaciteAccueil() > 0 && random.nextDouble() < 0.30) {
                b.salir();
            }

            if (b instanceof Reserve reserve && random.nextDouble() < 0.50) {
                Nourriture food = foods[random.nextInt(foods.length)];
                int qty = 1 + random.nextInt(5);
                if (reserve.reapprovisionner(food, qty)) {
                    System.out.println("[Réserve] +" + qty + " " + food.getNom() + " ajouté(s)");
                }
            }

            for (Personnage p : new ArrayList<>(b.getPersonnages())) {
                if (!p.isEnVie()) {
                    continue;
                }
                if (random.nextDouble() < 0.35) {
                    p.setIndicateurFaim(p.getIndicateurFaim() + 5);
                    if (!p.isEnVie()) {
                        continue;
                    }
                    p.setIndicateurFatigue(p.getIndicateurFatigue() + 5);
                    if (!p.isEnVie()) {
                        continue;
                    }
                }
                if (p.getIndicateurFaim() >= 80 || p.getIndicateurFatigue() >= 80) {
                    p.baisserMagie(12);
                }
                if (random.nextDouble() < 0.25) {
                    System.out.println("[Son] " + p.getNom() + " : " + p.emettreSon());
                }
                if (p instanceof Lutin lutin && !lutin.isEnRepos() && random.nextDouble() < 0.25) {
                    Farce prank = pranks[random.nextInt(pranks.length)];
                    lutin.devenirFarceur();
                    lutin.faireUneFarce(prank);
                    System.out.println("[Farce] " + lutin.getNom() + " a fait la farce : " + prank + " !");
                    lutin.redevenirNormal();
                }
            }

            grimEncounter(b);
        }
    }

    private void grimEncounter(Batiment building) {
        if (random.nextDouble() >= 0.15) {
            return;
        }
        List<Creature> predators = new ArrayList<>();
        List<Humanoide> humanoids = new ArrayList<>();
        for (Personnage p : building.getPersonnages()) {
            if (p instanceof Lycanthrope && p.isEnVie() && !p.isEnRepos()) {
                predators.add((Creature) p);
            } else if (p instanceof Humanoide && p.isEnVie()) {
                humanoids.add((Humanoide) p);
            }
        }
        if (predators.isEmpty() || humanoids.isEmpty()) {
            return;
        }

        Creature predator = predators.get(random.nextInt(predators.size()));
        Humanoide victim = humanoids.get(random.nextInt(humanoids.size()));
        RencontreFunebre encounter = new RencontreFunebre(random);
        encounter.seDerouler(victim, predator);
        if (!victim.isEnVie()) {
            System.out.println("[Rencontre funèbre] " + predator.getNom() + " a dévoré " + victim.getNom()
                    + " dans " + getBuildingName(building) + " !");
        }
    }

    private void displayAlerts() {
        for (Batiment b : buildings) {
            if (b.getProprete() == Proprete.MAUVAIS) {
                System.out.println("[Alerte] " + getBuildingName(b) + " est SALE (MAUVAIS) !");
            }
            boolean hasLycanthrope = false;
            boolean hasHumanoid = false;
            for (Personnage p : b.getPersonnages()) {
                if (p instanceof Lycanthrope) hasLycanthrope = true;
                if (p instanceof Humanoide) hasHumanoid = true;
                if (p.getIndicateurFaim() >= 80) {
                    System.out.println("[Alerte] " + p.getNom() + " a très faim (" + p.getIndicateurFaim() + "/100) !");
                }
                if (p.getIndicateurFatigue() >= 80) {
                    System.out.println("[Alerte] " + p.getNom() + " est épuisé(e) (" + p.getIndicateurFatigue() + "/100) !");
                }
            }
            if (hasLycanthrope && hasHumanoid) {
                System.out.println("[Danger] Un Lycanthrope partage " + getBuildingName(b) + " avec des humanoïdes !");
            }
        }
    }

    public void startSimulation(MenuPereNoel menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Menu cannot be null");
        }
        System.out.println("==========================================");
        System.out.println("   BIENVENUE DANS LE " + name.toUpperCase());
        System.out.println("==========================================");
        int turn = 1;

        while (!isGameOver() && turn <= maxTurns) {
            System.out.println("\n================ Tour " + turn + "/" + maxTurns + " ================");
            TourHorloge.getInstance().donnerHeure();
            runRandomEvents();
            System.out.println("Magie : " + formatMagicBar());
            displayAlerts();

            if (isGameOver()) {
                break;
            }

            menu.playTurn(this);
            turn++;
        }

        System.out.println("\n==========================================");
        if (isVictory()) {
            System.out.println("VICTOIRE ! Magie : " + formatMagicBar());
            System.out.println("La tournée du Père Noël est lancée !");
        } else if (isDefeat()) {
            System.out.println("DÉFAITE... Magie : " + formatMagicBar());
            System.out.println("La magie de Noël s'est éteinte.");
        } else {
            System.out.println("TEMPS ÉCOULÉ... La nuit de Noël est arrivée.");
            System.out.println("Magie finale : " + formatMagicBar());
        }
        System.out.println("==========================================");
    }
}
