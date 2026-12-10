package village;

import buildings.Cleanliness;
import buildings.types.CandyShop;
import buildings.types.Chalet;
import buildings.types.Workshop;
import characters.Gender;
import characters.humanoids.Elf;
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
}
