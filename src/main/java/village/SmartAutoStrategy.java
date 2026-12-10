package village;

import buildings.Building;
import buildings.Cleanliness;
import buildings.types.*;
import characters.Humanoid;
import characters.Npc;
import characters.creatures.Snowman;
import characters.creatures.werewolves.Werewolf;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;
import characters.humanoids.PostmanElf;
import characters.humanoids.VisitingChild;
import characters.interfaces.FantasticBeing;

/**
 * Utility-scoring AI strategy: prevents deaths, checks admission rules via canWelcome(),
 * prioritizes high-yield magic producers (e.g. VisitingChild x2), and cleans dirty buildings.
 */
public class SmartAutoStrategy implements AutoPlayStrategy {

    @Override
    /** Executes getName. */
    public String getName() {
        return "Optimale (IA)";
    }

    @Override
    /** Executes chooseNextAction. */
    public SantaCommand chooseNextAction(Village village, Santa santa) {
        SantaCommand bestCommand = null;
        int bestScore = 0;

        for (Building origin : village.getBuildings()) {
            boolean hasWolf = origin.getCharacters().stream().anyMatch(c -> c instanceof Werewolf);

            if (origin.getCleanliness() == Cleanliness.BAD
                    && origin.getCharacterCount() == 0
                    && origin.canBeMaintained()) {
                int score = 35;
                if (score > bestScore) {
                    bestScore = score;
                    bestCommand = new MaintainCommand(santa, village, origin);
                }
            }

            for (Npc p : origin.getCharacters()) {
                if (!p.isAlive()) {
                    continue;
                }

                // 1. Critical survival: Snowman melting indoors
                if (p instanceof Snowman s && !(origin instanceof Playground) && s.getFreshness() <= 4) {
                    Building playground = findBestTarget(village, Playground.class, origin, p);
                    if (playground != null && 120 > bestScore) {
                        bestScore = 120;
                        bestCommand = new TransferCommand(santa, village, p, origin, playground);
                    }
                }

                // 2. Critical survival: Hunger >= 75 -> CandyShop
                if (p.getHunger() >= 75 && !(origin instanceof CandyShop)) {
                    Building candyShop = findBestTarget(village, CandyShop.class, origin, p);
                    int score = (p instanceof VisitingChild) ? 115 : 105;
                    if (candyShop != null && score > bestScore) {
                        bestScore = score;
                        bestCommand = new TransferCommand(santa, village, p, origin, candyShop);
                    }
                }

                // 3. Critical survival: Fatigue >= 75 -> valid Chalet or Enclosure
                if (p.getFatigue() >= 75 && !(origin instanceof Chalet) && !(origin instanceof Enclosure)) {
                    Building rest = findBestRestTarget(village, origin, p);
                    int score = (p instanceof VisitingChild) ? 110 : 100;
                    if (rest != null && score > bestScore) {
                        bestScore = score;
                        bestCommand = new TransferCommand(santa, village, p, origin, rest);
                    }
                }

                // 4. Separate humanoids from werewolves
                if (hasWolf && p instanceof Humanoid) {
                    Building safe = findBestTarget(village, CandyShop.class, origin, p);
                    if (safe != null && 95 > bestScore) {
                        bestScore = 95;
                        bestCommand = new TransferCommand(santa, village, p, origin, safe);
                    }
                }

                // 5. Return recovered characters (or move idle workers) to magic-generating buildings
                if (p.getHunger() < 60 && p.getFatigue() < 60 && !(p instanceof Werewolf)) {
                    Building magicTarget = findBestMagicBuilding(village, origin, p);
                    if (magicTarget != null) {
                        int score = (p instanceof VisitingChild) ? 80 : 60;
                        if (origin instanceof Chalet || origin instanceof CandyShop || origin instanceof Enclosure) {
                            score += 15; // prioritize moving rested/fed characters back to work
                        }
                        if (score > bestScore) {
                            bestScore = score;
                            bestCommand = new TransferCommand(santa, village, p, origin, magicTarget);
                        }
                    }
                }
            }
        }
        return bestCommand;
    }

    private Building findBestMagicBuilding(Village village, Building origin, Npc p) {
        if (p instanceof VisitingChild) {
            return (origin instanceof Shop) ? null : findBestTarget(village, Shop.class, origin, p);
        }
        if (p instanceof Elf || p instanceof ChristmasFairy) {
            return (origin instanceof Workshop) ? null : findBestTarget(village, Workshop.class, origin, p);
        }
        if (p instanceof PostmanElf) {
            return (origin instanceof PostOffice) ? null : findBestTarget(village, PostOffice.class, origin, p);
        }
        if (p instanceof FantasticBeing) {
            return (origin instanceof MagicSchool) ? null : findBestTarget(village, MagicSchool.class, origin, p);
        }
        return null;
    }

    private Building findBestTarget(Village village, Class<? extends Building> type, Building origin, Npc p) {
        for (Building b : village.getBuildings()) {
            if (b != origin && type.isInstance(b) && b.canWelcome(p)) {
                return b;
            }
        }
        return null;
    }

    private Building findBestRestTarget(Village village, Building origin, Npc p) {
        Class<? extends Building> targetType = (p instanceof Humanoid) ? Chalet.class : Enclosure.class;
        return findBestTarget(village, targetType, origin, p);
    }
}
