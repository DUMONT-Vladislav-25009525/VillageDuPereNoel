package village;

import batiments.types.Atelier;
import batiments.types.Boutique;
import batiments.types.Confiserie;
import batiments.types.EcoleMagie;
import batiments.types.Enclos;
import org.junit.jupiter.api.Test;
import personnages.Sexe;
import personnages.creatures.BonhommeDeNeige;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class VillageTest {

    @Test
    void constructorRejectsInvalidParameters() {
        assertThrows(IllegalArgumentException.class, () -> new Village("", 1000, 50, 100, 0));
        assertThrows(IllegalArgumentException.class, () -> new Village("Village", 0, 50, 100, 0));
        assertThrows(IllegalArgumentException.class, () -> new Village("Village", 1000, 0, 100, 0));
        assertThrows(IllegalArgumentException.class, () -> new Village("Village", 1000, 50, 100, 100));
        assertThrows(IllegalArgumentException.class, () -> new Village("Village", 1000, 50, 100, 0, 0));
    }

    @Test
    void addBuildingRespectsLimitsAndDuplicates() {
        Village village = new Village("Pôle Nord", 160, 22, 200, 0);
        Atelier workshop = new Atelier();
        Boutique shop = new Boutique();

        assertTrue(village.addBuilding(workshop));
        assertFalse(village.addBuilding(workshop));
        assertFalse(village.addBuilding(null));

        assertFalse(village.addBuilding(shop));
        assertEquals(1, village.getBuildings().size());
    }

    @Test
    void calculateTotalMagicDoublesForEnfantVisiteur() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Confiserie candyShop = new Confiserie();
        candyShop.ouvrir();
        village.addBuilding(candyShop);

        EnfantVisiteur child = new EnfantVisiteur("Léo", Sexe.HOMME, 8, 0, 0, 12, false);
        FeeDeNoel fairy = new FeeDeNoel("Clochette", Sexe.FEMME, 30, 0, 0, 10, false);
        candyShop.accueillir(child);
        candyShop.accueillir(fairy);

        int expected = child.getIndicateurMagie() * 2 + fairy.getIndicateurMagie();
        assertEquals(2, village.getCharacterCount());
        assertEquals(expected, village.calculateTotalMagic());
    }

    @Test
    void detectsVictoryAndDefeatFromThresholds() {
        Village village = new Village("Pôle Nord", 5000, 200, 50, 5);
        Atelier workshop = new Atelier();
        workshop.ouvrir();
        village.addBuilding(workshop);

        Lutin lutin = new Lutin("Alix", Sexe.FEMME, 25, 0, 0, 10, false);
        workshop.accueillir(lutin);

        lutin.setIndicateurMagie(20);
        assertFalse(village.isVictory());
        assertFalse(village.isDefeat());
        assertFalse(village.isGameOver());

        lutin.setIndicateurMagie(50);
        assertTrue(village.isVictory());
        assertTrue(village.isGameOver());

        lutin.setIndicateurMagie(5);
        assertTrue(village.isDefeat());
        assertTrue(village.isGameOver());
    }

    @Test
    void startSimulationStopsAtMaxTurns() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0, 1);
        Atelier workshop = new Atelier();
        workshop.ouvrir();
        village.addBuilding(workshop);

        Lutin lutin = new Lutin("Alix", Sexe.FEMME, 25, 0, 0, 20, false);
        workshop.accueillir(lutin);

        MenuPereNoel menu = new MenuPereNoel(new Scanner("0\n"), 2);
        assertDoesNotThrow(() -> village.startSimulation(menu));
    }

    @Test
    void addBuildingWithCustomNameUsesDisplayNameAndFallsBackToClassName() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Enclos wolfEnclosure = new Enclos(true);
        Enclos plainEnclosure = new Enclos(true);
        Atelier workshop = new Atelier();

        assertTrue(village.addBuilding(wolfEnclosure, "Enclos des Loups"));
        assertTrue(village.addBuilding(plainEnclosure, "   "));
        assertTrue(village.addBuilding(workshop));

        assertEquals("Enclos des Loups", village.getBuildingName(wolfEnclosure));
        assertEquals("Enclos", village.getBuildingName(plainEnclosure));
        assertEquals("Atelier", village.getBuildingName(workshop));
        assertEquals("", village.getBuildingName(null));
    }

    @Test
    void runRandomEventsHandlesGrimEncounterAndAlerts() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Confiserie candyShop = new Confiserie();
        candyShop.ouvrir();
        candyShop.salir();
        candyShop.salir();
        EcoleMagie magicSchool = new EcoleMagie();
        magicSchool.ouvrir();

        village.addBuilding(candyShop, "Confiserie");
        village.addBuilding(magicSchool, "École de Magie");

        Lutin lutin = new Lutin("Alix", Sexe.FEMME, 25, 10, 10, 20, false);
        Lycanthrope wolf = new Lycanthrope("Fenrir", Sexe.HOMME, 45, 10, 10, 10, false);
        candyShop.accueillir(lutin);
        candyShop.accueillir(wolf);

        BonhommeDeNeige snowman = new BonhommeDeNeige("Olaf", Sexe.AUTRE, 3, 0, 5, 5, false);
        while (snowman.getFraicheur() > 35) {
            snowman.baisserFraicheur();
        }
        magicSchool.accueillir(snowman);

        assertDoesNotThrow(() -> {
            for (int i = 0; i < 5; i++) {
                village.runRandomEvents();
            }
        });
    }
}
