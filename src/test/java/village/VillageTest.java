package village;

import buildings.types.Workshop;
import buildings.types.Shop;
import buildings.types.CandyShop;
import buildings.types.MagicSchool;
import buildings.types.Enclosure;
import org.junit.jupiter.api.Test;
import characters.Gender;
import characters.creatures.Snowman;
import characters.creatures.werewolves.AlphaCouple;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.werewolves.Pack;
import characters.creatures.werewolves.Rank;
import characters.humanoids.VisitingChild;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;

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
        Enclosure enclosure = new Enclosure(true);
        village.addBuilding(enclosure);

        Pack pack = new Pack("North");
        Werewolf male = new Werewolf("Alpha", Gender.MALE, 30, 0, 0, 50, false, 80, 0.0);
        Werewolf female = new Werewolf("Female", Gender.FEMALE, 30, 0, 0, 50, false, 70, 0.0);
        pack.add(male);
        pack.add(female);
        pack.assignRank(male, Rank.ALPHA);
        AlphaCouple couple = AlphaCouple.form(male);
        male.setStrength(10);
        female.setStrength(11);

        assertTrue(enclosure.welcome(male));
        assertTrue(enclosure.welcome(female));
        List<Werewolf> members = new ArrayList<>();
        for (int index = 0; index < 13; index++) {
            Werewolf member = new Werewolf(
                    "Member " + index, Gender.MALE, 0, 0, 0, 50, false, 20 + index, 0.0);
            pack.add(member);
            pack.assignRank(member, Rank.BETA);
            assertTrue(enclosure.welcome(member));
            members.add(member);
        }
        pack.assignRank(members.get(5), Rank.OMEGA);
        pack.assignRank(members.get(6), Rank.OMEGA);
        members.get(5).setStrength(80);
        members.get(6).setStrength(30);

        int initialPackSize = pack.getMembers().size();
        int initialVillageCount = village.getCharacterCount();
        List<Werewolf> initialMembers = new ArrayList<>(pack.getMembers());
        village.startSimulation(new SantaMenu(new Scanner("0\n0\n0\n"), 1));

        List<Werewolf> newborns = pack.getMembers().stream()
                .filter(member -> !initialMembers.contains(member))
                .toList();
        int newbornCount = newborns.size();
        assertTrue(newbornCount >= 1 && newbornCount <= 7);
        assertTrue(newborns.stream().allMatch(member -> member.getName().contains(" ")));
        assertEquals(initialVillageCount, village.getCharacterCount());
        assertEquals(initialPackSize, pack.getMembers().size());
        assertEquals(enclosure.getCapacity(), enclosure.getCharacterCount());
        assertTrue(pack.getMembers().stream().allMatch(member -> member.getLocation() == enclosure));
        assertSame(pack, male.getPack());
        assertSame(pack, female.getPack());
        assertSame(enclosure, male.getLocation());
        assertSame(enclosure, female.getLocation());
        assertSame(couple, pack.getAlphaCouple());
        List<Werewolf> expectedRemovalOrder = new ArrayList<>();
        expectedRemovalOrder.add(members.get(6));
        expectedRemovalOrder.add(members.get(5));
        for (int index = 0; index < members.size(); index++) {
            if (index != 5 && index != 6) {
                expectedRemovalOrder.add(members.get(index));
            }
        }
        for (int index = 0; index < expectedRemovalOrder.size(); index++) {
            Werewolf member = expectedRemovalOrder.get(index);
            if (index < newbornCount) {
                assertNull(member.getPack());
                assertNull(member.getLocation());
            } else {
                assertSame(pack, member.getPack());
            }
        }
    }

    @Test
    void separatedAlphaCoupleDoesNotReproduce() {
        Village village = new Village("North Pole", 5000, 100, 10000, 0, 3);
        Enclosure maleEnclosure = new Enclosure(true);
        Enclosure femaleEnclosure = new Enclosure(true);
        assertTrue(village.addBuilding(maleEnclosure));
        assertTrue(village.addBuilding(femaleEnclosure));

        Pack pack = new Pack("North");
        Werewolf male = new Werewolf("Alpha", Gender.MALE, 30, 0, 0, 50, false, 80, 0.0);
        Werewolf female = new Werewolf("Female", Gender.FEMALE, 30, 0, 0, 50, false, 70, 0.0);
        pack.add(male);
        pack.add(female);
        pack.assignRank(male, Rank.ALPHA);
        AlphaCouple couple = AlphaCouple.form(male);
        assertTrue(maleEnclosure.welcome(male));
        assertTrue(femaleEnclosure.welcome(female));

        village.startSimulation(new SantaMenu(new Scanner("0\n0\n0\n"), 1));

        assertSame(couple, pack.getAlphaCouple());
        assertEquals(2, pack.getMembers().size());
        assertEquals(maleEnclosure, male.getLocation());
        assertEquals(femaleEnclosure, female.getLocation());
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
        Workshop workshop = new Workshop();
        Shop shop = new Shop();

        assertTrue(village.addBuilding(workshop));
        assertFalse(village.addBuilding(workshop));
        assertFalse(village.addBuilding(null));

        assertFalse(village.addBuilding(shop));
        assertEquals(1, village.getBuildings().size());
    }

    @Test
    void calculateTotalMagicDoublesForEnfantVisiteur() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        CandyShop candyShop = new CandyShop();
        candyShop.open();
        village.addBuilding(candyShop);

        VisitingChild child = new VisitingChild("Léo", Gender.MALE, 8, 0, 0, 12, false);
        ChristmasFairy fairy = new ChristmasFairy("Clochette", Gender.FEMALE, 30, 0, 0, 10, false);
        candyShop.welcome(child);
        candyShop.welcome(fairy);

        int expected = child.getMagic() * 2 + fairy.getMagic();
        assertEquals(2, village.getCharacterCount());
        assertEquals(expected, village.calculateTotalMagic());
    }

    @Test
    void detectsVictoryAndDefeatFromThresholds() {
        Village village = new Village("Pôle Nord", 5000, 200, 50, 5);
        Workshop workshop = new Workshop();
        workshop.open();
        village.addBuilding(workshop);

        Elf lutin = new Elf("Alix", Gender.FEMALE, 25, 0, 0, 10, false);
        workshop.welcome(lutin);

        lutin.setMagic(20);
        assertFalse(village.isVictory());
        assertFalse(village.isDefeat());
        assertFalse(village.isGameOver());

        lutin.setMagic(50);
        assertTrue(village.isVictory());
        assertTrue(village.isGameOver());

        lutin.setMagic(5);
        assertTrue(village.isDefeat());
        assertTrue(village.isGameOver());
    }

    @Test
    void startSimulationStopsAtMaxTurns() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0, 1);
        Workshop workshop = new Workshop();
        workshop.open();
        village.addBuilding(workshop);

        Elf lutin = new Elf("Alix", Gender.FEMALE, 25, 0, 0, 20, false);
        workshop.welcome(lutin);

        SantaMenu menu = new SantaMenu(new Scanner("0\n"), 2);
        assertDoesNotThrow(() -> village.startSimulation(menu));
    }

    @Test
    void addBuildingWithCustomNameUsesDisplayNameAndFallsBackToClassName() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Enclosure wolfEnclosure = new Enclosure(true);
        Enclosure plainEnclosure = new Enclosure(true);
        Workshop workshop = new Workshop();

        assertTrue(village.addBuilding(wolfEnclosure, "Enclos des Loups"));
        assertTrue(village.addBuilding(plainEnclosure, "   "));
        assertTrue(village.addBuilding(workshop));

        assertEquals("Enclos des Loups", village.getBuildingName(wolfEnclosure));
        assertEquals("Enclosure", village.getBuildingName(plainEnclosure));
        assertEquals("Workshop", village.getBuildingName(workshop));
        assertEquals("", village.getBuildingName(null));
    }

    @Test
    void runRandomEventsHandlesGrimEncounterAndAlerts() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        CandyShop candyShop = new CandyShop();
        candyShop.open();
        candyShop.dirty();
        candyShop.dirty();
        MagicSchool magicSchool = new MagicSchool();
        magicSchool.open();

        village.addBuilding(candyShop, "Confiserie");
        village.addBuilding(magicSchool, "École de Magie");

        Elf lutin = new Elf("Alix", Gender.FEMALE, 25, 10, 10, 20, false);
        Werewolf wolf = new Werewolf("Fenrir", Gender.MALE, 45, 10, 10, 10, false);
        candyShop.welcome(lutin);
        candyShop.welcome(wolf);

        Snowman snowman = new Snowman("Olaf", Gender.OTHER, 3, 0, 5, 5, false);
        while (snowman.getFreshness() > 35) {
            snowman.decreaseFreshness();
        }
        magicSchool.welcome(snowman);

        assertDoesNotThrow(() -> {
            for (int i = 0; i < 5; i++) {
                village.runRandomEvents();
            }
        });
    }
}
