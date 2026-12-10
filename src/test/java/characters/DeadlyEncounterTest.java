package characters;

import buildings.types.CandyShop;
import org.junit.jupiter.api.Test;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.Reindeer;
import characters.humanoids.PostmanElf;
import characters.humanoids.VisitingChild;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class DeadlyEncounterTest {

    private static Random randomFixe(double valeur) {
        return new Random() {
            @Override
            public double nextDouble() {
                return valeur;
            }
        };
    }

    @Test
    void constructeurParDefautEstUtilisable() {
        DeadlyEncounter rencontre = new DeadlyEncounter();
        assertNotNull(rencontre);
    }

    @Test
    void seDeroulerValideLesPreconditions() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();

        Reindeer renne = new Reindeer("Renne", Gender.MALE, 8, 0, 0, 10, false);
        Elf lutin = new Elf("Lutin", Gender.FEMALE, 20, 0, 0, 10, false);
        DeadlyEncounter toujoursDevore = new DeadlyEncounter(randomFixe(0.0));

        assertThrows(IllegalArgumentException.class, () -> toujoursDevore.occur(null, renne));
        assertThrows(IllegalArgumentException.class, () -> toujoursDevore.occur(lutin, null));

        lutin.moveTo(confiserie);
        assertThrows(IllegalStateException.class, () -> toujoursDevore.occur(lutin, renne));

        renne.moveTo(confiserie);
        renne.rest();
        assertThrows(IllegalStateException.class, () -> toujoursDevore.occur(lutin, renne));
        assertTrue(lutin.isAlive());

        renne.startActivity();
        lutin.die();
        assertThrows(IllegalStateException.class, () -> toujoursDevore.occur(lutin, renne));

        Elf autre = new Elf("Autre", Gender.OTHER, 20, 0, 0, 10, false);
        autre.moveTo(confiserie);
        renne.die();
        assertThrows(IllegalStateException.class, () -> toujoursDevore.occur(autre, renne));
    }

    @Test
    void probabiliteDeBasePourCreatureNonLycanthropeEtHumanoideCalmeEveillé() {
        Reindeer renne = new Reindeer("Renne", Gender.OTHER, 6, 0, 0, 10, false);

        Elf survit = new Elf("Survie", Gender.MALE, 20, 0, 0, 10, false);
        new DeadlyEncounter(randomFixe(0.15)).occur(survit, renne);
        assertTrue(survit.isAlive());

        Elf meurt = new Elf("Mort", Gender.MALE, 20, 0, 0, 10, false);
        new DeadlyEncounter(randomFixe(0.1499)).occur(meurt, renne);
        assertFalse(meurt.isAlive());
    }

    @Test
    void probabiliteAugmenteSiHumanoideEstBruyant() {
        Reindeer renne = new Reindeer("Renne", Gender.OTHER, 6, 0, 0, 10, false);

        Elf survit = new Elf("Survie", Gender.MALE, 20, 0, 0, 10, false);
        survit.beNoisy();
        new DeadlyEncounter(randomFixe(0.25)).occur(survit, renne);
        assertTrue(survit.isAlive());

        Elf meurt = new Elf("Mort", Gender.MALE, 20, 0, 0, 10, false);
        meurt.beNoisy();
        new DeadlyEncounter(randomFixe(0.2499)).occur(meurt, renne);
        assertFalse(meurt.isAlive());
    }

    @Test
    void probabiliteAugmenteSiHumanoideEstEnReposSansCumulerLeBruit() {
        Reindeer renne = new Reindeer("Renne", Gender.OTHER, 6, 0, 0, 10, false);

        Elf survit = new Elf("Survie", Gender.MALE, 20, 0, 0, 10, true);
        survit.setNoiseLevel(NoiseLevel.NOISY);
        new DeadlyEncounter(randomFixe(0.50)).occur(survit, renne);
        assertTrue(survit.isAlive());

        Elf meurt = new Elf("Mort", Gender.MALE, 20, 0, 0, 10, true);
        new DeadlyEncounter(randomFixe(0.4999)).occur(meurt, renne);
        assertFalse(meurt.isAlive());
    }

    @Test
    void probabiliteCumuleBonusLycanthropeAvecCalmeBruitOuRepos() {
        Werewolf lycan = new Werewolf("Lycan", Gender.MALE, 40, 0, 0, 20, false);

        // Calme éveillé + Lycanthrope = 0.15 + 0.20 = 0.35
        Elf calmeSurvit = new Elf("CalmeSurvit", Gender.OTHER, 20, 0, 0, 10, false);
        new DeadlyEncounter(randomFixe(0.35)).occur(calmeSurvit, lycan);
        assertTrue(calmeSurvit.isAlive());

        Elf calmeMeurt = new Elf("CalmeMeurt", Gender.OTHER, 20, 0, 0, 10, false);
        new DeadlyEncounter(randomFixe(0.3499)).occur(calmeMeurt, lycan);
        assertFalse(calmeMeurt.isAlive());

        // Bruyant + Lycanthrope = 0.15 + 0.10 + 0.20 = 0.45
        Elf bruyantSurvit = new Elf("BruyantSurvit", Gender.OTHER, 20, 0, 0, 10, false);
        bruyantSurvit.beNoisy();
        new DeadlyEncounter(randomFixe(0.45)).occur(bruyantSurvit, lycan);
        assertTrue(bruyantSurvit.isAlive());

        Elf bruyantMeurt = new Elf("BruyantMeurt", Gender.OTHER, 20, 0, 0, 10, false);
        bruyantMeurt.beNoisy();
        new DeadlyEncounter(randomFixe(0.4499)).occur(bruyantMeurt, lycan);
        assertFalse(bruyantMeurt.isAlive());

        // En repos + Lycanthrope = 0.15 + 0.35 + 0.20 = 0.70
        Elf reposSurvit = new Elf("ReposSurvit", Gender.OTHER, 20, 0, 0, 10, true);
        new DeadlyEncounter(randomFixe(0.70)).occur(reposSurvit, lycan);
        assertTrue(reposSurvit.isAlive());

        Elf reposMeurt = new Elf("ReposMeurt", Gender.OTHER, 20, 0, 0, 10, true);
        new DeadlyEncounter(randomFixe(0.6999)).occur(reposMeurt, lycan);
        assertFalse(reposMeurt.isAlive());
    }

    @Test
    void devorationDansUnBatimentEffraieUniquementLesAutresHumanoidesDuMemeBatiment() {
        CandyShop confiserie = new CandyShop();
        CandyShop autreConfiserie = new CandyShop();
        confiserie.open();
        autreConfiserie.open();

        Werewolf lycan = new Werewolf("Lycan", Gender.MALE, 40, 0, 0, 50, false);
        Reindeer renneTemoin = new Reindeer("Renne", Gender.FEMALE, 6, 0, 0, 60, false);
        Elf victime = new Elf("Victime", Gender.MALE, 25, 0, 0, 40, false);
        ChristmasFairy feeTemoin = new ChristmasFairy("Fee", Gender.FEMALE, 80, 0, 0, 90, false);
        PostmanElf elfeTemoin = new PostmanElf("Elfe", Gender.OTHER, 30, 0, 0, 30, false);
        VisitingChild enfantExterieur = new VisitingChild("Exterieur", Gender.OTHER, 8, 0, 0, 50, false);
        Elf lutinAilleurs = new Elf("Ailleurs", Gender.FEMALE, 20, 0, 0, 50, false);

        lycan.moveTo(confiserie);
        renneTemoin.moveTo(confiserie);
        victime.moveTo(confiserie);
        feeTemoin.moveTo(confiserie);
        elfeTemoin.moveTo(confiserie);
        lutinAilleurs.moveTo(autreConfiserie);

        new DeadlyEncounter(randomFixe(0.0)).occur(victime, lycan);

        assertFalse(victime.isAlive());
        assertNull(victime.getLocation());
        assertFalse(confiserie.getCharacters().contains(victime));

        assertEquals(10, feeTemoin.getMagic());
        assertEquals(0, elfeTemoin.getMagic());
        assertEquals(50, lycan.getMagic());
        assertEquals(60, renneTemoin.getMagic());
        assertEquals(50, enfantExterieur.getMagic());
        assertEquals(50, lutinAilleurs.getMagic());
    }

    @Test
    void rencontreALExterieurSansEchecOuSansDevorationNeReduitPasLaMagie() {
        Werewolf lycan = new Werewolf("Lycan", Gender.MALE, 40, 0, 0, 50, false);
        Elf victime = new Elf("Victime", Gender.MALE, 25, 0, 0, 40, false);
        Elf passantExterieur = new Elf("Passant", Gender.FEMALE, 25, 0, 0, 75, false);

        new DeadlyEncounter(randomFixe(0.90)).occur(victime, lycan);
        assertTrue(victime.isAlive());
        assertEquals(40, victime.getMagic());
        assertEquals(75, passantExterieur.getMagic());

        new DeadlyEncounter(randomFixe(0.10)).occur(victime, lycan);
        assertFalse(victime.isAlive());
        assertEquals(75, passantExterieur.getMagic());
    }
}
