package village;

import buildings.Building;
import buildings.Cleanliness;
import buildings.types.*;
import characters.Humanoid;
import characters.Npc;
import characters.creatures.Snowman;
import characters.creatures.werewolves.Werewolf;
import characters.humanoids.PostmanElf;
import characters.humanoids.VisitingChild;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;
import characters.interfaces.FantasticBeing;

/**
 * Cautious strategy: saves characters in danger first, separates wolves, then maximizes magic.
 */
public class BalancedAutoStrategy implements AutoPlayStrategy {

    @Override
    /** Executes getName. */
    public String getName() {
        return "Prudente";
    }

    @Override
    /** Executes chooseNextAction. */
    public SantaCommand chooseNextAction(Village village, Santa santa) {
        Building candyShop = findBuilding(village, CandyShop.class, null);
        Building playground = findBuilding(village, Playground.class, null);
        Building workshop = findBuilding(village, Workshop.class, null);
        Building postOffice = findBuilding(village, PostOffice.class, null);
        Building boutique = findBuilding(village, Shop.class, null);
        Building magicSchool = findBuilding(village, MagicSchool.class, null);

        // 1. Save characters in immediate danger
        for (Building origin : village.getBuildings()) {
            for (Npc p : origin.getCharacters()) {
                if (!p.isAlive()) continue;
                if (p instanceof Snowman s && !(origin instanceof Playground) && s.getFreshness() <= 4
                        && playground != null && origin != playground && playground.canWelcome(p)) {
                    return new TransferCommand(santa, village, p, origin, playground);
                }
                if (p.getHunger() >= 70 && candyShop != null && origin != candyShop && candyShop.canWelcome(p)) {
                    return new TransferCommand(santa, village, p, origin, candyShop);
                }
                if (p.getFatigue() >= 70) {
                    Building rest = findRestBuilding(village, p, origin);
                    if (rest != null) {
                        return new TransferCommand(santa, village, p, origin, rest);
                    }
                }
            }
        }

        // 2. Separate humanoids from wolves
        for (Building origin : village.getBuildings()) {
            boolean hasWolf = origin.getCharacters().stream().anyMatch(p -> p instanceof Werewolf);
            if (!hasWolf) continue;
            for (Npc p : origin.getCharacters()) {
                if (p instanceof Humanoid && candyShop != null && origin != candyShop) {
                    return new TransferCommand(santa, village, p, origin, candyShop);
                }
            }
        }

        // 2b. Clean empty buildings in BAD cleanliness state
        for (Building b : village.getBuildings()) {
            if (b.getCleanliness() == Cleanliness.BAD && b.getCharacterCount() == 0 && b.canBeMaintained()) {
                return new MaintainCommand(santa, village, b);
            }
        }

        // 3. Send rested/fed workers to magic-generating buildings
        for (Building origin : village.getBuildings()) {
            if (origin instanceof Workshop || origin instanceof PostOffice
                    || origin instanceof Shop || origin instanceof MagicSchool) {
                continue;
            }
            for (Npc p : origin.getCharacters()) {
                if (!p.isAlive() || p.getHunger() >= 60 || p.getFatigue() >= 60) {
                    continue;
                }
                if (p instanceof VisitingChild && boutique != null && origin != boutique) {
                    return new TransferCommand(santa, village, p, origin, boutique);
                }
                if ((p instanceof Elf || p instanceof ChristmasFairy) && workshop != null && origin != workshop) {
                    return new TransferCommand(santa, village, p, origin, workshop);
                }
                if (p instanceof PostmanElf && postOffice != null && origin != postOffice) {
                    return new TransferCommand(santa, village, p, origin, postOffice);
                }
                if (p instanceof FantasticBeing && !(p instanceof Werewolf)
                        && magicSchool != null && origin != magicSchool) {
                    return new TransferCommand(santa, village, p, origin, magicSchool);
                }
            }
        }
        return null;
    }

    private Building findBuilding(Village village, Class<? extends Building> type, Npc candidate) {
        for (Building b : village.getBuildings()) {
            if (type.isInstance(b) && b.isOpen() && b.getCharacters().size() < b.getCapacity()
                    && (candidate == null || b.canWelcome(candidate))) {
                return b;
            }
        }
        return null;
    }

    private Building findRestBuilding(Village village, Npc p, Building origin) {
        Class<? extends Building> targetType = (p instanceof Humanoid) ? Chalet.class : Enclosure.class;
        for (Building b : village.getBuildings()) {
            if (targetType.isInstance(b) && b != origin && b.canWelcome(p)) {
                return b;
            }
        }
        return null;
    }
}
