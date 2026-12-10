package village;

import batiments.Batiment;
import personnages.Creature;
import personnages.Humanoide;
import personnages.Personnage;
import personnages.creatures.AlphaCouple;
import personnages.creatures.Lycanthrope;
import personnages.creatures.Pack;
import personnages.humanoides.EnfantVisiteur;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Village {
    private static final int DEFAULT_MAX_TURNS = 30;

    private final String name;
    private final PereNoel pereNoel;
    private final double maxArea;
    private final int maxCapacity;
    private final List<Batiment> buildings;
    private final int victoryThreshold;
    private final int defeatThreshold;
    private final int maxTurns;
    private final Random random;
    private static final int YEAR_LENGTH = 12;
    private static final int MATING_START = 3;
    private static final int MATING_DURATION = 3;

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
        return buildings.add(building);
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
            System.out.println("- " + b.getClass().getSimpleName() + " :");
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

    static boolean isMatingSeason(int turn) {
        int position = turn % YEAR_LENGTH;
        return position >= MATING_START && position < MATING_START + MATING_DURATION;
    }

    private void reproducePacks() {
        List<Pack> packs = new ArrayList<>();
        for (Batiment building : buildings) {
            for (Personnage character : building.getPersonnages()) {
                if (character instanceof Lycanthrope lycanthrope && lycanthrope.getPack() != null) {
                    Pack pack = lycanthrope.getPack();
                    if (!packs.contains(pack)) {
                        packs.add(pack);
                    }
                }
            }
        }
        for (Pack pack : packs) {
            AlphaCouple alphaCouple = pack.getAlphaCouple();
            if (alphaCouple != null) {
                List<Lycanthrope> litter = alphaCouple.reproduce();
                System.out.println("[Birth] " + litter.size() + " young lycanthrope(s) in pack "
                    + pack.getName() + ".");
            }
        }
    }

    public void runRandomEvents() {
        for (Batiment b : buildings) {
            b.tourDeSimulation();

            if (random.nextDouble() < 0.30) {
                b.salir();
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
                    p.baisserMagie(2);
                }
                if (random.nextDouble() < 0.25) {
                    System.out.println("[Son] " + p.getNom() + " : " + p.emettreSon());
                }
            }

            grimEncounter(b);
        }
    }

    private void grimEncounter(Batiment building) {
        if (random.nextDouble() >= 0.15) {
            return;
        }
        List<Creature> creatures = new ArrayList<>();
        List<Humanoide> humanoids = new ArrayList<>();
        for (Personnage p : building.getPersonnages()) {
            if (p instanceof Creature) {
                creatures.add((Creature) p);
            } else if (p instanceof Humanoide) {
                humanoids.add((Humanoide) p);
            }
        }
        if (creatures.isEmpty() || humanoids.isEmpty()) {
            return;
        }

        Creature predator = creatures.get(random.nextInt(creatures.size()));
        Humanoide victim = humanoids.get(random.nextInt(humanoids.size()));
        if (building.quitter(victim)) {
            System.out.println("[Rencontre funèbre] " + predator.getNom() + " a dévoré " + victim.getNom()
                    + " dans " + building.getClass().getSimpleName() + " !");
            for (Humanoide witness : humanoids) {
                if (witness != victim) {
                    witness.baisserMagie(25);
                }
            }
        }
    }

    public void startSimulation(MenuPereNoel menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Menu cannot be null");
        }
        System.out.println("=== Bienvenue dans le " + name + " ===");
        int turn = 1;

        while (!isGameOver() && turn <= maxTurns) {
            System.out.println("\n=== Tour " + turn + "/" + maxTurns + " ===");
            if (turn % YEAR_LENGTH == MATING_START) {
                reproducePacks();
            }
            runRandomEvents();

            if (isGameOver()) {
                break;
            }

            menu.playTurn(this);
            turn++;
        }

        if (isVictory()) {
            System.out.println("\nVICTOIRE ! Magie totale : " + calculateTotalMagic() + " -> La tournée du Père Noël est lancée !");
        } else if (isDefeat()) {
            System.out.println("\nDÉFAITE... Magie totale : " + calculateTotalMagic() + " -> La magie de Noël s'est éteinte.");
        } else {
            System.out.println("\nTEMPS ÉCOULÉ... La nuit de Noël est arrivée avec " + calculateTotalMagic() + " de magie (objectif : " + victoryThreshold + ").");
        }
    }
}
