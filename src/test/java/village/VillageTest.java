package village;

import batiments.types.Atelier;
import batiments.types.Boutique;
import batiments.types.Confiserie;
import batiments.types.EcoleMagie;
import batiments.types.Enclos;
import org.junit.jupiter.api.Test;
import personnages.Sexe;
import personnages.creatures.BonhommeDeNeige;
import personnages.creatures.lycanthropes.AlphaCouple;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.lycanthropes.Pack;
import personnages.creatures.lycanthropes.Rank;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class VillageTest {

    @Test
    void matingSeasonLastsThreeTurnsPerYear() {
        assertFalse(Village.isMatingSeason(2));
        assertTrue(Village.isMatingSeason(3));
        assertTrue(Village.isMatingSeason(4));
        assertTrue(Village.isMatingSeason(5));
        assertFalse(Village.isMatingSeason(6));
        assertTrue(Village.isMatingSeason(15));
    }

    @Test
    void matingSeasonStartsOncePerYear() {
        assertTrue(Village.isMatingSeasonStart(3));
        assertFalse(Village.isMatingSeasonStart(4));
        assertFalse(Village.isMatingSeasonStart(5));
        assertTrue(Village.isMatingSeasonStart(15));
        assertFalse(Village.isMatingSeasonStart(16));
    }

    @Test
    void weakestPackMembersBecomeSolitaryToMakeRoomForTheSeasonalLitter() {
        Village village = new Village("North Pole", 5000, 100, 10000, 0, 3);
        Enclos enclosure = new Enclos(true);
        village.addBuilding(enclosure);

        Pack pack = new Pack("North");
        Lycanthrope male = new Lycanthrope("Alpha", Sexe.HOMME, 30, 0, 0, 50, false, 80, 0.0);
        Lycanthrope female = new Lycanthrope("Female", Sexe.FEMME, 30, 0, 0, 50, false, 70, 0.0);
        pack.add(male);
        pack.add(female);
        pack.assignRank(male, Rank.ALPHA);
        AlphaCouple couple = AlphaCouple.form(male);
        male.setStrength(10);
        female.setStrength(11);

        assertTrue(enclosure.accueillir(male));
        assertTrue(enclosure.accueillir(female));
        List<Lycanthrope> members = new ArrayList<>();
        for (int index = 0; index < 13; index++) {
            Lycanthrope member = new Lycanthrope(
                    "Member " + index, Sexe.HOMME, 0, 0, 0, 50, false, 20 + index, 0.0);
            pack.add(member);
            pack.assignRank(member, Rank.BETA);
            assertTrue(enclosure.accueillir(member));
            members.add(member);
        }
        pack.assignRank(members.get(5), Rank.OMEGA);
        pack.assignRank(members.get(6), Rank.OMEGA);
        members.get(5).setStrength(80);
        members.get(6).setStrength(30);

        int initialPackSize = pack.getMembers().size();
        int initialVillageCount = village.getCharacterCount();
        List<Lycanthrope> initialMembers = new ArrayList<>(pack.getMembers());
        village.startSimulation(new MenuPereNoel(new Scanner("0\n0\n0\n"), 1));

        List<Lycanthrope> newborns = pack.getMembers().stream()
                .filter(member -> !initialMembers.contains(member))
                .toList();
        int newbornCount = newborns.size();
        assertTrue(newbornCount >= 1 && newbornCount <= 7);
        assertTrue(newborns.stream().allMatch(member -> member.getNom().contains(" ")));
        assertEquals(initialVillageCount, village.getCharacterCount());
        assertEquals(initialPackSize, pack.getMembers().size());
        assertEquals(enclosure.getCapaciteAccueil(), enclosure.getNbPersonnages());
        assertTrue(pack.getMembers().stream().allMatch(member -> member.getLocalisation() == enclosure));
        assertSame(pack, male.getPack());
        assertSame(pack, female.getPack());
        assertSame(enclosure, male.getLocalisation());
        assertSame(enclosure, female.getLocalisation());
        assertSame(couple, pack.getAlphaCouple());
        List<Lycanthrope> expectedRemovalOrder = new ArrayList<>();
        expectedRemovalOrder.add(members.get(6));
        expectedRemovalOrder.add(members.get(5));
        for (int index = 0; index < members.size(); index++) {
            if (index != 5 && index != 6) {
                expectedRemovalOrder.add(members.get(index));
            }
        }
        for (int index = 0; index < expectedRemovalOrder.size(); index++) {
            Lycanthrope member = expectedRemovalOrder.get(index);
            if (index < newbornCount) {
                assertNull(member.getPack());
                assertNull(member.getLocalisation());
            } else {
                assertSame(pack, member.getPack());
            }
        }
    }

    @Test
    void separatedAlphaCoupleDoesNotReproduce() {
        Village village = new Village("North Pole", 5000, 100, 10000, 0, 3);
        Enclos maleEnclosure = new Enclos(true);
        Enclos femaleEnclosure = new Enclos(true);
        assertTrue(village.addBuilding(maleEnclosure));
        assertTrue(village.addBuilding(femaleEnclosure));

        Pack pack = new Pack("North");
        Lycanthrope male = new Lycanthrope("Alpha", Sexe.HOMME, 30, 0, 0, 50, false, 80, 0.0);
        Lycanthrope female = new Lycanthrope("Female", Sexe.FEMME, 30, 0, 0, 50, false, 70, 0.0);
        pack.add(male);
        pack.add(female);
        pack.assignRank(male, Rank.ALPHA);
        AlphaCouple couple = AlphaCouple.form(male);
        assertTrue(maleEnclosure.accueillir(male));
        assertTrue(femaleEnclosure.accueillir(female));

        village.startSimulation(new MenuPereNoel(new Scanner("0\n0\n0\n"), 1));

        assertSame(couple, pack.getAlphaCouple());
        assertEquals(2, pack.getMembers().size());
        assertEquals(maleEnclosure, male.getLocalisation());
        assertEquals(femaleEnclosure, female.getLocalisation());
    }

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
