package village;

import batiments.Batiment;
import batiments.Proprete;
import batiments.types.Chalet;
import batiments.types.Enclos;
import batiments.types.Reserve;
import batiments.types.TourHorloge;
import personnages.Creature;
import personnages.Humanoide;
import personnages.Nourriture;
import personnages.Personnage;
import personnages.RencontreFunebre;
import personnages.Sexe;
import personnages.creatures.lycanthropes.AgeCategory;
import personnages.creatures.lycanthropes.AlphaCouple;
import personnages.creatures.lycanthropes.HowlType;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.lycanthropes.Pack;
import personnages.creatures.lycanthropes.Rank;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.Farce;
import personnages.humanoides.Human;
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
    private final List<VillageObserver> observers = new ArrayList<>();
    private static final int YEAR_LENGTH = 12;
    private static final int MATING_START = 3;
    private static final int MATING_DURATION = 3;
    private static final double DOMINATION_CHANCE = 0.25;
    private static final double SOLITARY_OMEGA_CHANCE = 0.20;
    private static final double AGING_CHANCE = 0.20;
    private static final double RANDOM_HOWL_CHANCE = 0.30;
    private static final double TRANSFORM_CHANCE = 0.10;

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

    public void addObserver(VillageObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(VillageObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (VillageObserver observer : new ArrayList<>(observers)) {
            observer.onVillageUpdated(this);
        }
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

    public static boolean isMatingSeason(int turn) {
        int position = turn % YEAR_LENGTH;
        return position >= MATING_START && position < MATING_START + MATING_DURATION;
    }

    public static boolean isMatingSeasonStart(int turn) {
        return isMatingSeason(turn) && !isMatingSeason(turn - 1);
    }

    public void reproducePacks() {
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
            if (alphaCouple == null) {
                continue;
            }

            Batiment host = alphaCouple.getMale().getLocalisation();
            if (host == null || !buildings.contains(host)
                    || alphaCouple.getFemale().getLocalisation() != host) {
                continue;
            }
            List<Lycanthrope> litter = reproduceWithRoom(pack, alphaCouple, host);
            int admitted = 0;
            for (Lycanthrope young : litter) {
                if (host.accueillir(young) && young.isEnVie()) {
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

    private List<Lycanthrope> reproduceWithRoom(Pack pack, AlphaCouple alphaCouple, Batiment host) {
        List<Lycanthrope> weakestMembers = pack.getMembers().stream()
                .filter(member -> member.isEnVie()
                        && member != alphaCouple.getMale()
                        && member != alphaCouple.getFemale()
                        && member.getLocalisation() == host)
                .sorted((member1, member2) -> compareByRankThenStrength(member1, member2))
                .toList();
        int availablePlaces = Math.max(0, host.getCapaciteAccueil() - host.getNbPersonnages());
        List<Lycanthrope> litter = alphaCouple.reproduce();
        int membersToMakeSolitary = Math.min(
                weakestMembers.size(), Math.max(0, litter.size() - availablePlaces));
        for (int index = 0; index < membersToMakeSolitary; index++) {
            Lycanthrope weakest = weakestMembers.get(index);
            if (!host.quitter(weakest) || (weakest.getPack() == pack && !pack.remove(weakest))) {
                throw new IllegalStateException("Could not make the weakest pack member solitary");
            }
        }
        int litterPlaces = Math.min(litter.size(), availablePlaces + membersToMakeSolitary);
        for (Lycanthrope extraYoung : litter.subList(litterPlaces, litter.size())) {
            pack.remove(extraYoung);
        }
        return List.copyOf(litter.subList(0, litterPlaces));
    }

    private static int compareByRankThenStrength(Lycanthrope first, Lycanthrope second) {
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
        notifyObservers();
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
        boolean hadLycanthropes = hasLivingLycanthropes();
        int turn = 1;

        while (!isGameOver() && turn <= maxTurns) {
            if (hadLycanthropes && !hasLivingLycanthropes()) {
                System.out.println("Plus aucun lycanthrope présent dans le village. Fin de la simulation.");
                break;
            }
            System.out.println("\n================ Tour " + turn + "/" + maxTurns + " ================");
            TourHorloge.getInstance().donnerHeure();
            updateLycanthropeColony(turn);
            runRandomEvents();
            System.out.println("Magie : " + formatMagicBar());
            displayAlerts();

            if (isGameOver()) {
                break;
            }
            if (hadLycanthropes && !hasLivingLycanthropes()) {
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
    public boolean hasLivingLycanthropes() {
        for (Batiment b : buildings) {
            for (Personnage p : b.getPersonnages()) {
                if (p instanceof Lycanthrope l && l.isEnVie()) {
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
    public Pack foundPackIfReady(Enclos enclos) {
        if (enclos == null || enclos.getPack() != null) {
            return null;
        }
        List<Lycanthrope> solitaires = new ArrayList<>();
        boolean hasAdultMale = false;
        boolean hasAdultFemale = false;
        for (Personnage p : enclos.getPersonnages()) {
            if (p instanceof Lycanthrope l && l.isEnVie() && l.getPack() == null) {
                solitaires.add(l);
                if (l.getAgeCategory() == AgeCategory.ADULT) {
                    if (l.getSexe() == Sexe.HOMME) {
                        hasAdultMale = true;
                    } else if (l.getSexe() == Sexe.FEMME) {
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
        if (enclos.attacherMeute(newPack)) {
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
    public void updateLycanthropeColony(int turn) {
        for (Batiment b : buildings) {
            if (b instanceof Enclos enclos) {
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
                List<Lycanthrope> snapshot = new ArrayList<>(pack.getMembers());
                if (snapshot.size() >= 2 && random.nextDouble() < DOMINATION_CHANCE) {
                    Lycanthrope aggressor = snapshot.get(random.nextInt(snapshot.size()));
                    Lycanthrope target = snapshot.get(random.nextInt(snapshot.size()));
                    if (aggressor != target && aggressor.isEnVie() && target.isEnVie()) {
                        pack.attemptDomination(aggressor, target);
                    }
                }
                pack.decreaseRanks();
                pack.declareOmegas();
            }
            for (Lycanthrope member : new ArrayList<>(pack.getMembers())) {
                if (pack.isDissolved()) {
                    break;
                }
                if (!member.isEnVie()) {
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
            pack.afficher();
        }
    }

    private List<Pack> collectActivePacks() {
        List<Pack> packs = new ArrayList<>();
        for (Batiment building : buildings) {
            if (building instanceof Enclos enclos && enclos.getPack() != null
                    && !enclos.getPack().isDissolved() && !packs.contains(enclos.getPack())) {
                packs.add(enclos.getPack());
                continue;
            }
            for (Personnage occupant : building.getPersonnages()) {
                if (occupant instanceof Lycanthrope l && l.getPack() != null
                        && !l.getPack().isDissolved() && !packs.contains(l.getPack())) {
                    packs.add(l.getPack());
                }
            }
        }
        return packs;
    }

    private void welcomeTransformedHuman(Human human) {
        System.out.println("[Transformation] " + human.getNom() + " s'est transformé en humain !");
        for (Batiment b : buildings) {
            if (b instanceof Chalet && b.estOuvert() && b.accueillir(human)) {
                return;
            }
        }
    }
}
