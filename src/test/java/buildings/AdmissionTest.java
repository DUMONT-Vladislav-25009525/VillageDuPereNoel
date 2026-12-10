package buildings;

import buildings.types.*;
import org.junit.jupiter.api.Test;
import characters.*;
import characters.creatures.Snowman;
import characters.creatures.NorthSpirit;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.Reindeer;
import characters.humanoids.PostmanElf;
import characters.humanoids.VisitingChild;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdmissionTest {

    private static Elf personnageLutin(String name, Gender gender) {
        return new Elf(name, gender, 10, 0, 0, 0, false);
    }

    private static Reindeer renne(String name) {
        return new Reindeer(name, Gender.OTHER, 5, 0, 0, 0, false);
    }

    @Test
    void chaletAdmetMemeSexeHumanoidesSeulement() {
        Chalet chalet = new Chalet();
        chalet.open();

        assertTrue(chalet.welcome(personnageLutin("A", Gender.MALE)));
        assertFalse(chalet.welcome(personnageLutin("B", Gender.FEMALE)));
        assertFalse(chalet.welcome(renne("R")));
    }

    @Test
    void enclosAdmetMemeClasseCreaturesSeulement() {
        Enclosure enclos = new Enclosure();
        enclos.open();

        assertTrue(enclos.welcome(renne("R1")));
        assertTrue(enclos.welcome(renne("R2")));
        assertFalse(enclos.welcome(new Werewolf("L", Gender.MALE, 40, 0, 0, 0, false)));
        assertFalse(enclos.welcome(personnageLutin("H", Gender.MALE)));
    }

    @Test
    void bureauPosteAdmetElfesPostiersSeulement() {
        PostOffice bureau = new PostOffice();
        bureau.open();

        assertTrue(bureau.welcome(new PostmanElf("E", Gender.OTHER, 30, 0, 0, 0, false)));
        assertFalse(bureau.welcome(personnageLutin("L", Gender.OTHER)));
        assertFalse(bureau.welcome(renne("R")));
    }

    @Test
    void atelierAdmetLutinsEtFeesMaisPasLesCreaturesOuLesAutresHumanoides() {
        Workshop atelier = new Workshop();
        atelier.open();

        assertTrue(atelier.welcome(personnageLutin("L", Gender.OTHER)));
        assertTrue(atelier.welcome(new ChristmasFairy("F", Gender.OTHER, 30, 0, 0, 0, false)));
        assertFalse(atelier.welcome(renne("R")));
        assertFalse(atelier.welcome(new PostmanElf("E", Gender.OTHER, 30, 0, 0, 0, false)));
    }

    @Test
    void confiserieAdmetTousLesTypesDePersonnages() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        List<Npc> characters = List.of(
                personnageLutin("L", Gender.OTHER),
                new PostmanElf("E", Gender.OTHER, 30, 0, 0, 0, false),
                new ChristmasFairy("F", Gender.OTHER, 30, 0, 0, 0, false),
                new VisitingChild("V", Gender.OTHER, 8, 0, 0, 0, false),
                renne("R"),
                new Werewolf("Y", Gender.MALE, 40, 0, 0, 0, false),
                new Snowman("N", Gender.OTHER, 10, 0, 0, 0, false),
                new NorthSpirit("S", Gender.OTHER, 100, 0, 0, 0, false)
        );

        for (Npc personnage : characters) {
            assertTrue(confiserie.welcome(personnage), personnage.getClass().getSimpleName());
        }
    }

    @Test
    void ecoleDeMagieAdmetLesEtresFantastiquesSeulement() {
        MagicSchool ecole = new MagicSchool();
        ecole.open();

        assertTrue(ecole.welcome(personnageLutin("L", Gender.OTHER)));
        assertTrue(ecole.welcome(new ChristmasFairy("F", Gender.OTHER, 30, 0, 0, 0, false)));
        assertTrue(ecole.welcome(new Werewolf("Y", Gender.MALE, 40, 0, 0, 0, false)));
        assertTrue(ecole.welcome(new Snowman("N", Gender.OTHER, 10, 0, 0, 0, false)));
        assertTrue(ecole.welcome(new NorthSpirit("S", Gender.OTHER, 100, 0, 0, 0, false)));
        assertFalse(ecole.welcome(renne("R")));
        assertFalse(ecole.welcome(new PostmanElf("E", Gender.OTHER, 30, 0, 0, 0, false)));
    }

    @Test
    void boutiqueAdmetLesHumanoidesMaisPasLesCreatures() {
        Shop boutique = new Shop();
        boutique.open();

        assertTrue(boutique.welcome(personnageLutin("L", Gender.OTHER)));
        assertTrue(boutique.welcome(new VisitingChild("V", Gender.OTHER, 8, 0, 0, 0, false)));
        assertTrue(boutique.welcome(new ChristmasFairy("F", Gender.OTHER, 30, 0, 0, 0, false)));
        assertTrue(boutique.welcome(new PostmanElf("E", Gender.OTHER, 30, 0, 0, 0, false)));
        assertFalse(boutique.welcome(renne("R")));
        assertFalse(boutique.welcome(new Werewolf("Y", Gender.MALE, 40, 0, 0, 0, false)));
        assertFalse(boutique.welcome(new Snowman("N", Gender.OTHER, 10, 0, 0, 0, false)));
        assertFalse(boutique.welcome(new NorthSpirit("S", Gender.OTHER, 100, 0, 0, 0, false)));
    }

    @Test
    void aireDeJeuxEstOuverteEtAdmetLesDivertissablesEtLesEtresFantastiques() {
        Playground aire = new Playground();

        assertTrue(aire.isOpen());
        assertTrue(aire.welcome(new VisitingChild("E", Gender.OTHER, 8, 0, 0, 0, false)));
        assertTrue(aire.welcome(new ChristmasFairy("F", Gender.OTHER, 30, 0, 0, 0, false)));
        assertFalse(aire.welcome(renne("R")));
    }

    @Test
    void aireDeJeuxSeDegradePlusViteQuUnBatimentOrdinaire() {
        Playground aire = new Playground();
        Building ordinaire = new Chalet();
        ordinaire.open();

        assertTrue(aire.welcome(new VisitingChild("E1", Gender.OTHER, 8, 0, 0, 0, false)));
        assertTrue(ordinaire.welcome(personnageLutin("L", Gender.OTHER)));
        assertEquals(Cleanliness.FAIR, aire.getCleanliness());
        assertEquals(Cleanliness.GOOD, ordinaire.getCleanliness());
    }

    @Test
    void lesBatimentsSontFermesParDefautSaufMentionContraire() {
        assertFalse(new Workshop().isOpen());
        assertFalse(new Shop().isOpen());
        assertFalse(new PostOffice().isOpen());
        assertFalse(new Chalet().isOpen());
        assertFalse(new CandyShop().isOpen());
        assertFalse(new MagicSchool().isOpen());
        assertFalse(new Enclosure().isOpen());
        assertTrue(new Enclosure(true).isOpen());
        assertTrue(new Playground().isOpen());

        assertFalse(SantaHouse.getInstance().isOpen());
        assertFalse(ClockTower.getInstance().isOpen());
        assertFalse(new Storage().isOpen());
    }

    @Test
    void maisonEtTourSontUniquesEtNePeuventAccueillirPersonne() {
        SantaHouse maison = SantaHouse.getInstance();
        ClockTower tour = ClockTower.getInstance();

        assertSame(maison, SantaHouse.getInstance());
        assertSame(tour, ClockTower.getInstance());
        assertEquals(0, maison.getCapacity());
        assertEquals(0, tour.getCapacity());

        maison.open();
        tour.open();
        assertFalse(maison.welcome(personnageLutin("L", Gender.OTHER)));
        assertFalse(tour.welcome(personnageLutin("T", Gender.OTHER)));
        assertTrue(maison.getCharacters().isEmpty());
        assertTrue(tour.getCharacters().isEmpty());

        Enclosure enclosOuvert = new Enclosure(true);
        assertTrue(enclosOuvert.welcome(renne("R")));
    }

    @Test
    void reserveNeSeDegradePas() {
        Storage reserve = new Storage();

        reserve.degradeCleanliness();
        reserve.dirty();
        assertEquals(Cleanliness.GOOD, reserve.getCleanliness());
        assertTrue(reserve.isStorage());
    }

    @Test
    void reserveNePeutAccueillirAucunPersonnage() {
        Storage reserve = new Storage();
        reserve.open();

        assertFalse(reserve.welcome(personnageLutin("L", Gender.OTHER)));
        assertTrue(reserve.getCharacters().isEmpty());
    }

}
