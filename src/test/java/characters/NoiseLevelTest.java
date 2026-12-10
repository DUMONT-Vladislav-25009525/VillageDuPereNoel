package characters;

import buildings.types.CandyShop;
import org.junit.jupiter.api.Test;
import characters.creatures.Snowman;
import characters.humanoids.Elf;

import static org.junit.jupiter.api.Assertions.*;

class NoiseLevelTest {

    @Test
    void enumExposeCalmeEtBruyant() {
        assertArrayEquals(new NoiseLevel[]{NoiseLevel.QUIET, NoiseLevel.NOISY}, NoiseLevel.values());
    }

    @Test
    void personnageEstCalmeParDefaut() {
        Elf lutin = new Elf("Calme", Gender.OTHER, 20, 0, 0, 10, false);

        assertEquals(NoiseLevel.QUIET, lutin.getNoiseLevel());
        assertFalse(lutin.isNoisy());
    }

    @Test
    void etreBruyantRendBruyantHorsReposEtRejetteReposOuDeces() {
        Elf lutin = new Elf("Bavard", Gender.MALE, 20, 0, 0, 10, false);

        lutin.beNoisy();
        assertEquals(NoiseLevel.NOISY, lutin.getNoiseLevel());
        assertTrue(lutin.isNoisy());

        lutin.rest();
        assertEquals(NoiseLevel.QUIET, lutin.getNoiseLevel());
        assertFalse(lutin.isNoisy());
        assertThrows(IllegalStateException.class, lutin::beNoisy);

        lutin.die();
        assertThrows(IllegalStateException.class, lutin::beNoisy);
    }

    @Test
    void emettreSonRendBruyantSeulementSiPersonnageNestPasEnRepos() {
        Elf lutin = new Elf("Chanteur", Gender.FEMALE, 25, 0, 0, 10, false);

        assertFalse(lutin.isNoisy());
        assertNotNull(lutin.emitSound());
        assertEquals(NoiseLevel.NOISY, lutin.getNoiseLevel());
        assertTrue(lutin.isNoisy());

        lutin.rest();
        assertEquals(NoiseLevel.QUIET, lutin.getNoiseLevel());

        assertNotNull(lutin.emitSound());
        assertEquals(NoiseLevel.QUIET, lutin.getNoiseLevel());
        assertFalse(lutin.isNoisy());
    }

    @Test
    void seMettreEnActiviteRendBruyantEtSeDeplacerRemetCalme() {
        CandyShop confiserie = new CandyShop();
        CandyShop fermee = new CandyShop();
        confiserie.open();

        Elf lutin = new Elf("Actif", Gender.OTHER, 30, 0, 0, 10, true);
        assertFalse(lutin.isNoisy());

        lutin.startActivity();
        assertFalse(lutin.isResting());
        assertEquals(NoiseLevel.NOISY, lutin.getNoiseLevel());
        assertTrue(lutin.isNoisy());

        lutin.moveTo(confiserie);
        assertEquals(NoiseLevel.QUIET, lutin.getNoiseLevel());
        assertFalse(lutin.isNoisy());

        lutin.beNoisy();
        assertTrue(lutin.isNoisy());

        lutin.moveTo(fermee);
        assertEquals(NoiseLevel.QUIET, lutin.getNoiseLevel());
        assertFalse(lutin.isNoisy());

        lutin.beNoisy();
        lutin.moveTo(null);
        assertEquals(NoiseLevel.QUIET, lutin.getNoiseLevel());
        assertFalse(lutin.isNoisy());
    }

    @Test
    void bonhommeDeNeigeGereSaBruyanceEntreActiviteEtRepos() {
        Snowman bonhomme = new Snowman("Olaf", Gender.OTHER, 5, 0, 20, 20, true);
        assertEquals(NoiseLevel.QUIET, bonhomme.getNoiseLevel());

        bonhomme.startActivity();
        assertFalse(bonhomme.isResting());
        assertEquals(NoiseLevel.NOISY, bonhomme.getNoiseLevel());
        assertTrue(bonhomme.isNoisy());

        bonhomme.rest();
        assertTrue(bonhomme.isResting());
        assertEquals(NoiseLevel.QUIET, bonhomme.getNoiseLevel());
        assertFalse(bonhomme.isNoisy());
    }

    @Test
    void mourirEtSetBruyanceMettentAJourBruyance() {
        Elf lutin = new Elf("L", Gender.MALE, 30, 0, 0, 10, false);
        lutin.setNoiseLevel(NoiseLevel.NOISY);
        assertTrue(lutin.isNoisy());

        lutin.die();
        assertEquals(NoiseLevel.QUIET, lutin.getNoiseLevel());
        assertFalse(lutin.isNoisy());
    }
}
