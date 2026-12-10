package village;

import batiments.types.Chalet;
import batiments.types.Enclos;
import org.junit.jupiter.api.Test;
import personnages.Sexe;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.lycanthropes.Pack;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class LycanthropeColonyTest {

    @Test
    void foundPackIfReadyRequiresAdultMaleAndFemaleSolitairesAndNoExistingPack() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Enclos enclos = new Enclos(true);
        village.addBuilding(enclos, "Enclos Nord");

        assertNull(village.foundPackIfReady(null));
        assertNull(village.foundPackIfReady(enclos));

        // Only males -> no pack founded
        Lycanthrope male = new Lycanthrope("Fenrir", Sexe.HOMME, 30, 0, 0, 10, false, 80, 0.2);
        assertTrue(enclos.accueillir(male));
        assertNull(village.foundPackIfReady(enclos));

        // Young female -> still no adult female, so no pack founded
        Lycanthrope youngFemale = new Lycanthrope("PupF", Sexe.FEMME, 5, 0, 0, 10, false, 20, 0.2);
        assertTrue(enclos.accueillir(youngFemale));
        assertNull(village.foundPackIfReady(enclos));

        // Adult female joins -> pack is founded
        Lycanthrope female = new Lycanthrope("Luna", Sexe.FEMME, 28, 0, 0, 10, false, 75, 0.2);
        assertTrue(enclos.accueillir(female));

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
        Enclos enclos = new Enclos(true);
        Chalet chalet = new Chalet();
        chalet.ouvrir();
        village.addBuilding(enclos, "Enclos Nord");
        village.addBuilding(chalet, "Chalet");

        Lycanthrope male = new Lycanthrope("Fenrir", Sexe.HOMME, 30, 0, 0, 10, false, 80, 0.5);
        Lycanthrope female = new Lycanthrope("Luna", Sexe.FEMME, 28, 0, 0, 10, false, 75, 0.5);
        Lycanthrope weak = new Lycanthrope("Omega", Sexe.HOMME, 25, 0, 0, 10, false, 10, 0.2);
        enclos.accueillir(male);
        enclos.accueillir(female);
        enclos.accueillir(weak);

        village.updateLycanthropeColony(3);
        assertNotNull(enclos.getPack());
        assertTrue(village.hasLivingLycanthropes());

        for (int turn = 4; turn <= 12; turn++) {
            int currentTurn = turn;
            assertDoesNotThrow(() -> village.updateLycanthropeColony(currentTurn));
        }
    }

    @Test
    void displayAllPacksHandlesEmptyAndPopulatedVillage() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Enclos enclos = new Enclos(true);
        village.addBuilding(enclos, "Enclos Nord");

        String emptyOut = captureOutput(village::displayAllPacks);
        assertTrue(emptyOut.contains("Aucune meute"));

        Lycanthrope male = new Lycanthrope("Fenrir", Sexe.HOMME, 30, 0, 0, 10, false, 80, 0.2);
        Lycanthrope female = new Lycanthrope("Luna", Sexe.FEMME, 28, 0, 0, 10, false, 75, 0.2);
        enclos.accueillir(male);
        enclos.accueillir(female);
        village.foundPackIfReady(enclos);

        String populatedOut = captureOutput(village::displayAllPacks);
        assertTrue(populatedOut.contains("Meute Enclos Nord"));
        assertTrue(populatedOut.contains("Fenrir"));
        assertTrue(populatedOut.contains("Luna"));
    }

    @Test
    void simulationStopsEarlyWhenAllLycanthropesDisappearDuringTurn() {
        Village village = new Village("Pôle Nord", 5000, 200, 5000, -1, 5);

        Enclos enclos = new Enclos(true);
        village.addBuilding(enclos, "Enclos Nord");

        Lycanthrope wolf = new Lycanthrope("Fenrir", Sexe.HOMME, 30, 0, 0, 10, false);
        enclos.accueillir(wolf);
        assertTrue(village.hasLivingLycanthropes());

        // Custom menu that transforms the only lycanthrope on turn 1
        MenuPereNoel menu = new MenuPereNoel(new Scanner("0\n0\n0\n0\n0\n"), 1) {
            @Override
            public void playTurn(Village v) {
                wolf.transformIntoHuman();
            }
        };

        String out = captureOutput(() -> village.startSimulation(menu));
        assertFalse(village.hasLivingLycanthropes());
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
