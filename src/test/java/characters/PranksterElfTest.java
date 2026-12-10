package characters;

import buildings.types.Workshop;
import buildings.types.CandyShop;
import org.junit.jupiter.api.Test;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.Reindeer;
import characters.humanoids.PostmanElf;
import characters.humanoids.Prank;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;

import static org.junit.jupiter.api.Assertions.*;

class PranksterElfTest {

    @Test
    void lutinEstNormalParDefautEtChangeEtatEtSonEnDevenantFarceur() {
        Elf lutin = new Elf("Farceur", Gender.MALE, 45, 0, 0, 20, false);

        assertFalse(lutin.isPrankster());
        assertEquals("J'adore travailler pour le Pere Noël !", lutin.emitSound());

        lutin.becomePrankster();
        assertTrue(lutin.isPrankster());
        assertEquals("Niark niark niark, je suis malicieux...", lutin.emitSound());

        lutin.becomeNormal();
        assertFalse(lutin.isPrankster());
        assertEquals("J'adore travailler pour le Pere Noël !", lutin.emitSound());
    }

    @Test
    void faireUneFarceLeveIllegalStateExceptionSiLutinNestPasFarceur() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        Elf lutin = new Elf("Lutin", Gender.OTHER, 30, 0, 0, 20, false);
        lutin.moveTo(confiserie);

        assertThrows(IllegalStateException.class, () -> lutin.playPrank(Prank.GOOGLY_EYES));

        lutin.becomePrankster();
        assertDoesNotThrow(() -> lutin.playPrank(Prank.GOOGLY_EYES));

        lutin.becomeNormal();
        assertThrows(IllegalStateException.class, () -> lutin.playPrank(Prank.GOOGLY_EYES));
    }

    @Test
    void faireUneFarceALExterieurNeModifieAucunPersonnage() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();

        Elf lutinExterieur = new Elf("LutinExterieur", Gender.MALE, 30, 0, 0, 20, false);
        ChristmasFairy feeDansBatiment = new ChristmasFairy("Fee", Gender.FEMALE, 80, 0, 0, 40, false);
        Reindeer renneExterieur = new Reindeer("Renne", Gender.OTHER, 6, 0, 0, 35, false);

        feeDansBatiment.moveTo(confiserie);
        lutinExterieur.becomePrankster();

        assertDoesNotThrow(() -> lutinExterieur.playPrank(Prank.ZIPLINE));
        assertEquals(20, lutinExterieur.getMagic());
        assertEquals(40, feeDansBatiment.getMagic());
        assertEquals(35, renneExterieur.getMagic());
    }

    @Test
    void faireUneFarceAugmenteMagieDesAutresHumanoidesEtBaisseCelleDesCreaturesDuMemeBatiment() {
        CandyShop confiserie = new CandyShop();
        CandyShop autreConfiserie = new CandyShop();
        confiserie.open();
        autreConfiserie.open();

        Elf prankster = new Elf("Farceur", Gender.MALE, 40, 0, 0, 30, false);
        Elf autreLutin = new Elf("AutreLutin", Gender.FEMALE, 35, 0, 0, 20, false);
        PostmanElf elfe = new PostmanElf("Elfe", Gender.OTHER, 50, 0, 0, 10, false);
        Reindeer renne = new Reindeer("Renne", Gender.MALE, 7, 0, 0, 40, false);
        Werewolf lycan = new Werewolf("Lycan", Gender.MALE, 60, 0, 0, 25, false);
        ChristmasFairy feeAilleurs = new ChristmasFairy("FeeAilleurs", Gender.FEMALE, 90, 0, 0, 50, false);
        Reindeer renneExterieur = new Reindeer("RenneExterieur", Gender.FEMALE, 5, 0, 0, 50, false);

        prankster.moveTo(confiserie);
        autreLutin.moveTo(confiserie);
        elfe.moveTo(confiserie);
        renne.moveTo(confiserie);
        lycan.moveTo(confiserie);
        feeAilleurs.moveTo(autreConfiserie);

        prankster.becomePrankster();
        prankster.playPrank(Prank.TOILET_PAPER_ROLL); // niveau = 15

        assertEquals(30, prankster.getMagic());
        assertEquals(35, autreLutin.getMagic());
        assertEquals(25, elfe.getMagic());
        assertEquals(25, renne.getMagic());
        assertEquals(10, lycan.getMagic());
        assertEquals(50, feeAilleurs.getMagic());
        assertEquals(50, renneExterieur.getMagic());
    }

    @Test
    void faireUneFarceBorneLaMagieEntreZeroEtCent() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();

        Elf prankster = new Elf("Farceur", Gender.OTHER, 40, 0, 0, 50, false);
        ChristmasFairy feeQuasiMax = new ChristmasFairy("Fee", Gender.FEMALE, 100, 0, 0, 92, false);
        Reindeer renneQuasiZero = new Reindeer("Renne", Gender.MALE, 8, 0, 0, 5, false);

        prankster.moveTo(confiserie);
        feeQuasiMax.moveTo(confiserie);
        renneQuasiZero.moveTo(confiserie);

        prankster.becomePrankster();
        prankster.playPrank(Prank.ZIPLINE); // niveau = 20

        assertEquals(50, prankster.getMagic());
        assertEquals(100, feeQuasiMax.getMagic());
        assertEquals(0, renneQuasiZero.getMagic());
    }

    @Test
    void faireUneFarceAvecFarceNulleDansUnBatimentLeveIllegalArgumentException() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();

        Elf prankster = new Elf("Farceur", Gender.OTHER, 40, 0, 0, 50, false);
        prankster.moveTo(confiserie);
        prankster.becomePrankster();

        assertThrows(IllegalArgumentException.class, () -> prankster.playPrank(null));
    }

    @Test
    void faireUneFarceEnReposLeveIllegalStateException(){
        Elf lutin = new Elf("Farceur", Gender.MALE, 45, 0, 0, 20, false);
        lutin.becomePrankster();
        lutin.rest();

        assertThrows(IllegalStateException.class, () -> lutin.playPrank(Prank.TOILET_PAPER_ROLL));
    }

    @Test
    void faireUneFarceEnLieuDeTravailNAugmentePasLaMagieDesHumanoides() {
        Elf lutin = new Elf("Farceur", Gender.MALE, 45, 0, 0, 20, false);
        lutin.becomePrankster();
        ChristmasFairy fee = new ChristmasFairy("Fee", Gender.FEMALE, 80, 0, 0, 10, false);

        Workshop atelier = new Workshop();
        atelier.open();
        assertTrue(atelier.welcome(lutin));
        assertTrue(atelier.welcome(fee));

        int magieAvantFarce = fee.getMagic();
        lutin.playPrank(Prank.MAGIC_MILK);

        assertEquals(magieAvantFarce, fee.getMagic());
    }

    @Test
    void farceExposeLesNiveauxAttendus() {
        assertEquals(8, Prank.MAGIC_MILK.getLevel());
        assertEquals(10, Prank.SOCK_SOUP.getLevel());
        assertEquals(15, Prank.TOILET_PAPER_ROLL.getLevel());
        assertEquals(5, Prank.GOOGLY_EYES.getLevel());
        assertEquals(20, Prank.ZIPLINE.getLevel());
    }

    @Test
    void faireUneFarceRendLeLutinBruyant() {
        Elf lutin = new Elf("Fripouille", Gender.MALE, 30, 5, 5, 20, false);
        assertEquals(NoiseLevel.QUIET, lutin.getNoiseLevel());

        lutin.becomePrankster();
        lutin.playPrank(Prank.MAGIC_MILK);

        assertEquals(NoiseLevel.NOISY, lutin.getNoiseLevel());
    }
}
