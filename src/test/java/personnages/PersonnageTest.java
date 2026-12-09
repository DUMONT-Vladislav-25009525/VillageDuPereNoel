package personnages;

import batiments.types.Boutique;
import batiments.types.BureauPoste;
import batiments.types.Confiserie;
import org.junit.jupiter.api.Test;
import personnages.humanoides.Lutin;

import static org.junit.jupiter.api.Assertions.*;

class PersonnageTest {

    private static Personnage creerPersonnage(int age, int faim, int fatigue, int magie, boolean enRepos) {
        return new Lutin("LutinTest", Sexe.AUTRE, age, faim, fatigue, magie, enRepos);
    }

    @Test
    void constructeurEtSettersBornentLAgeEtLesIndicateurs() {
        Personnage p = creerPersonnage(-5, -10, 150, 42, false);

        assertEquals("LutinTest", p.getNom());
        assertEquals(Sexe.AUTRE, p.getSexe());
        assertEquals(0, p.getAge());
        assertEquals(0, p.getIndicateurFaim());
        assertEquals(100, p.getIndicateurFatigue());
        assertEquals(42, p.getIndicateurMagie());
        assertFalse(p.isEnRepos());
        assertFalse(p.isEnVie());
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
        assertFalse(p.isEnVie());
    }

    @Test
    void setAgeAccepteZeroEtBorneLesValeursNegativesAZero() {
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

        p.setAge(0);
        assertEquals(0, p.getAge());

        p.setAge(-42);
        assertEquals(0, p.getAge());

        p.setAge(25);
        assertEquals(25, p.getAge());
    }

    @Test
    void indicateursRestentBornesEntreZeroEtCentLorsDesVariations() {
        Personnage pFaim = creerPersonnage(10, 90, 5, 95, false);
        pFaim.augmenterFaim(0);
        assertEquals(90, pFaim.getIndicateurFaim());
        assertTrue(pFaim.isEnVie());
        pFaim.augmenterFaim(50);
        assertEquals(100, pFaim.getIndicateurFaim());
        assertFalse(pFaim.isEnVie());

        Personnage pFatigue = creerPersonnage(10, 5, 5, 95, false);
        pFatigue.augmenterFatigue(0);
        assertEquals(5, pFatigue.getIndicateurFatigue());
        assertTrue(pFatigue.isEnVie());
        pFatigue.augmenterFatigue(120);
        assertEquals(100, pFatigue.getIndicateurFatigue());
        assertFalse(pFatigue.isEnVie());

        Personnage p = creerPersonnage(10, 10, 80, 95, false);
        p.baisserFatigue(0);
        assertEquals(80, p.getIndicateurFatigue());
        p.baisserFatigue(150);
        assertEquals(0, p.getIndicateurFatigue());

        p.augmenterMagie(20);
        assertEquals(100, p.getIndicateurMagie());
        p.baisserMagie(0);
        assertEquals(100, p.getIndicateurMagie());
        p.baisserMagie(200);
        assertEquals(0, p.getIndicateurMagie());
        assertTrue(p.isEnVie());
    }

    @Test
    void variationsNegativesLeventIllegalArgumentException() {
        Personnage p = creerPersonnage(10, 20, 20, 20, false);

        assertThrows(IllegalArgumentException.class, () -> p.augmenterFaim(-1));
        assertThrows(IllegalArgumentException.class, () -> p.augmenterFatigue(-1));
        assertThrows(IllegalArgumentException.class, () -> p.baisserFatigue(-1));
        assertThrows(IllegalArgumentException.class, () -> p.augmenterMagie(-1));
        assertThrows(IllegalArgumentException.class, () -> p.baisserMagie(-1));
    }

    @Test
    void seReposerMetEnReposEtDiminueFatigueEtMagieAvecBornageAZero() {
        Personnage p = creerPersonnage(10, 10, 25, 12, false);

        p.seReposer();
        assertTrue(p.isEnRepos());
        assertEquals(15, p.getIndicateurFatigue());
        assertEquals(8, p.getIndicateurMagie());

        Personnage presqueAZero = creerPersonnage(10, 10, 3, 2, false);
        presqueAZero.seReposer();
        assertTrue(presqueAZero.isEnRepos());
        assertEquals(0, presqueAZero.getIndicateurFatigue());
        assertEquals(0, presqueAZero.getIndicateurMagie());
    }

    @Test
    void verifierNonReposEtSeMettreEnActiviteGerentLEtatDeRepos() {
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

        assertDoesNotThrow(p::verifierNonRepos);

        p.seReposer();
        assertThrows(IllegalStateException.class, p::verifierNonRepos);

        p.seMettreEnActivite();
        assertFalse(p.isEnRepos());
        assertDoesNotThrow(p::verifierNonRepos);
    }

    @Test
    void seRestaurerDiminueLaFaimEtBorneAZero() {
        Personnage p = creerPersonnage(10, 30, 0, 0, false);

        p.seRestaurer(Nourriture.GUIMAUVES);
        assertEquals(20, p.getIndicateurFaim());

        p.seRestaurer(Nourriture.GRUAU_D_AVOINE);
        assertEquals(0, p.getIndicateurFaim());
    }

    @Test
    void seRestaurerLeveDesExceptionsSiEnReposOuNourritureNulle() {
        Personnage p = creerPersonnage(10, 30, 0, 0, false);

        assertThrows(IllegalArgumentException.class, () -> p.seRestaurer(null));

        p.seReposer();
        assertThrows(IllegalStateException.class, () -> p.seRestaurer(Nourriture.BISCUITS));
        assertThrows(IllegalStateException.class, () -> p.seRestaurer(null));
    }

    @Test
    void seDeplacerDepuisExterieurVersBatimentOuvertEtAdmissibleMetAJourLocalisation() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

        p.seDeplacer(confiserie);

        assertSame(confiserie, p.getLocalisation());
        assertTrue(confiserie.getPersonnages().contains(p));
    }

    @Test
    void seDeplacerDepuisExterieurVersBatimentFermeGardeLocalisationNull() {
        Confiserie confiserieFermee = new Confiserie();
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

        p.seDeplacer(confiserieFermee);

        assertNull(p.getLocalisation());
        assertFalse(confiserieFermee.getPersonnages().contains(p));
    }

    @Test
    void seDeplacerDepuisExterieurVersBatimentRefusantLePersonnageGardeLocalisationNull() {
        BureauPoste bureauPoste = new BureauPoste();
        bureauPoste.ouvrir();
        Personnage lutin = creerPersonnage(10, 0, 0, 0, false);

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
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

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
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

        p.seDeplacer(origine);
        assertSame(origine, p.getLocalisation());

        p.seDeplacer(destinationFermee);

        assertSame(origine, p.getLocalisation());
        assertTrue(origine.getPersonnages().contains(p));
        assertFalse(destinationFermee.getPersonnages().contains(p));
    }

    @Test
    void seDeplacerVersNullDepuisUnBatimentFaitQuitterLeBatiment() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

        p.seDeplacer(confiserie);
        assertSame(confiserie, p.getLocalisation());
        assertTrue(confiserie.getPersonnages().contains(p));

        p.seDeplacer(null);

        assertNull(p.getLocalisation());
        assertFalse(confiserie.getPersonnages().contains(p));
        assertEquals(0, confiserie.getNbPersonnages());
    }

    @Test
    void seDeplacerVersNullDepuisExterieurLaisseLocalisationNull() {
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

        assertDoesNotThrow(() -> p.seDeplacer(null));
        assertNull(p.getLocalisation());
    }

    @Test
    void seDeplacerVersLeMemeBatimentConserveUneUniquePresenceEtNeReexecutePasLesActivites() {
        Boutique boutique = new Boutique();
        boutique.ouvrir();
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

        p.seDeplacer(boutique);
        int faimApresEntree = p.getIndicateurFaim();
        int fatigueApresEntree = p.getIndicateurFatigue();
        int magieApresEntree = p.getIndicateurMagie();

        p.seDeplacer(boutique);

        assertSame(boutique, p.getLocalisation());
        assertEquals(1, boutique.getNbPersonnages());
        assertEquals(faimApresEntree, p.getIndicateurFaim());
        assertEquals(fatigueApresEntree, p.getIndicateurFatigue());
        assertEquals(magieApresEntree, p.getIndicateurMagie());
    }

    @Test
    void seDeplacerDepuisUnBatimentVersBatimentInadmissibleConserveAncienneLocalisation() {
        Confiserie origine = new Confiserie();
        BureauPoste bureauPoste = new BureauPoste();
        origine.ouvrir();
        bureauPoste.ouvrir();
        Personnage lutin = creerPersonnage(10, 0, 0, 0, false);

        lutin.seDeplacer(origine);
        assertSame(origine, lutin.getLocalisation());

        lutin.seDeplacer(bureauPoste);

        assertSame(origine, lutin.getLocalisation());
        assertTrue(origine.getPersonnages().contains(lutin));
        assertFalse(bureauPoste.getPersonnages().contains(lutin));
    }

    @Test
    void seDeplacerVersBatimentPleinRefuseEntreeEtConserveAncienneLocalisation() {
        Confiserie origine = new Confiserie();
        Boutique boutiquePleine = new Boutique();
        origine.ouvrir();
        boutiquePleine.ouvrir();

        for (int i = 0; i < boutiquePleine.getCapaciteAccueil(); i++) {
            creerPersonnage(10 + i, 0, 0, 0, false).seDeplacer(boutiquePleine);
        }

        Personnage depuisExterieur = creerPersonnage(15, 0, 0, 0, false);
        depuisExterieur.seDeplacer(boutiquePleine);
        assertNull(depuisExterieur.getLocalisation());
        assertFalse(boutiquePleine.getPersonnages().contains(depuisExterieur));

        Personnage depuisOrigine = creerPersonnage(20, 0, 0, 0, false);
        depuisOrigine.seDeplacer(origine);
        assertSame(origine, depuisOrigine.getLocalisation());

        depuisOrigine.seDeplacer(boutiquePleine);

        assertSame(origine, depuisOrigine.getLocalisation());
        assertTrue(origine.getPersonnages().contains(depuisOrigine));
        assertFalse(boutiquePleine.getPersonnages().contains(depuisOrigine));
    }

    @Test
    void toStringContientLesInformationsDuPersonnage() {
        Personnage p = creerPersonnage(12, 15, 25, 35, true);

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

    @Test
    void isEnVieEtMourirSansBatimentMettentAJourEtatDeVie() {
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

        assertTrue(p.isEnVie());
        assertDoesNotThrow(p::verifierEnVie);

        p.mourir();

        assertFalse(p.isEnVie());
        assertNull(p.getLocalisation());
        IllegalStateException exception = assertThrows(IllegalStateException.class, p::verifierEnVie);
        assertEquals("Est décédé.", exception.getMessage());

        assertDoesNotThrow(p::mourir);
        assertFalse(p.isEnVie());
    }

    @Test
    void mourirFaitSortirLePersonnageDuBatiment() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        Personnage p = creerPersonnage(10, 0, 0, 0, false);

        p.seDeplacer(confiserie);
        assertSame(confiserie, p.getLocalisation());
        assertTrue(confiserie.getPersonnages().contains(p));
        assertEquals(1, confiserie.getNbPersonnages());

        p.mourir();

        assertFalse(p.isEnVie());
        assertNull(p.getLocalisation());
        assertFalse(confiserie.getPersonnages().contains(p));
        assertEquals(0, confiserie.getNbPersonnages());
    }

    @Test
    void personnageDecedeRejetteToutesLesActions() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        Personnage p = creerPersonnage(10, 20, 30, 40, false);

        p.mourir();

        assertAll(
                () -> assertThrows(IllegalStateException.class, p::verifierEnVie),
                () -> assertThrows(IllegalStateException.class, p::verifierNonRepos),
                () -> assertThrows(IllegalStateException.class, p::emettreSon),
                () -> assertThrows(IllegalStateException.class, () -> p.seDeplacer(confiserie)),
                () -> assertThrows(IllegalStateException.class, () -> p.seDeplacer(null)),
                () -> assertThrows(IllegalStateException.class, () -> p.augmenterFaim(5)),
                () -> assertThrows(IllegalStateException.class, () -> p.seRestaurer(Nourriture.BISCUITS)),
                () -> assertThrows(IllegalStateException.class, p::seReposer),
                () -> assertThrows(IllegalStateException.class, p::seMettreEnActivite),
                () -> assertThrows(IllegalStateException.class, () -> p.augmenterFatigue(5)),
                () -> assertThrows(IllegalStateException.class, () -> p.baisserFatigue(5)),
                () -> assertThrows(IllegalStateException.class, () -> p.augmenterMagie(5)),
                () -> assertThrows(IllegalStateException.class, () -> p.baisserMagie(5))
        );

        assertFalse(confiserie.getPersonnages().contains(p));
        assertEquals(20, p.getIndicateurFaim());
        assertEquals(30, p.getIndicateurFatigue());
        assertEquals(40, p.getIndicateurMagie());
    }

    @Test
    void constructeurAvecFaimOuFatigueACentTueLePersonnage() {
        Personnage mortDeFaim = creerPersonnage(10, 100, 0, 20, false);
        Personnage mortDeFatigue = creerPersonnage(10, 0, 100, 20, false);
        Personnage vivantLimite = creerPersonnage(10, 99, 99, 20, false);

        assertFalse(mortDeFaim.isEnVie());
        assertEquals(100, mortDeFaim.getIndicateurFaim());
        assertEquals(Bruyance.CALME, mortDeFaim.getBruyance());

        assertFalse(mortDeFatigue.isEnVie());
        assertEquals(100, mortDeFatigue.getIndicateurFatigue());
        assertEquals(Bruyance.CALME, mortDeFatigue.getBruyance());

        assertTrue(vivantLimite.isEnVie());
    }

    @Test
    void atteindreCentDeFaimTueLePersonnageEtLeFaitQuitterSonBatiment() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        Personnage p = creerPersonnage(10, 0, 0, 20, false);
        p.seDeplacer(confiserie);
        p.setIndicateurFaim(90);
        p.etreBruyant();

        p.augmenterFaim(9);
        assertTrue(p.isEnVie());
        assertEquals(99, p.getIndicateurFaim());
        assertSame(confiserie, p.getLocalisation());

        p.augmenterFaim(1);
        assertFalse(p.isEnVie());
        assertEquals(100, p.getIndicateurFaim());
        assertNull(p.getLocalisation());
        assertFalse(confiserie.getPersonnages().contains(p));
        assertEquals(Bruyance.CALME, p.getBruyance());
        assertThrows(IllegalStateException.class, () -> p.augmenterFaim(1));
    }

    @Test
    void atteindreCentDeFatigueTueLePersonnageEtLeFaitQuitterSonBatiment() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        Personnage p = creerPersonnage(10, 0, 90, 20, false);
        p.seDeplacer(confiserie);
        p.etreBruyant();

        p.augmenterFatigue(9);
        assertTrue(p.isEnVie());
        assertEquals(99, p.getIndicateurFatigue());
        assertSame(confiserie, p.getLocalisation());

        p.augmenterFatigue(1);
        assertFalse(p.isEnVie());
        assertEquals(100, p.getIndicateurFatigue());
        assertNull(p.getLocalisation());
        assertFalse(confiserie.getPersonnages().contains(p));
        assertEquals(Bruyance.CALME, p.getBruyance());
        assertThrows(IllegalStateException.class, () -> p.augmenterFatigue(1));
    }

    @Test
    void setIndicateurFaimEtFatigueACentTuentLePersonnage() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();

        Personnage pFaim = creerPersonnage(10, 10, 10, 20, false);
        pFaim.seDeplacer(confiserie);
        pFaim.setIndicateurFaim(100);
        assertFalse(pFaim.isEnVie());
        assertNull(pFaim.getLocalisation());
        assertFalse(confiserie.getPersonnages().contains(pFaim));

        Personnage pFatigue = creerPersonnage(10, 10, 10, 20, false);
        pFatigue.seDeplacer(confiserie);
        pFatigue.setIndicateurFatigue(100);
        assertFalse(pFatigue.isEnVie());
        assertNull(pFatigue.getLocalisation());
        assertFalse(confiserie.getPersonnages().contains(pFatigue));
    }
}
