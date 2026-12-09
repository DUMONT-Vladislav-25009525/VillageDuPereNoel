package personnages;

import batiments.types.Confiserie;
import org.junit.jupiter.api.Test;
import personnages.creatures.BonhommeDeNeige;
import personnages.humanoides.Lutin;

import static org.junit.jupiter.api.Assertions.*;

class BruyanceTest {

    @Test
    void enumExposeCalmeEtBruyant() {
        assertArrayEquals(new Bruyance[]{Bruyance.CALME, Bruyance.BRUYANT}, Bruyance.values());
    }

    @Test
    void personnageEstCalmeParDefaut() {
        Lutin lutin = new Lutin("Calme", Sexe.AUTRE, 20, 0, 0, 10, false);

        assertEquals(Bruyance.CALME, lutin.getBruyance());
        assertFalse(lutin.isBruyant());
    }

    @Test
    void etreBruyantRendBruyantHorsReposEtRejetteReposOuDeces() {
        Lutin lutin = new Lutin("Bavard", Sexe.HOMME, 20, 0, 0, 10, false);

        lutin.etreBruyant();
        assertEquals(Bruyance.BRUYANT, lutin.getBruyance());
        assertTrue(lutin.isBruyant());

        lutin.seReposer();
        assertEquals(Bruyance.CALME, lutin.getBruyance());
        assertFalse(lutin.isBruyant());
        assertThrows(IllegalStateException.class, lutin::etreBruyant);

        lutin.mourir();
        assertThrows(IllegalStateException.class, lutin::etreBruyant);
    }

    @Test
    void emettreSonRendBruyantSeulementSiPersonnageNestPasEnRepos() {
        Lutin lutin = new Lutin("Chanteur", Sexe.FEMME, 25, 0, 0, 10, false);

        assertFalse(lutin.isBruyant());
        assertNotNull(lutin.emettreSon());
        assertEquals(Bruyance.BRUYANT, lutin.getBruyance());
        assertTrue(lutin.isBruyant());

        lutin.seReposer();
        assertEquals(Bruyance.CALME, lutin.getBruyance());

        assertNotNull(lutin.emettreSon());
        assertEquals(Bruyance.CALME, lutin.getBruyance());
        assertFalse(lutin.isBruyant());
    }

    @Test
    void seMettreEnActiviteRendBruyantEtSeDeplacerRemetCalme() {
        Confiserie confiserie = new Confiserie();
        Confiserie fermee = new Confiserie();
        confiserie.ouvrir();

        Lutin lutin = new Lutin("Actif", Sexe.AUTRE, 30, 0, 0, 10, true);
        assertFalse(lutin.isBruyant());

        lutin.seMettreEnActivite();
        assertFalse(lutin.isEnRepos());
        assertEquals(Bruyance.BRUYANT, lutin.getBruyance());
        assertTrue(lutin.isBruyant());

        lutin.seDeplacer(confiserie);
        assertEquals(Bruyance.CALME, lutin.getBruyance());
        assertFalse(lutin.isBruyant());

        lutin.etreBruyant();
        assertTrue(lutin.isBruyant());

        lutin.seDeplacer(fermee);
        assertEquals(Bruyance.CALME, lutin.getBruyance());
        assertFalse(lutin.isBruyant());

        lutin.etreBruyant();
        lutin.seDeplacer(null);
        assertEquals(Bruyance.CALME, lutin.getBruyance());
        assertFalse(lutin.isBruyant());
    }

    @Test
    void bonhommeDeNeigeGereSaBruyanceEntreActiviteEtRepos() {
        BonhommeDeNeige bonhomme = new BonhommeDeNeige("Olaf", Sexe.AUTRE, 5, 0, 20, 20, true);
        assertEquals(Bruyance.CALME, bonhomme.getBruyance());

        bonhomme.seMettreEnActivite();
        assertFalse(bonhomme.isEnRepos());
        assertEquals(Bruyance.BRUYANT, bonhomme.getBruyance());
        assertTrue(bonhomme.isBruyant());

        bonhomme.seReposer();
        assertTrue(bonhomme.isEnRepos());
        assertEquals(Bruyance.CALME, bonhomme.getBruyance());
        assertFalse(bonhomme.isBruyant());
    }

    @Test
    void mourirEtSetBruyanceMettentAJourBruyance() {
        Lutin lutin = new Lutin("L", Sexe.HOMME, 30, 0, 0, 10, false);
        lutin.setBruyance(Bruyance.BRUYANT);
        assertTrue(lutin.isBruyant());

        lutin.mourir();
        assertEquals(Bruyance.CALME, lutin.getBruyance());
        assertFalse(lutin.isBruyant());
    }
}
