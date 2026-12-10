package village;

import buildings.Building;
import buildings.Cleanliness;
import buildings.types.Chalet;
import buildings.types.Enclosure;
import buildings.types.Storage;
import buildings.types.ClockTower;
import characters.Creature;
import characters.Humanoid;
import characters.Food;
import characters.Npc;
import characters.DeadlyEncounter;
import characters.Gender;
import characters.creatures.werewolves.AgeCategory;
import characters.creatures.werewolves.AlphaCouple;
import characters.creatures.werewolves.HowlType;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.werewolves.Pack;
import characters.creatures.werewolves.Rank;
import characters.humanoids.VisitingChild;
import characters.humanoids.Prank;
import characters.humanoids.Human;
import characters.humanoids.Elf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** Represents Village in the Santa's Village simulation. */
public class Village {
    private static final int DEFAULT_MAX_TURNS = 25;

    private final String name;
    private final Santa santa;
    private final double maxArea;
    private final int maxCapacity;
    private final List<Building> buildings;
    private final Map<Building, String> buildingNames;
    private final int victoryThreshold;
    private final int defeatThreshold;
    private final int maxTurns;
    private final Random random;
    private final List<VillageObserver> observers = new ArrayList<>();
    private static final int YEAR_LENGTH = 12;
    private static final int MATING_START = 3;
    private static final int MATING_DURATION = 3;
    private static final double DOMINATION_CHANCE = 0.25;
    private static final double SOLITARY_OMEGA_CHANCE = 0.20;
    private static final double AGING_CHANCE = 0.20;
    private static final double RANDOM_HOWL_CHANCE = 0.30;
    private static final double TRANSFORM_CHANCE = 0.10;

    /** Creates a new Village instance. */
    public Village(String name, double maxArea, int maxCapacity, int victoryThreshold, int defeatThreshold) {
        this(name, maxArea, maxCapacity, victoryThreshold, defeatThreshold, DEFAULT_MAX_TURNS);
    }

    /** Creates a new Village instance. */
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
        this.santa = Santa.getInstance();
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.buildings = new ArrayList<>();
        this.buildingNames = new HashMap<>();
        this.victoryThreshold = victoryThreshold;
        this.defeatThreshold = defeatThreshold;
        this.maxTurns = maxTurns;
        this.random = new Random();
    }

    /** Executes getName. */
    public String getName() {
        return name;
    }

    /** Executes getSanta. */
    public Santa getSanta() {
        return santa;
    }

    /** Executes getMaxArea. */
    public double getMaxArea() {
        return maxArea;
    }

    /** Executes getMaxCapacity. */
    public int getMaxCapacity() {
        return maxCapacity;
    }

    /** Executes getVictoryThreshold. */
    public int getVictoryThreshold() {
        return victoryThreshold;
    }

    /** Executes getDefeatThreshold. */
    public int getDefeatThreshold() {
        return defeatThreshold;
    }

    /** Executes getMaxTurns. */
    public int getMaxTurns() {
        return maxTurns;
    }

    /** Executes getBuildings. */
    public List<Building> getBuildings() {
        return Collections.unmodifiableList(buildings);
    }

    /** Executes addObserver. */
    public void addObserver(VillageObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /** Executes removeObserver. */
    public void removeObserver(VillageObserver observer) {
        observers.remove(observer);
    }

    /** Executes notifyObservers. */
    public void notifyObservers() {
        for (VillageObserver observer : new ArrayList<>(observers)) {
            observer.onVillageUpdated(this);
        }
    }

    /** Executes addBuilding. */
    public boolean addBuilding(Building building) {
        return addBuilding(building, null);
    }

    /** Executes addBuilding. */
    public boolean addBuilding(Building building, String displayName) {
        if (building == null || buildings.contains(building)) {
            return false;
        }
        double currentArea = 0;
        int currentCapacity = 0;
        for (Building b : buildings) {
            currentArea += b.getArea();
            currentCapacity += b.getCapacity();
        }
        if (currentArea + building.getArea() > maxArea) {
            return false;
        }
        if (currentCapacity + building.getCapacity() > maxCapacity) {
            return false;
        }
        if (displayName != null && !displayName.isBlank()) {
            buildingNames.put(building, displayName.trim());
        }
        return buildings.add(building);
    }

    /** Executes getBuildingName. */
    public String getBuildingName(Building building) {
        if (building == null) {
            return "";
        }
        return buildingNames.getOrDefault(building, building.getClass().getSimpleName());
    }

    /** Executes getCharacterCount. */
    public int getCharacterCount() {
        int total = 0;
        for (Building b : buildings) {
            total += b.getCharacters().size();
        }
        return total;
    }

    /** Executes displayCharacterCount. */
    public void displayCharacterCount() {
        System.out.println("Personnages dans " + name + " : " + getCharacterCount());
    }

    /** Executes displayAllBuildingCharacters. */
    public void displayAllBuildingCharacters() {
        System.out.println("=== Bâtiments de " + name + " ===");
        if (buildings.isEmpty()) {
            System.out.println("(aucun bâtiment)");
            return;
        }
        for (Building b : buildings) {
            System.out.println("- " + getBuildingName(b) + " [" + b.getCleanliness() + "] :");
            if (b.getCharacters().isEmpty()) {
                System.out.println("  (vide)");
            } else {
                for (Npc p : b.getCharacters()) {
                    System.out.println("  * " + p);
                }
            }
        }
    }

    /** Executes calculateTotalMagic. */
    public int calculateTotalMagic() {
        int total = 0;
        for (Building b : buildings) {
            for (Npc p : b.getCharacters()) {
                int magic = p.getMagic();
                // La magie des enfants visiteurs compte double
                if (p instanceof VisitingChild) {
                    total += magic * 2;
                } else {
                    total += magic;
                }
            }
        }
        return total;
    }

    /** Executes isVictory. */
    public boolean isVictory() {
        return calculateTotalMagic() >= victoryThreshold;
    }

    /** Executes isDefeat. */
    public boolean isDefeat() {
        return calculateTotalMagic() <= defeatThreshold;
    }

    /** Executes isGameOver. */
    public boolean isGameOver() {
        return isVictory() || isDefeat();
    }

    /** Executes formatMagicBar. */
    public String formatMagicBar() {
        int total = calculateTotalMagic();
        int width = 20;
        int filled = Math.max(0, Math.min(width, (int) Math.round((double) total / victoryThreshold * width)));
        return "[" + "#".repeat(filled) + "-".repeat(width - filled) + "] " + total + " / " + victoryThreshold;
    }

    /** Executes isMatingSeason. */
    public static boolean isMatingSeason(int turn) {
        int position = turn % YEAR_LENGTH;
        return position >= MATING_START && position < MATING_START + MATING_DURATION;
    }

    /** Executes isMatingSeasonStart. */
    public static boolean isMatingSeasonStart(int turn) {
        return isMatingSeason(turn) && !isMatingSeason(turn - 1);
    }

    /** Executes reproducePacks. */
    public void reproducePacks() {
        List<Pack> packs = new ArrayList<>();
        for (Building building : buildings) {
            for (Npc character : building.getCharacters()) {
                if (character instanceof Werewolf lycanthrope && lycanthrope.getPack() != null) {
                    Pack pack = lycanthrope.getPack();
                    if (!packs.contains(pack)) {
                        packs.add(pack);
                    }
                }
            }
        }
        for (Pack pack : packs) {
            AlphaCouple alphaCouple = pack.getAlphaCouple();
            if (alphaCouple == null) {
                continue;
            }

            Building host = alphaCouple.getMale().getLocation();
            if (host == null || !buildings.contains(host)
                    || alphaCouple.getFemale().getLocation() != host) {
                continue;
            }
            List<Werewolf> litter = reproduceWithRoom(pack, alphaCouple, host);
            int admitted = 0;
            for (Werewolf young : litter) {
                if (host.welcome(young) && young.isAlive()) {
                    admitted++;
                } else {
                    pack.remove(young);
                }
            }
            if (admitted > 0) {
                System.out.println("[Birth] " + admitted + " young lycanthrope(s) in pack "
                        + pack.getName() + ".");
            }
        }
    }

    private List<Werewolf> reproduceWithRoom(Pack pack, AlphaCouple alphaCouple, Building host) {
        List<Werewolf> weakestMembers = pack.getMembers().stream()
                .filter(member -> member.isAlive()
                        && member != alphaCouple.getMale()
                        && member != alphaCouple.getFemale()
                        && member.getLocation() == host)
                .sorted((member1, member2) -> compareByRankThenStrength(member1, member2))
                .toList();
        int availablePlaces = Math.max(0, host.getCapacity() - host.getCharacterCount());
        List<Werewolf> litter = alphaCouple.reproduce();
        int membersToMakeSolitary = Math.min(
                weakestMembers.size(), Math.max(0, litter.size() - availablePlaces));
        for (int index = 0; index < membersToMakeSolitary; index++) {
            Werewolf weakest = weakestMembers.get(index);
            if (!host.leave(weakest) || (weakest.getPack() == pack && !pack.remove(weakest))) {
                throw new IllegalStateException("Could not make the weakest pack member solitary");
            }
        }
        int litterPlaces = Math.min(litter.size(), availablePlaces + membersToMakeSolitary);
        for (Werewolf extraYoung : litter.subList(litterPlaces, litter.size())) {
            pack.remove(extraYoung);
        }
        return List.copyOf(litter.subList(0, litterPlaces));
    }

    private static int compareByRankThenStrength(Werewolf first, Werewolf second) {
        Rank firstRank = first.getRank();
        Rank secondRank = second.getRank();
        if (firstRank == null && secondRank != null) {
            return -1;
        }
        if (firstRank != null && secondRank == null) {
            return 1;
        }
        if (firstRank != null && firstRank != secondRank) {
            return firstRank.isLowerThan(secondRank) ? -1 : 1;
        }
        return Integer.compare(first.getStrength(), second.getStrength());
    }

    /** Executes runRandomEvents. */
    public void runRandomEvents() {
        Food[] foods = Food.values();
        Prank[] pranks = Prank.values();

        for (Building b : buildings) {
            b.simulationTurn();

            if (b.getCapacity() > 0 && random.nextDouble() < 0.30) {
                b.dirty();
            }

            if (b instanceof Storage reserve && random.nextDouble() < 0.50) {
                Food food = foods[random.nextInt(foods.length)];
                int qty = 1 + random.nextInt(5);
                if (reserve.restock(food, qty)) {
                    System.out.println("[Réserve] +" + qty + " " + food.getName() + " ajouté(s)");
                }
            }

            for (Npc p : new ArrayList<>(b.getCharacters())) {
                if (!p.isAlive()) {
                    continue;
                }
                if (random.nextDouble() < 0.35) {
                    p.setHunger(p.getHunger() + 5);
                    if (!p.isAlive()) {
                        continue;
                    }
                    p.setFatigue(p.getFatigue() + 5);
                    if (!p.isAlive()) {
                        continue;
                    }
                }
                if (p.getHunger() >= 80 || p.getFatigue() >= 80) {
                    p.decreaseMagic(12);
                }
                if (random.nextDouble() < 0.25) {
                    System.out.println("[Son] " + p.getName() + " : " + p.emitSound());
                }
                if (p instanceof Elf lutin && !lutin.isResting() && random.nextDouble() < 0.25) {
                    Prank prank = pranks[random.nextInt(pranks.length)];
                    lutin.becomePrankster();
                    lutin.playPrank(prank);
                    System.out.println("[Farce] " + lutin.getName() + " a fait la farce : " + prank + " !");
                    lutin.becomeNormal();
                }
            }

            grimEncounter(b);
        }
        notifyObservers();
    }

    private void grimEncounter(Building building) {
        if (random.nextDouble() >= 0.15) {
            return;
        }
        List<Creature> predators = new ArrayList<>();
        List<Humanoid> humanoids = new ArrayList<>();
        for (Npc p : building.getCharacters()) {
            if (p instanceof Werewolf && p.isAlive() && !p.isResting()) {
                predators.add((Creature) p);
            } else if (p instanceof Humanoid && p.isAlive()) {
                humanoids.add((Humanoid) p);
            }
        }
        if (predators.isEmpty() || humanoids.isEmpty()) {
            return;
        }

        Creature predator = predators.get(random.nextInt(predators.size()));
        Humanoid victim = humanoids.get(random.nextInt(humanoids.size()));
        DeadlyEncounter encounter = new DeadlyEncounter(random);
        encounter.occur(victim, predator);
        if (!victim.isAlive()) {
            System.out.println("[Rencontre funèbre] " + predator.getName() + " a dévoré " + victim.getName()
                    + " dans " + getBuildingName(building) + " !");
        }
    }

    private void displayAlerts() {
        for (Building b : buildings) {
            if (b.getCleanliness() == Cleanliness.BAD) {
                System.out.println("[Alerte] " + getBuildingName(b) + " est SALE (MAUVAIS) !");
            }
            boolean hasLycanthrope = false;
            boolean hasHumanoid = false;
            for (Npc p : b.getCharacters()) {
                if (p instanceof Werewolf) hasLycanthrope = true;
                if (p instanceof Humanoid) hasHumanoid = true;
                if (p.getHunger() >= 80) {
                    System.out.println("[Alerte] " + p.getName() + " a très faim (" + p.getHunger() + "/100) !");
                }
                if (p.getFatigue() >= 80) {
                    System.out.println("[Alerte] " + p.getName() + " est épuisé(e) (" + p.getFatigue() + "/100) !");
                }
            }
            if (hasLycanthrope && hasHumanoid) {
                System.out.println("[Danger] Un Lycanthrope partage " + getBuildingName(b) + " avec des humanoïdes !");
            }
        }
    }

    /** Executes startSimulation. */
    public void startSimulation(SantaMenu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Menu cannot be null");
        }
        System.out.println("==========================================");
        System.out.println("   BIENVENUE DANS LE " + name.toUpperCase());
        System.out.println("==========================================");
        boolean hadLycanthropes = hasLivingWerewolves();
        int turn = 1;

        while (!isGameOver() && turn <= maxTurns) {
            if (hadLycanthropes && !hasLivingWerewolves()) {
                System.out.println("Plus aucun lycanthrope présent dans le village. Fin de la simulation.");
                break;
            }
            System.out.println("\n================ Tour " + turn + "/" + maxTurns + " ================");
            ClockTower.getInstance().tellTime();
            updateWerewolfColony(turn);
            runRandomEvents();
            System.out.println("Magie : " + formatMagicBar());
            displayAlerts();

            if (isGameOver()) {
                break;
            }
            if (hadLycanthropes && !hasLivingWerewolves()) {
                System.out.println("Plus aucun lycanthrope présent dans le village. Fin de la simulation.");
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

    /**
     * Checks if at least one living lycanthrope is currently in the village.
     */
    public boolean hasLivingWerewolves() {
        for (Building b : buildings) {
            for (Npc p : b.getCharacters()) {
                if (p instanceof Werewolf l && l.isAlive()) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Founds a new pack in an enclosure without a pack when at least one living adult solitary male
     * and one living adult solitary female are present together.
     */
    public Pack foundPackIfReady(Enclosure enclos) {
        if (enclos == null || enclos.getPack() != null) {
            return null;
        }
        List<Werewolf> solitaires = new ArrayList<>();
        boolean hasAdultMale = false;
        boolean hasAdultFemale = false;
        for (Npc p : enclos.getCharacters()) {
            if (p instanceof Werewolf l && l.isAlive() && l.getPack() == null) {
                solitaires.add(l);
                if (l.getAgeCategory() == AgeCategory.ADULT) {
                    if (l.getGender() == Gender.MALE) {
                        hasAdultMale = true;
                    } else if (l.getGender() == Gender.FEMALE) {
                        hasAdultFemale = true;
                    }
                }
            }
        }
        if (!hasAdultMale || !hasAdultFemale) {
            return null;
        }
        Pack newPack = new Pack("Meute " + getBuildingName(enclos));
        newPack.createHierarchy(solitaires);
        if (enclos.attachPack(newPack)) {
            System.out.println("[Meute] Nouvelle meute fondée dans " + getBuildingName(enclos)
                    + " (" + solitaires.size() + " membres).");
            return newPack;
        }
        return null;
    }

    /**
     * Runs one full colony turn across all enclosures and packs:
     * pack foundation, seasonal reproduction, hierarchy evolution, aging, howls, and transformations.
     */
    public void updateWerewolfColony(int turn) {
        for (Building b : buildings) {
            if (b instanceof Enclosure enclos) {
                foundPackIfReady(enclos);
            }
        }
        if (isMatingSeasonStart(turn)) {
            reproducePacks();
        }
        List<Pack> packs = collectActivePacks();
        HowlType[] howlTypes = HowlType.values();
        for (Pack pack : packs) {
            if (pack.isDissolved()) {
                continue;
            }
            if (turn > MATING_START) {
                List<Werewolf> snapshot = new ArrayList<>(pack.getMembers());
                if (snapshot.size() >= 2 && random.nextDouble() < DOMINATION_CHANCE) {
                    Werewolf aggressor = snapshot.get(random.nextInt(snapshot.size()));
                    Werewolf target = snapshot.get(random.nextInt(snapshot.size()));
                    if (aggressor != target && aggressor.isAlive() && target.isAlive()) {
                        pack.attemptDomination(aggressor, target);
                    }
                }
                pack.decreaseRanks();
                pack.declareOmegas();
            }
            for (Werewolf member : new ArrayList<>(pack.getMembers())) {
                if (pack.isDissolved()) {
                    break;
                }
                if (!member.isAlive()) {
                    continue;
                }
                if (turn > MATING_START && member.getRank() == Rank.OMEGA
                        && random.nextDouble() < SOLITARY_OMEGA_CHANCE) {
                    member.leavePack();
                    continue;
                }
                if (turn > MATING_START && random.nextDouble() < AGING_CHANCE) {
                    member.setAge(member.getAge() + 1);
                }
                if (random.nextDouble() < RANDOM_HOWL_CHANCE) {
                    member.howl(howlTypes[random.nextInt(howlTypes.length)]);
                }
                if (turn > MATING_START && random.nextDouble() < TRANSFORM_CHANCE) {
                    member.transform().ifPresent(this::welcomeTransformedHuman);
                }
            }
        }
        notifyObservers();
    }

    /**
     * Displays characteristics of every active pack and its lycanthropes in the village.
     */
    public void displayAllPacks() {
        List<Pack> packs = collectActivePacks();
        if (packs.isEmpty()) {
            System.out.println("Aucune meute dans le village.");
            return;
        }
        for (Pack pack : packs) {
            pack.display();
        }
    }

    private List<Pack> collectActivePacks() {
        List<Pack> packs = new ArrayList<>();
        for (Building building : buildings) {
            if (building instanceof Enclosure enclos && enclos.getPack() != null
                    && !enclos.getPack().isDissolved() && !packs.contains(enclos.getPack())) {
                packs.add(enclos.getPack());
                continue;
            }
            for (Npc occupant : building.getCharacters()) {
                if (occupant instanceof Werewolf l && l.getPack() != null
                        && !l.getPack().isDissolved() && !packs.contains(l.getPack())) {
                    packs.add(l.getPack());
                }
            }
        }
        return packs;
    }

    private void welcomeTransformedHuman(Human human) {
        System.out.println("[Transformation] " + human.getName() + " s'est transformé en humain !");
        for (Building b : buildings) {
            if (b instanceof Chalet && b.isOpen() && b.welcome(human)) {
                return;
            }
        }
    }
}
