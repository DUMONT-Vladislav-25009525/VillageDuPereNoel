package village;

import buildings.Cleanliness;
import buildings.types.*;
import characters.Food;
import characters.Gender;
import characters.creatures.NorthSpirit;
import characters.creatures.Reindeer;
import characters.creatures.Snowman;
import characters.creatures.werewolves.Werewolf;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;
import characters.humanoids.PostmanElf;
import characters.humanoids.VisitingChild;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class AutoPlayTest {

    @Test
    void maintainCommandCleansDirtyEmptyBuildingAndSupportsUndo() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Workshop workshop = new Workshop();
        village.addBuilding(workshop, "Atelier Nord");
        workshop.dirty();
        workshop.dirty();
        assertEquals(Cleanliness.BAD, workshop.getCleanliness());

        AtomicInteger notifications = new AtomicInteger();
        village.addObserver(v -> notifications.incrementAndGet());

        MaintainCommand cmd = new MaintainCommand(village.getSanta(), village, workshop);
        assertTrue(cmd.execute());
        assertEquals(Cleanliness.GOOD, workshop.getCleanliness());
        assertTrue(cmd.getDescription().contains("Atelier Nord"));
        assertEquals(1, notifications.get());

        cmd.undo();
        assertEquals(Cleanliness.BAD, workshop.getCleanliness());
        assertEquals(2, notifications.get());
    }

    @Test
    void maintainCommandRejectsNullArguments() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Workshop workshop = new Workshop();
        assertThrows(IllegalArgumentException.class, () -> new MaintainCommand(null, village, workshop));
        assertThrows(IllegalArgumentException.class, () -> new MaintainCommand(village.getSanta(), null, workshop));
        assertThrows(IllegalArgumentException.class, () -> new MaintainCommand(village.getSanta(), village, null));
    }

    @Test
    void balancedStrategyPrioritizesCleaningEmptyBadBuildingBeforeWork() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Chalet chalet = new Chalet();
        Workshop workshop = new Workshop();
        chalet.open();
        workshop.open();
        village.addBuilding(chalet, "Chalet");
        village.addBuilding(workshop, "Atelier");
        workshop.dirty();
        workshop.dirty();

        Elf elf = new Elf("Alix", Gender.FEMALE, 30, 10, 10, 20, false);
        assertTrue(chalet.welcome(elf));

        BalancedAutoStrategy strategy = new BalancedAutoStrategy();
        SantaCommand cmd = strategy.chooseNextAction(village, village.getSanta());
        assertInstanceOf(MaintainCommand.class, cmd);
        assertTrue(cmd.execute());
        assertEquals(Cleanliness.GOOD, workshop.getCleanliness());
    }

    @Test
    void speedrunStrategyMovesElfToWorkshopAndReachesVictory() {
        Village village = new Village("Pôle Nord", 5000, 200, 40, 0, 3);
        Chalet chalet = new Chalet();
        Workshop workshop = new Workshop();
        chalet.open();
        workshop.open();
        village.addBuilding(chalet, "Chalet");
        village.addBuilding(workshop, "Atelier");

        Elf elf1 = new Elf("Alix", Gender.FEMALE, 30, 0, 0, 15, false);
        Elf elf2 = new Elf("Balthazar", Gender.FEMALE, 35, 0, 0, 15, false);
        assertTrue(chalet.welcome(elf1));
        assertTrue(chalet.welcome(elf2));

        SpeedrunAutoStrategy strategy = new SpeedrunAutoStrategy();
        Santa santa = village.getSanta();

        for (int turn = 1; turn <= village.getMaxTurns() && !village.isGameOver(); turn++) {
            for (int action = 0; action < 3; action++) {
                SantaCommand cmd = strategy.chooseNextAction(village, santa);
                if (cmd != null) {
                    cmd.execute();
                }
            }
            village.runRandomEvents();
        }

        assertTrue(village.isVictory());
    }

    @Test
    void smartStrategyWinsMainVillageScenario() {
        Village village = new Village("Village du Père Noël", 5000.0, 250, 280, 50, 24);
        Storage storage = new Storage();
        storage.restock(Food.COOKIES, 30);
        Workshop workshop = new Workshop();
        PostOffice postOffice = new PostOffice();
        Chalet chaletZom = new Chalet();
        Chalet chaletFem = new Chalet();
        CandyShop candyShop = new CandyShop();
        Shop toyShop = new Shop();
        MagicSchool magicSchool = new MagicSchool();
        Playground playground = new Playground();
        Enclosure reindeerEnclosure = new Enclosure(true);
        Enclosure wolfEnclosure = new Enclosure(true);

        workshop.open();
        postOffice.open();
        chaletZom.open();
        chaletFem.open();
        candyShop.open();
        toyShop.open();
        magicSchool.open();
        playground.open();

        village.addBuilding(storage, "Réserve");
        village.addBuilding(workshop, "Atelier");
        village.addBuilding(postOffice, "Bureau de Poste");
        village.addBuilding(chaletZom, "Chalet Hommes");
        village.addBuilding(chaletFem, "Chalet Femmes");
        village.addBuilding(candyShop, "Confiserie");
        village.addBuilding(toyShop, "Boutique de Jouets");
        village.addBuilding(magicSchool, "École de Magie");
        village.addBuilding(playground, "Aire de Jeux");
        village.addBuilding(reindeerEnclosure, "Enclos des Rennes");
        village.addBuilding(wolfEnclosure, "Enclos des Loups");

        workshop.welcome(new Elf("Alix", Gender.FEMALE, 30, 10, 10, 5, false));
        workshop.welcome(new Elf("Balthazar", Gender.MALE, 45, 15, 15, 5, false));
        workshop.welcome(new ChristmasFairy("Clochette", Gender.FEMALE, 120, 5, 10, 5, false));
        postOffice.welcome(new PostmanElf("Facto", Gender.MALE, 35, 10, 15, 5, false));
        toyShop.welcome(new VisitingChild("Léo", Gender.MALE, 8, 10, 5, 5, false));
        reindeerEnclosure.welcome(new Reindeer("Rudolph", Gender.MALE, 6, 10, 10, 10, false));
        wolfEnclosure.welcome(new Werewolf("Fenrir", Gender.MALE, 40, 15, 10, 10, false));
        playground.welcome(new Snowman("Olaf", Gender.OTHER, 3, 0, 5, 5, false));
        magicSchool.welcome(new NorthSpirit("Boréal", Gender.OTHER, 300, 5, 5, 10, false));

        SmartAutoStrategy strategy = new SmartAutoStrategy();
        Santa santa = village.getSanta();
        for (int turn = 1; turn <= village.getMaxTurns() && !village.isGameOver(); turn++) {
            for (int action = 0; action < 3; action++) {
                SantaCommand cmd = strategy.chooseNextAction(village, santa);
                if (cmd != null) {
                    assertTrue(cmd.execute());
                }
            }
            village.updateWerewolfColony(turn);
            village.runRandomEvents();
        }
        assertTrue(village.isVictory(), "Final magic: " + village.calculateTotalMagic());
    }
}
