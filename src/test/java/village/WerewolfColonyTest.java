package village;

import buildings.types.Chalet;
import buildings.types.Enclosure;
import org.junit.jupiter.api.Test;
import characters.Gender;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.werewolves.Pack;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class WerewolfColonyTest {

    @Test
    void foundPackIfReadyRequiresAdultMaleAndFemaleSolitairesAndNoExistingPack() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Enclosure enclos = new Enclosure(true);
        village.addBuilding(enclos, "Enclos Nord");

        assertNull(village.foundPackIfReady(null));
        assertNull(village.foundPackIfReady(enclos));

        // Only males -> no pack founded
        Werewolf male = new Werewolf("Fenrir", Gender.MALE, 30, 0, 0, 10, false, 80, 0.2);
        assertTrue(enclos.welcome(male));
        assertNull(village.foundPackIfReady(enclos));

        // Young female -> still no adult female, so no pack founded
        Werewolf youngFemale = new Werewolf("PupF", Gender.FEMALE, 5, 0, 0, 10, false, 20, 0.2);
        assertTrue(enclos.welcome(youngFemale));
        assertNull(village.foundPackIfReady(enclos));

        // Adult female joins -> pack is founded
        Werewolf female = new Werewolf("Luna", Gender.FEMALE, 28, 0, 0, 10, false, 75, 0.2);
        assertTrue(enclos.welcome(female));

        Pack founded = village.foundPackIfReady(enclos);
        assertNotNull(founded);
        assertSame(founded, enclos.getPack());
        assertNotNull(founded.getAlphaCouple());
        assertEquals(3, founded.getMembers().size());

        // Calling again when a pack is already attached returns null
        assertNull(village.foundPackIfReady(enclos));
    }

    @Test
    void updateLycanthropeColonyRunsFullLifecycleAcrossMultipleTurns() {
        Village village = new Village("Pôle Nord", 5000, 200, 5000, 0);
        Enclosure enclos = new Enclosure(true);
        Chalet chalet = new Chalet();
        chalet.open();
        village.addBuilding(enclos, "Enclos Nord");
        village.addBuilding(chalet, "Chalet");

        Werewolf male = new Werewolf("Fenrir", Gender.MALE, 30, 0, 0, 10, false, 80, 0.5);
        Werewolf female = new Werewolf("Luna", Gender.FEMALE, 28, 0, 0, 10, false, 75, 0.5);
        Werewolf weak = new Werewolf("Omega", Gender.MALE, 25, 0, 0, 10, false, 10, 0.2);
        enclos.welcome(male);
        enclos.welcome(female);
        enclos.welcome(weak);

        village.updateWerewolfColony(3);
        assertNotNull(enclos.getPack());
        assertTrue(village.hasLivingWerewolves());

        for (int turn = 4; turn <= 12; turn++) {
            int currentTurn = turn;
            assertDoesNotThrow(() -> village.updateWerewolfColony(currentTurn));
        }
    }

    @Test
    void displayAllPacksHandlesEmptyAndPopulatedVillage() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Enclosure enclos = new Enclosure(true);
        village.addBuilding(enclos, "Enclos Nord");

        String emptyOut = captureOutput(village::displayAllPacks);
        assertTrue(emptyOut.contains("Aucune meute"));

        Werewolf male = new Werewolf("Fenrir", Gender.MALE, 30, 0, 0, 10, false, 80, 0.2);
        Werewolf female = new Werewolf("Luna", Gender.FEMALE, 28, 0, 0, 10, false, 75, 0.2);
        enclos.welcome(male);
        enclos.welcome(female);
        village.foundPackIfReady(enclos);

        String populatedOut = captureOutput(village::displayAllPacks);
        assertTrue(populatedOut.contains("Meute Enclos Nord"));
        assertTrue(populatedOut.contains("Fenrir"));
        assertTrue(populatedOut.contains("Luna"));
    }

    @Test
    void simulationStopsEarlyWhenAllLycanthropesDisappearDuringTurn() {
        Village village = new Village("Pôle Nord", 5000, 200, 5000, -1, 5);

        Enclosure enclos = new Enclosure(true);
        village.addBuilding(enclos, "Enclos Nord");

        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 30, 0, 0, 10, false);
        enclos.welcome(wolf);
        assertTrue(village.hasLivingWerewolves());

        // Custom menu that transforms the only lycanthrope on turn 1
        SantaMenu menu = new SantaMenu(new Scanner("0\n0\n0\n0\n0\n"), 1) {
            @Override
            public void playTurn(Village v) {
                wolf.transformIntoHuman();
            }
        };

        String out = captureOutput(() -> village.startSimulation(menu));
        assertFalse(village.hasLivingWerewolves());
        assertTrue(out.contains("Plus aucun lycanthrope"), "Actual output:\n" + out);
    }

    private String captureOutput(Runnable action) {
        PrintStream previous = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            action.run();
        } finally {
            System.setOut(previous);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }
}
