package personnages;

import batiments.Batiment;
import batiments.BureauPoste;
import batiments.Confiserie;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonnageTest {

    private static Personnage creerPersonnage(int age, int faim, int fatigue, int magie, boolean enRepos, Batiment localisation) {
        return new Lutin("LutinTest", Sexe.AUTRE, age, faim, fatigue, magie, enRepos, localisation);
    }

    @Test
    void constructeurEtSettersBornentLAgeEtLesIndicateurs() {
        Personnage p = creerPersonnage(-5, -10, 150, 42, false, null);

        assertEquals("LutinTest", p.getNom());
        assertEquals(Sexe.AUTRE, p.getSexe());
        assertEquals(0, p.getAge());
        assertEquals(0, p.getIndicateurFaim());
        assertEquals(100, p.getIndicateurFatigue());
        assertEquals(42, p.getIndicateurMagie());
        assertFalse(p.isEnRepos());
        assertNull(p.getLocalisation());

        p.setNom("AutreNom");
        p.setSexe(Sexe.FEMME);
        p.setAge(120);
        p.setIndicateurFaim(120);
        p.setIndicateurFatigue(-1);
        p.setIndicateurMagie(101);

        assertEquals("AutreNom", p.getNom());
        assertEquals(Sexe.FEMME, p.getSexe());
        assertEquals(120, p.getAge());
        assertEquals(100, p.getIndicateurFaim());
        assertEquals(0, p.getIndicateurFatigue());
        assertEquals(100, p.getIndicateurMagie());
    }

    @Test
    void setAgeAccepteZeroEtBorneLesValeursNegativesAZero() {
        Personnage p = creerPersonnage(10, 0, 0, 0, false, null);

        p.setAge(0);
        assertEquals(0, p.getAge());

        p.setAge(-42);
        assertEquals(0, p.getAge());

        p.setAge(25);
        assertEquals(25, p.getAge());
    }

    @Test
    void indicateursRestentBornesEntreZeroEtCentLorsDesVariations() {
        Personnage p = creerPersonnage(10, 90, 5, 95, false, null);

        p.augmenterFaim(0);
        assertEquals(90, p.getIndicateurFaim());
        p.augmenterFaim(50);
        assertEquals(100, p.getIndicateurFaim());

        p.augmenterFatigue(120);
        assertEquals(100, p.getIndicateurFatigue());
        p.baisserFatigue(0);
        assertEquals(100, p.getIndicateurFatigue());
        p.baisserFatigue(150);
        assertEquals(0, p.getIndicateurFatigue());

        p.augmenterMagie(20);
        assertEquals(100, p.getIndicateurMagie());
        p.baisserMagie(0);
        assertEquals(100, p.getIndicateurMagie());
        p.baisserMagie(200);
        assertEquals(0, p.getIndicateurMagie());
    }

    @Test
    void variationsNegativesLeventIllegalArgumentException() {
        Personnage p = creerPersonnage(10, 20, 20, 20, false, null);

        assertThrows(IllegalArgumentException.class, () -> p.augmenterFaim(-1));
        assertThrows(IllegalArgumentException.class, () -> p.augmenterFatigue(-1));
        assertThrows(IllegalArgumentException.class, () -> p.baisserFatigue(-1));
        assertThrows(IllegalArgumentException.class, () -> p.augmenterMagie(-1));
        assertThrows(IllegalArgumentException.class, () -> p.baisserMagie(-1));
    }

    @Test
    void seReposerMetEnReposEtDiminueFatigueEtMagieAvecBornageAZero() {
        Personnage p = creerPersonnage(10, 10, 25, 12, false, null);

        p.seReposer();
        assertTrue(p.isEnRepos());
        assertEquals(15, p.getIndicateurFatigue());
        assertEquals(8, p.getIndicateurMagie());

        Personnage presqueAZero = creerPersonnage(10, 10, 3, 2, false, null);
        presqueAZero.seReposer();
        assertTrue(presqueAZero.isEnRepos());
        assertEquals(0, presqueAZero.getIndicateurFatigue());
        assertEquals(0, presqueAZero.getIndicateurMagie());
    }

    @Test
    void verifierNonReposEtSeMettreEnActiviteGerentLEtatDeRepos() {
        Personnage p = creerPersonnage(10, 0, 0, 0, false, null);

        assertDoesNotThrow(p::verifierNonRepos);

        p.seReposer();
        assertThrows(IllegalStateException.class, p::verifierNonRepos);

        p.seMettreEnActivite();
        assertFalse(p.isEnRepos());
        assertDoesNotThrow(p::verifierNonRepos);
    }

    @Test
    void seRestaurerDiminueLaFaimEtBorneAZero() {
        Personnage p = creerPersonnage(10, 30, 0, 0, false, null);

        p.seRestaurer(Nourriture.GUIMAUVES);
        assertEquals(20, p.getIndicateurFaim());

        p.seRestaurer(Nourriture.GRUAU_D_AVOINE);
        assertEquals(0, p.getIndicateurFaim());
    }

    @Test
    void seRestaurerLeveDesExceptionsSiEnReposOuNourritureNulle() {
        Personnage p = creerPersonnage(10, 30, 0, 0, false, null);

        assertThrows(IllegalArgumentException.class, () -> p.seRestaurer(null));

        p.seReposer();
        assertThrows(IllegalStateException.class, () -> p.seRestaurer(Nourriture.BISCUITS));
        assertThrows(IllegalStateException.class, () -> p.seRestaurer(null));
    }

    @Test
    void seDeplacerDepuisExterieurVersBatimentOuvertEtAdmissibleMetAJourLocalisation() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        Personnage p = creerPersonnage(10, 0, 0, 0, false, null);

        p.seDeplacer(confiserie);

        assertSame(confiserie, p.getLocalisation());
        assertTrue(confiserie.getPersonnages().contains(p));
    }

    @Test
    void seDeplacerDepuisExterieurVersBatimentFermeGardeLocalisationNull() {
        Confiserie confiserieFermee = new Confiserie();
        Personnage p = creerPersonnage(10, 0, 0, 0, false, null);

        p.seDeplacer(confiserieFermee);

        assertNull(p.getLocalisation());
        assertFalse(confiserieFermee.getPersonnages().contains(p));
    }

    @Test
    void seDeplacerDepuisExterieurVersBatimentRefusantLePersonnageGardeLocalisationNull() {
        BureauPoste bureauPoste = new BureauPoste();
        bureauPoste.ouvrir();
        Personnage lutin = creerPersonnage(10, 0, 0, 0, false, null);

        lutin.seDeplacer(bureauPoste);

        assertNull(lutin.getLocalisation());
        assertFalse(bureauPoste.getPersonnages().contains(lutin));
    }

    @Test
    void seDeplacerEntreDeuxBatimentsOuvertsTransfereLePersonnage() {
        Confiserie origine = new Confiserie();
        Confiserie destination = new Confiserie();
        origine.ouvrir();
        destination.ouvrir();
        Personnage p = creerPersonnage(10, 0, 0, 0, false, null);

        p.seDeplacer(origine);
        assertSame(origine, p.getLocalisation());

        p.seDeplacer(destination);

        assertSame(destination, p.getLocalisation());
        assertFalse(origine.getPersonnages().contains(p));
        assertTrue(destination.getPersonnages().contains(p));
    }

    @Test
    void seDeplacerVersBatimentRefusantDepuisUnBatimentConserveAncienneLocalisation() {
        Confiserie origine = new Confiserie();
        Confiserie destinationFermee = new Confiserie();
        origine.ouvrir();
        Personnage p = creerPersonnage(10, 0, 0, 0, false, null);

        p.seDeplacer(origine);
        assertSame(origine, p.getLocalisation());

        p.seDeplacer(destinationFermee);

        assertSame(origine, p.getLocalisation());
        assertTrue(origine.getPersonnages().contains(p));
        assertFalse(destinationFermee.getPersonnages().contains(p));
    }

    @Test
    void toStringContientLesInformationsDuPersonnage() {
        Personnage p = creerPersonnage(12, 15, 25, 35, true, null);

        String texte = p.toString();

        assertTrue(texte.contains("Lutin"));
        assertTrue(texte.contains("nom='LutinTest'"));
        assertTrue(texte.contains("sexe=AUTRE"));
        assertTrue(texte.contains("age=12"));
        assertTrue(texte.contains("indicateurFaim=15"));
        assertTrue(texte.contains("indicateurFatigue=25"));
        assertTrue(texte.contains("indicateurMagie=35"));
        assertTrue(texte.contains("enRepos=true"));
    }
}
