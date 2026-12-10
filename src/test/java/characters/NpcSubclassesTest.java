package characters;

import buildings.types.MagicSchool;
import buildings.types.Enclosure;
import org.junit.jupiter.api.Test;
import characters.creatures.Snowman;
import characters.creatures.NorthSpirit;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.Reindeer;
import characters.humanoids.PostmanElf;
import characters.humanoids.VisitingChild;
import characters.humanoids.Prank;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;

import static org.junit.jupiter.api.Assertions.*;

class NpcSubclassesTest {

    @Test
    void lutinEmetSonEtExecuteSesActionsAvecBornageEtVerificationRepos() {
        Elf lutin = new Elf("L", Gender.MALE, 50, 0, 0, 0, false);

        assertEquals("J'adore travailler pour le Pere Noël !", lutin.emitSound());

        lutin.entertain();
        assertEquals(5, lutin.getMagic());
        assertEquals(15, lutin.getHunger());
        assertEquals(5, lutin.getFatigue());

        lutin.actAsFantasticBeing();
        assertEquals(20, lutin.getMagic());
        assertEquals(25, lutin.getHunger());
        assertEquals(15, lutin.getFatigue());

        lutin.work();
        assertEquals(28, lutin.getMagic());
        assertEquals(31, lutin.getHunger());
        assertEquals(31, lutin.getFatigue());

        lutin.rest();
        assertThrows(IllegalStateException.class, lutin::entertain);
        assertThrows(IllegalStateException.class, lutin::actAsFantasticBeing);
        assertThrows(IllegalStateException.class, lutin::work);
    }

    @Test
    void feeDeNoelEmetSonEtExecuteSesActions() {
        ChristmasFairy fee = new ChristmasFairy("F", Gender.FEMALE, 120, 80, 80, 90, false);

        assertEquals("Noël c'est vraiment magique !", fee.emitSound());

        fee.actAsFantasticBeing();
        assertEquals(100, fee.getMagic());
        assertEquals(90, fee.getHunger());
        assertEquals(90, fee.getFatigue());
        assertTrue(fee.isAlive());

        ChristmasFairy feeEpuisement = new ChristmasFairy("F3", Gender.FEMALE, 120, 95, 98, 90, false);
        assertDoesNotThrow(feeEpuisement::actAsFantasticBeing);
        assertEquals(100, feeEpuisement.getMagic());
        assertEquals(100, feeEpuisement.getHunger());
        assertEquals(98, feeEpuisement.getFatigue());
        assertFalse(feeEpuisement.isAlive());

        ChristmasFairy fee2 = new ChristmasFairy("F2", Gender.FEMALE, 120, 0, 0, 0, false);
        fee2.work();
        assertEquals(5, fee2.getMagic());
        assertEquals(2, fee2.getHunger());
        assertEquals(4, fee2.getFatigue());

        fee2.rest();
        assertThrows(IllegalStateException.class, fee2::actAsFantasticBeing);
        assertThrows(IllegalStateException.class, fee2::work);
    }

    @Test
    void elfePostierEmetSonEtTravaille() {
        PostmanElf elfe = new PostmanElf("E", Gender.OTHER, 30, 0, 0, 0, false);

        assertEquals("Je suis le postier. Mon courrier est précieux", elfe.emitSound());

        elfe.work();
        assertEquals(5, elfe.getMagic());
        assertEquals(15, elfe.getFatigue());
        assertEquals(5, elfe.getHunger());

        elfe.rest();
        assertThrows(IllegalStateException.class, elfe::work);
    }

    @Test
    void enfantVisiteurEmetSonEtSeDivertit() {
        VisitingChild enfant = new VisitingChild("V", Gender.OTHER, 8, 0, 0, 0, false);

        assertEquals("J'adore Noël et les cadeaux !", enfant.emitSound());

        enfant.entertain();
        assertEquals(40, enfant.getMagic());
        assertEquals(20, enfant.getHunger());
        assertEquals(4, enfant.getFatigue());

        enfant.rest();
        assertThrows(IllegalStateException.class, enfant::entertain);
    }

    @Test
    void creaturesEmettentLeurSonEtRespectentRepos() {
        Snowman bonhomme = new Snowman("B", Gender.OTHER, 5, 0, 0, 0, false);
        assertEquals("Est-ce qu'il fait vraiment froid?", bonhomme.emitSound());
        bonhomme.actAsFantasticBeing();
        assertEquals(20, bonhomme.getMagic());
        assertEquals(1, bonhomme.getFatigue());
        assertEquals(1, bonhomme.getHunger());
        bonhomme.rest();
        assertThrows(IllegalStateException.class, bonhomme::actAsFantasticBeing);

        NorthSpirit esprit = new NorthSpirit("S", Gender.OTHER, 500, 0, 0, 0, false);
        assertEquals("C'est le noooooooooooooooord.", esprit.emitSound());
        esprit.actAsFantasticBeing();
        assertEquals(40, esprit.getMagic());
        assertEquals(15, esprit.getHunger());
        assertEquals(3, esprit.getFatigue());
        esprit.rest();
        assertThrows(IllegalStateException.class, esprit::actAsFantasticBeing);

        Werewolf lycan = new Werewolf("Y", Gender.MALE, 40, 0, 0, 0, false);
        assertEquals("Awooo! Je fais le loup très méchant.", lycan.emitSound());
        lycan.actAsFantasticBeing();
        assertEquals(20, lycan.getMagic());
        assertEquals(30, lycan.getHunger());
        assertEquals(8, lycan.getFatigue());
        lycan.rest();
        assertThrows(IllegalStateException.class, lycan::actAsFantasticBeing);

        Reindeer renne = new Reindeer("R", Gender.FEMALE, 6, 0, 0, 0, false);
        assertEquals("Je suis un renne, ça pousse fort ici.", renne.emitSound());
    }

    @Test
    void nourritureExposeNomValeurNutritiveEtToString() {
        assertEquals("Biscuits", Food.COOKIES.getName());
        assertEquals(25, Food.COOKIES.getNutritionalValue());
        assertTrue(Food.COOKIES.toString().contains("Biscuits"));
        assertTrue(Food.COOKIES.toString().contains("25"));
    }

    @Test
    void sousClassesDecedeesRejettentLeursActions() {
        Elf lutin = new Elf("L", Gender.MALE, 50, 0, 0, 0, false);
        lutin.becomePrankster();
        lutin.die();

        ChristmasFairy fee = new ChristmasFairy("F", Gender.FEMALE, 120, 0, 0, 0, false);
        fee.die();

        PostmanElf elfe = new PostmanElf("E", Gender.OTHER, 30, 0, 0, 0, false);
        elfe.die();

        VisitingChild enfant = new VisitingChild("V", Gender.OTHER, 8, 0, 0, 0, false);
        enfant.die();

        Snowman bonhomme = new Snowman("B", Gender.OTHER, 5, 0, 0, 0, false);
        bonhomme.die();

        NorthSpirit esprit = new NorthSpirit("S", Gender.OTHER, 500, 0, 0, 0, false);
        esprit.die();

        Werewolf lycan = new Werewolf("Y", Gender.MALE, 40, 0, 0, 0, false);
        lycan.die();

        Reindeer renne = new Reindeer("R", Gender.FEMALE, 6, 0, 0, 0, false);
        renne.die();

        assertAll(
                () -> assertThrows(IllegalStateException.class, lutin::emitSound),
                () -> assertThrows(IllegalStateException.class, lutin::entertain),
                () -> assertThrows(IllegalStateException.class, lutin::actAsFantasticBeing),
                () -> assertThrows(IllegalStateException.class, lutin::work),
                () -> assertThrows(IllegalStateException.class, () -> lutin.playPrank(Prank.MAGIC_MILK)),
                () -> assertThrows(IllegalStateException.class, fee::emitSound),
                () -> assertThrows(IllegalStateException.class, fee::actAsFantasticBeing),
                () -> assertThrows(IllegalStateException.class, fee::work),
                () -> assertThrows(IllegalStateException.class, elfe::emitSound),
                () -> assertThrows(IllegalStateException.class, elfe::work),
                () -> assertThrows(IllegalStateException.class, enfant::emitSound),
                () -> assertThrows(IllegalStateException.class, enfant::entertain),
                () -> assertThrows(IllegalStateException.class, bonhomme::emitSound),
                () -> assertThrows(IllegalStateException.class, bonhomme::actAsFantasticBeing),
                () -> assertThrows(IllegalStateException.class, bonhomme::rest),
                () -> assertThrows(IllegalStateException.class, bonhomme::startActivity),
                () -> assertThrows(IllegalStateException.class, bonhomme::increaseFreshness),
                () -> assertThrows(IllegalStateException.class, bonhomme::decreaseFreshness),
                () -> assertThrows(IllegalStateException.class, esprit::emitSound),
                () -> assertThrows(IllegalStateException.class, esprit::actAsFantasticBeing),
                () -> assertThrows(IllegalStateException.class, lycan::emitSound),
                () -> assertThrows(IllegalStateException.class, lycan::actAsFantasticBeing),
                () -> assertThrows(IllegalStateException.class, renne::emitSound)
        );
    }

    @Test
    void bonhommeDeNeigeFondCompletementEnInterieurParActionSansException() {
        MagicSchool ecole = new MagicSchool();
        ecole.open();
        Snowman bonhomme = new Snowman("Olaf", Gender.OTHER, 5, 0, 0, 0, false);

        assertEquals(10, bonhomme.getFreshness());
        assertFalse(bonhomme.isIndoors());

        bonhomme.moveTo(ecole);
        assertTrue(bonhomme.isIndoors());
        assertSame(ecole, bonhomme.getLocation());
        assertTrue(ecole.getCharacters().contains(bonhomme));
        assertEquals(10, bonhomme.getFreshness());

        for (int attendue = 9; attendue >= 1; attendue--) {
            assertDoesNotThrow(bonhomme::actAsFantasticBeing);
            assertEquals(attendue, bonhomme.getFreshness());
            assertTrue(bonhomme.isAlive());
            assertTrue(bonhomme.isIndoors());
            assertSame(ecole, bonhomme.getLocation());
        }

        int faimAvantFonteFinale = bonhomme.getHunger();
        int fatigueAvantFonteFinale = bonhomme.getFatigue();
        int magieAvantFonteFinale = bonhomme.getMagic();

        assertDoesNotThrow(bonhomme::actAsFantasticBeing);

        assertEquals(0, bonhomme.getFreshness());
        assertFalse(bonhomme.isAlive());
        assertFalse(bonhomme.isIndoors());
        assertNull(bonhomme.getLocation());
        assertFalse(ecole.getCharacters().contains(bonhomme));
        assertEquals(faimAvantFonteFinale, bonhomme.getHunger());
        assertEquals(fatigueAvantFonteFinale, bonhomme.getFatigue());
        assertEquals(magieAvantFonteFinale, bonhomme.getMagic());

        assertThrows(IllegalStateException.class, bonhomme::actAsFantasticBeing);
        assertThrows(IllegalStateException.class, bonhomme::decreaseFreshness);
        assertThrows(IllegalStateException.class, bonhomme::increaseFreshness);
    }

    @Test
    void bonhommeDeNeigeFondCompletementEnInterieurParReposSansException() {
        Enclosure enclos = new Enclosure(true);
        Snowman bonhomme = new Snowman("Givré", Gender.OTHER, 5, 0, 20, 20, false);

        bonhomme.moveTo(enclos);
        assertTrue(bonhomme.isIndoors());
        assertSame(enclos, bonhomme.getLocation());
        assertEquals(10, bonhomme.getFreshness());

        for (int attendue = 9; attendue >= 1; attendue--) {
            assertDoesNotThrow(bonhomme::rest);
            assertEquals(attendue, bonhomme.getFreshness());
            assertTrue(bonhomme.isAlive());
            assertTrue(bonhomme.isResting());
            assertSame(enclos, bonhomme.getLocation());
        }

        assertDoesNotThrow(bonhomme::rest);

        assertEquals(0, bonhomme.getFreshness());
        assertFalse(bonhomme.isAlive());
        assertFalse(bonhomme.isIndoors());
        assertNull(bonhomme.getLocation());
        assertFalse(enclos.getCharacters().contains(bonhomme));

        assertThrows(IllegalStateException.class, bonhomme::rest);
        assertThrows(IllegalStateException.class, bonhomme::startActivity);
    }

    @Test
    void bonhommeDeNeigeRecupereSaFraicheurEnExterieurAvecPlafondADix() {
        MagicSchool ecole = new MagicSchool();
        ecole.open();
        Snowman bonhomme = new Snowman("Flocon", Gender.OTHER, 3, 0, 0, 0, false);

        bonhomme.moveTo(ecole);
        bonhomme.actAsFantasticBeing();
        bonhomme.actAsFantasticBeing();
        assertEquals(8, bonhomme.getFreshness());

        bonhomme.moveTo(null);
        assertFalse(bonhomme.isIndoors());

        bonhomme.actAsFantasticBeing();
        assertEquals(9, bonhomme.getFreshness());
        bonhomme.actAsFantasticBeing();
        assertEquals(10, bonhomme.getFreshness());
        bonhomme.actAsFantasticBeing();
        assertEquals(10, bonhomme.getFreshness());
    }

    @Test
    void actionsDesSousClassesTuentSansExceptionQuandFaimOuFatigueAtteintCent() {
        Elf lutinFatigue = new Elf("LF", Gender.MALE, 30, 0, 90, 10, false);
        assertDoesNotThrow(lutinFatigue::work);
        assertFalse(lutinFatigue.isAlive());
        assertEquals(100, lutinFatigue.getFatigue());
        assertThrows(IllegalStateException.class, lutinFatigue::work);

        PostmanElf elfe = new PostmanElf("EF", Gender.OTHER, 25, 95, 90, 10, false);
        assertDoesNotThrow(elfe::work);
        assertFalse(elfe.isAlive());
        assertEquals(100, elfe.getFatigue());
        assertThrows(IllegalStateException.class, elfe::work);

        VisitingChild enfant = new VisitingChild("EV", Gender.FEMALE, 8, 85, 0, 10, false);
        assertDoesNotThrow(enfant::entertain);
        assertFalse(enfant.isAlive());
        assertEquals(100, enfant.getHunger());
        assertThrows(IllegalStateException.class, enfant::entertain);

        Werewolf lycan = new Werewolf("LY", Gender.MALE, 40, 75, 10, 10, false);
        assertDoesNotThrow(lycan::actAsFantasticBeing);
        assertFalse(lycan.isAlive());
        assertEquals(100, lycan.getHunger());
        assertThrows(IllegalStateException.class, lycan::actAsFantasticBeing);

        Snowman bonhomme = new Snowman("BN", Gender.OTHER, 5, 99, 99, 10, false);
        assertDoesNotThrow(bonhomme::actAsFantasticBeing);
        assertFalse(bonhomme.isAlive());
        assertEquals(100, bonhomme.getFatigue());
        assertThrows(IllegalStateException.class, bonhomme::actAsFantasticBeing);
    }
}
