package characters;

import buildings.types.Shop;
import buildings.types.PostOffice;
import buildings.types.CandyShop;
import org.junit.jupiter.api.Test;
import characters.humanoids.Elf;

import static org.junit.jupiter.api.Assertions.*;

class NpcTest {

    private static Npc creerPersonnage(int age, int faim, int fatigue, int magie, boolean resting) {
        return new Elf("LutinTest", Gender.OTHER, age, faim, fatigue, magie, resting);
    }

    @Test
    void constructeurEtSettersBornentLAgeEtLesIndicateurs() {
        Npc p = creerPersonnage(-5, -10, 150, 42, false);

        assertEquals("LutinTest", p.getName());
        assertEquals(Gender.OTHER, p.getGender());
        assertEquals(0, p.getAge());
        assertEquals(0, p.getHunger());
        assertEquals(100, p.getFatigue());
        assertEquals(42, p.getMagic());
        assertFalse(p.isResting());
        assertFalse(p.isAlive());
        assertNull(p.getLocation());

        p.setName("AutreNom");
        p.setGender(Gender.FEMALE);
        p.setAge(120);
        p.setHunger(120);
        p.setFatigue(-1);
        p.setMagic(101);

        assertEquals("AutreNom", p.getName());
        assertEquals(Gender.FEMALE, p.getGender());
        assertEquals(120, p.getAge());
        assertEquals(100, p.getHunger());
        assertEquals(0, p.getFatigue());
        assertEquals(100, p.getMagic());
        assertFalse(p.isAlive());
    }

    @Test
    void setAgeAccepteZeroEtBorneLesValeursNegativesAZero() {
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        p.setAge(0);
        assertEquals(0, p.getAge());

        p.setAge(-42);
        assertEquals(0, p.getAge());

        p.setAge(25);
        assertEquals(25, p.getAge());
    }

    @Test
    void indicateursRestentBornesEntreZeroEtCentLorsDesVariations() {
        Npc pFaim = creerPersonnage(10, 90, 5, 95, false);
        pFaim.increaseHunger(0);
        assertEquals(90, pFaim.getHunger());
        assertTrue(pFaim.isAlive());
        pFaim.increaseHunger(50);
        assertEquals(100, pFaim.getHunger());
        assertFalse(pFaim.isAlive());

        Npc pFatigue = creerPersonnage(10, 5, 5, 95, false);
        pFatigue.increaseFatigue(0);
        assertEquals(5, pFatigue.getFatigue());
        assertTrue(pFatigue.isAlive());
        pFatigue.increaseFatigue(120);
        assertEquals(100, pFatigue.getFatigue());
        assertFalse(pFatigue.isAlive());

        Npc p = creerPersonnage(10, 10, 80, 95, false);
        p.decreaseFatigue(0);
        assertEquals(80, p.getFatigue());
        p.decreaseFatigue(150);
        assertEquals(0, p.getFatigue());

        p.increaseMagic(20);
        assertEquals(100, p.getMagic());
        p.decreaseMagic(0);
        assertEquals(100, p.getMagic());
        p.decreaseMagic(200);
        assertEquals(0, p.getMagic());
        assertTrue(p.isAlive());
    }

    @Test
    void variationsNegativesLeventIllegalArgumentException() {
        Npc p = creerPersonnage(10, 20, 20, 20, false);

        assertThrows(IllegalArgumentException.class, () -> p.increaseHunger(-1));
        assertThrows(IllegalArgumentException.class, () -> p.increaseFatigue(-1));
        assertThrows(IllegalArgumentException.class, () -> p.decreaseFatigue(-1));
        assertThrows(IllegalArgumentException.class, () -> p.increaseMagic(-1));
        assertThrows(IllegalArgumentException.class, () -> p.decreaseMagic(-1));
    }

    @Test
    void seReposerMetEnReposEtDiminueFatigueEtMagieAvecBornageAZero() {
        Npc p = creerPersonnage(10, 10, 25, 12, false);

        p.rest();
        assertTrue(p.isResting());
        assertEquals(15, p.getFatigue());
        assertEquals(8, p.getMagic());

        Npc presqueAZero = creerPersonnage(10, 10, 3, 2, false);
        presqueAZero.rest();
        assertTrue(presqueAZero.isResting());
        assertEquals(0, presqueAZero.getFatigue());
        assertEquals(0, presqueAZero.getMagic());
    }

    @Test
    void verifierNonReposEtSeMettreEnActiviteGerentLEtatDeRepos() {
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        assertDoesNotThrow(p::checkNotResting);

        p.rest();
        assertThrows(IllegalStateException.class, p::checkNotResting);

        p.startActivity();
        assertFalse(p.isResting());
        assertDoesNotThrow(p::checkNotResting);
    }

    @Test
    void seRestaurerDiminueLaFaimEtBorneAZero() {
        Npc p = creerPersonnage(10, 30, 0, 0, false);

        p.eat(Food.MARSHMALLOWS);
        assertEquals(20, p.getHunger());

        p.eat(Food.OATMEAL);
        assertEquals(0, p.getHunger());
    }

    @Test
    void seRestaurerLeveDesExceptionsSiEnReposOuNourritureNulle() {
        Npc p = creerPersonnage(10, 30, 0, 0, false);

        assertThrows(IllegalArgumentException.class, () -> p.eat(null));

        p.rest();
        assertThrows(IllegalStateException.class, () -> p.eat(Food.COOKIES));
        assertThrows(IllegalStateException.class, () -> p.eat(null));
    }

    @Test
    void seDeplacerDepuisExterieurVersBatimentOuvertEtAdmissibleMetAJourLocalisation() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        p.moveTo(confiserie);

        assertSame(confiserie, p.getLocation());
        assertTrue(confiserie.getCharacters().contains(p));
    }

    @Test
    void seDeplacerDepuisExterieurVersBatimentFermeGardeLocalisationNull() {
        CandyShop confiserieFermee = new CandyShop();
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        p.moveTo(confiserieFermee);

        assertNull(p.getLocation());
        assertFalse(confiserieFermee.getCharacters().contains(p));
    }

    @Test
    void seDeplacerDepuisExterieurVersBatimentRefusantLePersonnageGardeLocalisationNull() {
        PostOffice bureauPoste = new PostOffice();
        bureauPoste.open();
        Npc lutin = creerPersonnage(10, 0, 0, 0, false);

        lutin.moveTo(bureauPoste);

        assertNull(lutin.getLocation());
        assertFalse(bureauPoste.getCharacters().contains(lutin));
    }

    @Test
    void seDeplacerEntreDeuxBatimentsOuvertsTransfereLePersonnage() {
        CandyShop origine = new CandyShop();
        CandyShop destination = new CandyShop();
        origine.open();
        destination.open();
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        p.moveTo(origine);
        assertSame(origine, p.getLocation());

        p.moveTo(destination);

        assertSame(destination, p.getLocation());
        assertFalse(origine.getCharacters().contains(p));
        assertTrue(destination.getCharacters().contains(p));
    }

    @Test
    void seDeplacerVersBatimentRefusantDepuisUnBatimentConserveAncienneLocalisation() {
        CandyShop origine = new CandyShop();
        CandyShop destinationFermee = new CandyShop();
        origine.open();
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        p.moveTo(origine);
        assertSame(origine, p.getLocation());

        p.moveTo(destinationFermee);

        assertSame(origine, p.getLocation());
        assertTrue(origine.getCharacters().contains(p));
        assertFalse(destinationFermee.getCharacters().contains(p));
    }

    @Test
    void seDeplacerVersNullDepuisUnBatimentFaitQuitterLeBatiment() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        p.moveTo(confiserie);
        assertSame(confiserie, p.getLocation());
        assertTrue(confiserie.getCharacters().contains(p));

        p.moveTo(null);

        assertNull(p.getLocation());
        assertFalse(confiserie.getCharacters().contains(p));
        assertEquals(0, confiserie.getCharacterCount());
    }

    @Test
    void seDeplacerVersNullDepuisExterieurLaisseLocalisationNull() {
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        assertDoesNotThrow(() -> p.moveTo(null));
        assertNull(p.getLocation());
    }

    @Test
    void seDeplacerVersLeMemeBatimentConserveUneUniquePresenceEtNeReexecutePasLesActivites() {
        Shop boutique = new Shop();
        boutique.open();
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        p.moveTo(boutique);
        int faimApresEntree = p.getHunger();
        int fatigueApresEntree = p.getFatigue();
        int magieApresEntree = p.getMagic();

        p.moveTo(boutique);

        assertSame(boutique, p.getLocation());
        assertEquals(1, boutique.getCharacterCount());
        assertEquals(faimApresEntree, p.getHunger());
        assertEquals(fatigueApresEntree, p.getFatigue());
        assertEquals(magieApresEntree, p.getMagic());
    }

    @Test
    void seDeplacerDepuisUnBatimentVersBatimentInadmissibleConserveAncienneLocalisation() {
        CandyShop origine = new CandyShop();
        PostOffice bureauPoste = new PostOffice();
        origine.open();
        bureauPoste.open();
        Npc lutin = creerPersonnage(10, 0, 0, 0, false);

        lutin.moveTo(origine);
        assertSame(origine, lutin.getLocation());

        lutin.moveTo(bureauPoste);

        assertSame(origine, lutin.getLocation());
        assertTrue(origine.getCharacters().contains(lutin));
        assertFalse(bureauPoste.getCharacters().contains(lutin));
    }

    @Test
    void seDeplacerVersBatimentPleinRefuseEntreeEtConserveAncienneLocalisation() {
        CandyShop origine = new CandyShop();
        Shop boutiquePleine = new Shop();
        origine.open();
        boutiquePleine.open();

        for (int i = 0; i < boutiquePleine.getCapacity(); i++) {
            creerPersonnage(10 + i, 0, 0, 0, false).moveTo(boutiquePleine);
        }

        Npc depuisExterieur = creerPersonnage(15, 0, 0, 0, false);
        depuisExterieur.moveTo(boutiquePleine);
        assertNull(depuisExterieur.getLocation());
        assertFalse(boutiquePleine.getCharacters().contains(depuisExterieur));

        Npc depuisOrigine = creerPersonnage(20, 0, 0, 0, false);
        depuisOrigine.moveTo(origine);
        assertSame(origine, depuisOrigine.getLocation());

        depuisOrigine.moveTo(boutiquePleine);

        assertSame(origine, depuisOrigine.getLocation());
        assertTrue(origine.getCharacters().contains(depuisOrigine));
        assertFalse(boutiquePleine.getCharacters().contains(depuisOrigine));
    }

    @Test
    void toStringContientLesInformationsDuPersonnage() {
        Npc p = creerPersonnage(12, 15, 25, 35, true);

        String texte = p.toString();

        assertTrue(texte.contains("Elf"));
        assertTrue(texte.contains("nom='LutinTest'"));
        assertTrue(texte.contains("sexe=OTHER"));
        assertTrue(texte.contains("age=12"));
        assertTrue(texte.contains("indicateurFaim=15"));
        assertTrue(texte.contains("indicateurFatigue=25"));
        assertTrue(texte.contains("indicateurMagie=35"));
        assertTrue(texte.contains("enRepos=true"));
    }

    @Test
    void isEnVieEtMourirSansBatimentMettentAJourEtatDeVie() {
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        assertTrue(p.isAlive());
        assertDoesNotThrow(p::checkAlive);

        p.die();

        assertFalse(p.isAlive());
        assertNull(p.getLocation());
        IllegalStateException exception = assertThrows(IllegalStateException.class, p::checkAlive);
        assertEquals("Est décédé.", exception.getMessage());

        assertDoesNotThrow(p::die);
        assertFalse(p.isAlive());
    }

    @Test
    void mourirFaitSortirLePersonnageDuBatiment() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        Npc p = creerPersonnage(10, 0, 0, 0, false);

        p.moveTo(confiserie);
        assertSame(confiserie, p.getLocation());
        assertTrue(confiserie.getCharacters().contains(p));
        assertEquals(1, confiserie.getCharacterCount());

        p.die();

        assertFalse(p.isAlive());
        assertNull(p.getLocation());
        assertFalse(confiserie.getCharacters().contains(p));
        assertEquals(0, confiserie.getCharacterCount());
    }

    @Test
    void personnageDecedeRejetteToutesLesActions() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        Npc p = creerPersonnage(10, 20, 30, 40, false);

        p.die();

        assertAll(
                () -> assertThrows(IllegalStateException.class, p::checkAlive),
                () -> assertThrows(IllegalStateException.class, p::checkNotResting),
                () -> assertThrows(IllegalStateException.class, p::emitSound),
                () -> assertThrows(IllegalStateException.class, () -> p.moveTo(confiserie)),
                () -> assertThrows(IllegalStateException.class, () -> p.moveTo(null)),
                () -> assertThrows(IllegalStateException.class, () -> p.increaseHunger(5)),
                () -> assertThrows(IllegalStateException.class, () -> p.eat(Food.COOKIES)),
                () -> assertThrows(IllegalStateException.class, p::rest),
                () -> assertThrows(IllegalStateException.class, p::startActivity),
                () -> assertThrows(IllegalStateException.class, () -> p.increaseFatigue(5)),
                () -> assertThrows(IllegalStateException.class, () -> p.decreaseFatigue(5)),
                () -> assertThrows(IllegalStateException.class, () -> p.increaseMagic(5)),
                () -> assertThrows(IllegalStateException.class, () -> p.decreaseMagic(5))
        );

        assertFalse(confiserie.getCharacters().contains(p));
        assertEquals(20, p.getHunger());
        assertEquals(30, p.getFatigue());
        assertEquals(40, p.getMagic());
    }

    @Test
    void constructeurAvecFaimOuFatigueACentTueLePersonnage() {
        Npc mortDeFaim = creerPersonnage(10, 100, 0, 20, false);
        Npc mortDeFatigue = creerPersonnage(10, 0, 100, 20, false);
        Npc vivantLimite = creerPersonnage(10, 99, 99, 20, false);

        assertFalse(mortDeFaim.isAlive());
        assertEquals(100, mortDeFaim.getHunger());
        assertEquals(NoiseLevel.QUIET, mortDeFaim.getNoiseLevel());

        assertFalse(mortDeFatigue.isAlive());
        assertEquals(100, mortDeFatigue.getFatigue());
        assertEquals(NoiseLevel.QUIET, mortDeFatigue.getNoiseLevel());

        assertTrue(vivantLimite.isAlive());
    }

    @Test
    void atteindreCentDeFaimTueLePersonnageEtLeFaitQuitterSonBatiment() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        Npc p = creerPersonnage(10, 0, 0, 20, false);
        p.moveTo(confiserie);
        p.setHunger(90);
        p.beNoisy();

        p.increaseHunger(9);
        assertTrue(p.isAlive());
        assertEquals(99, p.getHunger());
        assertSame(confiserie, p.getLocation());

        p.increaseHunger(1);
        assertFalse(p.isAlive());
        assertEquals(100, p.getHunger());
        assertNull(p.getLocation());
        assertFalse(confiserie.getCharacters().contains(p));
        assertEquals(NoiseLevel.QUIET, p.getNoiseLevel());
        assertThrows(IllegalStateException.class, () -> p.increaseHunger(1));
    }

    @Test
    void atteindreCentDeFatigueTueLePersonnageEtLeFaitQuitterSonBatiment() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        Npc p = creerPersonnage(10, 0, 90, 20, false);
        p.moveTo(confiserie);
        p.beNoisy();

        p.increaseFatigue(9);
        assertTrue(p.isAlive());
        assertEquals(99, p.getFatigue());
        assertSame(confiserie, p.getLocation());

        p.increaseFatigue(1);
        assertFalse(p.isAlive());
        assertEquals(100, p.getFatigue());
        assertNull(p.getLocation());
        assertFalse(confiserie.getCharacters().contains(p));
        assertEquals(NoiseLevel.QUIET, p.getNoiseLevel());
        assertThrows(IllegalStateException.class, () -> p.increaseFatigue(1));
    }

    @Test
    void setIndicateurFaimEtFatigueACentTuentLePersonnage() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();

        Npc pFaim = creerPersonnage(10, 10, 10, 20, false);
        pFaim.moveTo(confiserie);
        pFaim.setHunger(100);
        assertFalse(pFaim.isAlive());
        assertNull(pFaim.getLocation());
        assertFalse(confiserie.getCharacters().contains(pFaim));

        Npc pFatigue = creerPersonnage(10, 10, 10, 20, false);
        pFatigue.moveTo(confiserie);
        pFatigue.setFatigue(100);
        assertFalse(pFatigue.isAlive());
        assertNull(pFatigue.getLocation());
        assertFalse(confiserie.getCharacters().contains(pFatigue));
    }
}
