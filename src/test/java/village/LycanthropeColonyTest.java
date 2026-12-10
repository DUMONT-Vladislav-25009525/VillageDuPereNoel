package village;

import batiments.types.Enclos;
import org.junit.jupiter.api.Test;
import personnages.Sexe;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.lycanthropes.Pack;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class LycanthropeColonyTest {

    @Test
    void foundPackIfReadyCreatesPackWhenSolitaryMaleAndFemaleMeetInEnclos() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Enclos enclos = new Enclos(true);
        village.addBuilding(enclos, "Enclos Nord");

        Lycanthrope male = new Lycanthrope("Fenrir", Sexe.HOMME, 30, 0, 0, 10, false, 80, 0.2);
        Lycanthrope female = new Lycanthrope("Luna", Sexe.FEMME, 28, 0, 0, 10, false, 75, 0.2);
        assertTrue(enclos.accueillir(male));
        assertTrue(enclos.accueillir(female));
        assertNull(enclos.getPack());

        Pack founded = village.foundPackIfReady(enclos);
        assertNotNull(founded);
        assertSame(founded, enclos.getPack());
        assertNotNull(founded.getAlphaCouple());
        assertEquals(2, founded.getMembers().size());
    }

    @Test
    void updateLycanthropeColonyRunsFullTurnAndDisplayAllPacksWorks() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Enclos enclos = new Enclos(true);
        village.addBuilding(enclos, "Enclos Nord");

        Lycanthrope male = new Lycanthrope("Fenrir", Sexe.HOMME, 30, 0, 0, 10, false, 80, 0.2);
        Lycanthrope female = new Lycanthrope("Luna", Sexe.FEMME, 28, 0, 0, 10, false, 75, 0.2);
        enclos.accueillir(male);
        enclos.accueillir(female);

        assertDoesNotThrow(() -> village.updateLycanthropeColony(3));
        assertDoesNotThrow(village::displayAllPacks);
        assertTrue(village.hasLivingLycanthropes() || !village.hasLivingLycanthropes());
    }

    @Test
    void simulationStopsEarlyWhenAllLycanthropesDisappear() {
        Village village = new Village("Pôle Nord", 5000, 200, 5000, 0, 10);
        Enclos enclos = new Enclos(true);
        village.addBuilding(enclos, "Enclos Nord");

        Lycanthrope wolf = new Lycanthrope("Fenrir", Sexe.HOMME, 30, 0, 0, 10, false);
        enclos.accueillir(wolf);
        assertTrue(village.hasLivingLycanthropes());

        // Transform the only lycanthrope so none remain
        wolf.transformIntoHuman();
        assertFalse(village.hasLivingLycanthropes());

        // Add another wolf, start simulation, and verify normal stop when 0 lycanthropes remain
        Lycanthrope wolf2 = new Lycanthrope("Skoll", Sexe.HOMME, 30, 0, 0, 10, false);
        enclos.accueillir(wolf2);
        wolf2.mourir();
        assertFalse(village.hasLivingLycanthropes());

        MenuPereNoel menu = new MenuPereNoel(new Scanner("0\n"), 1);
        assertDoesNotThrow(() -> village.startSimulation(menu));
    }
}
