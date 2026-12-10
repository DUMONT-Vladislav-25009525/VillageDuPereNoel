package village;

import buildings.Building;
import buildings.Cleanliness;
import buildings.types.Workshop;
import buildings.types.Shop;
import buildings.types.PostOffice;
import buildings.types.MagicSchool;
import characters.Npc;
import characters.creatures.werewolves.Werewolf;
import characters.humanoids.PostmanElf;
import characters.humanoids.VisitingChild;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;
import characters.interfaces.FantasticBeing;

/**
 * Aggressive strategy: prioritizes moving characters into magic-generating buildings as fast as possible.
 */
public class SpeedrunAutoStrategy implements AutoPlayStrategy {

    @Override
    /** Executes getName. */
    public String getName() {
        return "Rapide (Speedrun)";
    }

    @Override
    /** Executes chooseNextAction. */
    public SantaCommand chooseNextAction(Village village, Santa santa) {
        Building workshop = findOpenBuilding(village, Workshop.class);
        Building postOffice = findOpenBuilding(village, PostOffice.class);
        Building boutique = findOpenBuilding(village, Shop.class);
        Building magicSchool = findOpenBuilding(village, MagicSchool.class);

        for (Building origin : village.getBuildings()) {
            if (origin instanceof Workshop || origin instanceof PostOffice
                    || origin instanceof Shop || origin instanceof MagicSchool) {
                continue;
            }
            for (Npc p : origin.getCharacters()) {
                if (!p.isAlive() || p instanceof Werewolf) continue;
                if (p instanceof VisitingChild && boutique != null) {
                    return new TransferCommand(santa, village, p, origin, boutique);
                }
                if ((p instanceof Elf || p instanceof ChristmasFairy) && workshop != null) {
                    return new TransferCommand(santa, village, p, origin, workshop);
                }
                if (p instanceof PostmanElf && postOffice != null) {
                    return new TransferCommand(santa, village, p, origin, postOffice);
                }
                if (p instanceof FantasticBeing && magicSchool != null) {
                    return new TransferCommand(santa, village, p, origin, magicSchool);
                }
            }
        }
        for (Building b : village.getBuildings()) {
            if (b.getCleanliness() == Cleanliness.BAD && b.getCharacterCount() == 0 && b.canBeMaintained()) {
                return new MaintainCommand(santa, village, b);
            }
        }
        return null;
    }

    private Building findOpenBuilding(Village village, Class<? extends Building> type) {
        for (Building b : village.getBuildings()) {
            if (type.isInstance(b) && b.isOpen() && b.getCharacters().size() < b.getCapacity()) {
                return b;
            }
        }
        return null;
    }
}
