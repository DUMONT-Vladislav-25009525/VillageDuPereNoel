package personnages;

import batiments.types.EcoleMagie;
import batiments.types.Enclos;
import org.junit.jupiter.api.Test;
import personnages.creatures.BonhommeDeNeige;
import personnages.creatures.EspritDuNord;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.Renne;
import personnages.humanoides.ElfePostier;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.Farce;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;

import static org.junit.jupiter.api.Assertions.*;

class SousClassesPersonnageTest {

    @Test
    void lutinEmetSonEtExecuteSesActionsAvecBornageEtVerificationRepos() {
        Lutin lutin = new Lutin("L", Sexe.HOMME, 50, 0, 0, 0, false);

        assertEquals("J'adore travailler pour le Pere Noël !", lutin.emettreSon());

        lutin.seDivertir();
        assertEquals(5, lutin.getIndicateurMagie());
        assertEquals(15, lutin.getIndicateurFaim());
        assertEquals(5, lutin.getIndicateurFatigue());

        lutin.agirEnEtreFantastique();
        assertEquals(20, lutin.getIndicateurMagie());
        assertEquals(25, lutin.getIndicateurFaim());
        assertEquals(15, lutin.getIndicateurFatigue());

        lutin.travailler();
        assertEquals(28, lutin.getIndicateurMagie());
        assertEquals(31, lutin.getIndicateurFaim());
        assertEquals(31, lutin.getIndicateurFatigue());

        lutin.seReposer();
        assertThrows(IllegalStateException.class, lutin::seDivertir);
        assertThrows(IllegalStateException.class, lutin::agirEnEtreFantastique);
        assertThrows(IllegalStateException.class, lutin::travailler);
    }

    @Test
    void feeDeNoelEmetSonEtExecuteSesActions() {
        FeeDeNoel fee = new FeeDeNoel("F", Sexe.FEMME, 120, 80, 80, 90, false);

        assertEquals("Noël c'est vraiment magique !", fee.emettreSon());

        fee.agirEnEtreFantastique();
        assertEquals(100, fee.getIndicateurMagie());
        assertEquals(90, fee.getIndicateurFaim());
        assertEquals(90, fee.getIndicateurFatigue());
        assertTrue(fee.isEnVie());

        FeeDeNoel feeEpuisement = new FeeDeNoel("F3", Sexe.FEMME, 120, 95, 98, 90, false);
        assertDoesNotThrow(feeEpuisement::agirEnEtreFantastique);
        assertEquals(100, feeEpuisement.getIndicateurMagie());
        assertEquals(100, feeEpuisement.getIndicateurFaim());
        assertEquals(98, feeEpuisement.getIndicateurFatigue());
        assertFalse(feeEpuisement.isEnVie());

        FeeDeNoel fee2 = new FeeDeNoel("F2", Sexe.FEMME, 120, 0, 0, 0, false);
        fee2.travailler();
        assertEquals(5, fee2.getIndicateurMagie());
        assertEquals(2, fee2.getIndicateurFaim());
        assertEquals(4, fee2.getIndicateurFatigue());

        fee2.seReposer();
        assertThrows(IllegalStateException.class, fee2::agirEnEtreFantastique);
        assertThrows(IllegalStateException.class, fee2::travailler);
    }

    @Test
    void elfePostierEmetSonEtTravaille() {
        ElfePostier elfe = new ElfePostier("E", Sexe.AUTRE, 30, 0, 0, 0, false);

        assertEquals("Je suis le postier. Mon courrier est précieux", elfe.emettreSon());

        elfe.travailler();
        assertEquals(5, elfe.getIndicateurMagie());
        assertEquals(15, elfe.getIndicateurFatigue());
        assertEquals(5, elfe.getIndicateurFaim());

        elfe.seReposer();
        assertThrows(IllegalStateException.class, elfe::travailler);
    }

    @Test
    void enfantVisiteurEmetSonEtSeDivertit() {
        EnfantVisiteur enfant = new EnfantVisiteur("V", Sexe.AUTRE, 8, 0, 0, 0, false);

        assertEquals("J'adore Noël et les cadeaux !", enfant.emettreSon());

        enfant.seDivertir();
        assertEquals(40, enfant.getIndicateurMagie());
        assertEquals(20, enfant.getIndicateurFaim());
        assertEquals(4, enfant.getIndicateurFatigue());

        enfant.seReposer();
        assertThrows(IllegalStateException.class, enfant::seDivertir);
    }

    @Test
    void creaturesEmettentLeurSonEtRespectentRepos() {
        BonhommeDeNeige bonhomme = new BonhommeDeNeige("B", Sexe.AUTRE, 5, 0, 0, 0, false);
        assertEquals("Est-ce qu'il fait vraiment froid?", bonhomme.emettreSon());
        bonhomme.agirEnEtreFantastique();
        assertEquals(20, bonhomme.getIndicateurMagie());
        assertEquals(1, bonhomme.getIndicateurFatigue());
        assertEquals(1, bonhomme.getIndicateurFaim());
        bonhomme.seReposer();
        assertThrows(IllegalStateException.class, bonhomme::agirEnEtreFantastique);

        EspritDuNord esprit = new EspritDuNord("S", Sexe.AUTRE, 500, 0, 0, 0, false);
        assertEquals("C'est le noooooooooooooooord.", esprit.emettreSon());
        esprit.agirEnEtreFantastique();
        assertEquals(40, esprit.getIndicateurMagie());
        assertEquals(15, esprit.getIndicateurFaim());
        assertEquals(3, esprit.getIndicateurFatigue());
        esprit.seReposer();
        assertThrows(IllegalStateException.class, esprit::agirEnEtreFantastique);

        Lycanthrope lycan = new Lycanthrope("Y", Sexe.HOMME, 40, 0, 0, 0, false);
        assertEquals("Awooo! Je fais le loup très méchant.", lycan.emettreSon());
        lycan.agirEnEtreFantastique();
        assertEquals(20, lycan.getIndicateurMagie());
        assertEquals(30, lycan.getIndicateurFaim());
        assertEquals(8, lycan.getIndicateurFatigue());
        lycan.seReposer();
        assertThrows(IllegalStateException.class, lycan::agirEnEtreFantastique);

        Renne renne = new Renne("R", Sexe.FEMME, 6, 0, 0, 0, false);
        assertEquals("Je suis un renne, ça pousse fort ici.", renne.emettreSon());
    }

    @Test
    void nourritureExposeNomValeurNutritiveEtToString() {
        assertEquals("Biscuits", Nourriture.BISCUITS.getNom());
        assertEquals(25, Nourriture.BISCUITS.getValeurNutritive());
        assertTrue(Nourriture.BISCUITS.toString().contains("Biscuits"));
        assertTrue(Nourriture.BISCUITS.toString().contains("25"));
    }

    @Test
    void sousClassesDecedeesRejettentLeursActions() {
        Lutin lutin = new Lutin("L", Sexe.HOMME, 50, 0, 0, 0, false);
        lutin.devenirFarceur();
        lutin.mourir();

        FeeDeNoel fee = new FeeDeNoel("F", Sexe.FEMME, 120, 0, 0, 0, false);
        fee.mourir();

        ElfePostier elfe = new ElfePostier("E", Sexe.AUTRE, 30, 0, 0, 0, false);
        elfe.mourir();

        EnfantVisiteur enfant = new EnfantVisiteur("V", Sexe.AUTRE, 8, 0, 0, 0, false);
        enfant.mourir();

        BonhommeDeNeige bonhomme = new BonhommeDeNeige("B", Sexe.AUTRE, 5, 0, 0, 0, false);
        bonhomme.mourir();

        EspritDuNord esprit = new EspritDuNord("S", Sexe.AUTRE, 500, 0, 0, 0, false);
        esprit.mourir();

        Lycanthrope lycan = new Lycanthrope("Y", Sexe.HOMME, 40, 0, 0, 0, false);
        lycan.mourir();

        Renne renne = new Renne("R", Sexe.FEMME, 6, 0, 0, 0, false);
        renne.mourir();

        assertAll(
                () -> assertThrows(IllegalStateException.class, lutin::emettreSon),
                () -> assertThrows(IllegalStateException.class, lutin::seDivertir),
                () -> assertThrows(IllegalStateException.class, lutin::agirEnEtreFantastique),
                () -> assertThrows(IllegalStateException.class, lutin::travailler),
                () -> assertThrows(IllegalStateException.class, () -> lutin.faireUneFarce(Farce.LAIT_MAGIQUE)),
                () -> assertThrows(IllegalStateException.class, fee::emettreSon),
                () -> assertThrows(IllegalStateException.class, fee::agirEnEtreFantastique),
                () -> assertThrows(IllegalStateException.class, fee::travailler),
                () -> assertThrows(IllegalStateException.class, elfe::emettreSon),
                () -> assertThrows(IllegalStateException.class, elfe::travailler),
                () -> assertThrows(IllegalStateException.class, enfant::emettreSon),
                () -> assertThrows(IllegalStateException.class, enfant::seDivertir),
                () -> assertThrows(IllegalStateException.class, bonhomme::emettreSon),
                () -> assertThrows(IllegalStateException.class, bonhomme::agirEnEtreFantastique),
                () -> assertThrows(IllegalStateException.class, bonhomme::seReposer),
                () -> assertThrows(IllegalStateException.class, bonhomme::seMettreEnActivite),
                () -> assertThrows(IllegalStateException.class, bonhomme::augmenterFraicheur),
                () -> assertThrows(IllegalStateException.class, bonhomme::baisserFraicheur),
                () -> assertThrows(IllegalStateException.class, esprit::emettreSon),
                () -> assertThrows(IllegalStateException.class, esprit::agirEnEtreFantastique),
                () -> assertThrows(IllegalStateException.class, lycan::emettreSon),
                () -> assertThrows(IllegalStateException.class, lycan::agirEnEtreFantastique),
                () -> assertThrows(IllegalStateException.class, renne::emettreSon)
        );
    }

    @Test
    void bonhommeDeNeigeFondCompletementEnInterieurParActionSansException() {
        EcoleMagie ecole = new EcoleMagie();
        ecole.ouvrir();
        BonhommeDeNeige bonhomme = new BonhommeDeNeige("Olaf", Sexe.AUTRE, 5, 0, 0, 0, false);

        assertEquals(10, bonhomme.getFraicheur());
        assertFalse(bonhomme.estEnInterieur());

        bonhomme.seDeplacer(ecole);
        assertTrue(bonhomme.estEnInterieur());
        assertSame(ecole, bonhomme.getLocalisation());
        assertTrue(ecole.getPersonnages().contains(bonhomme));
        assertEquals(10, bonhomme.getFraicheur());

        for (int attendue = 9; attendue >= 1; attendue--) {
            assertDoesNotThrow(bonhomme::agirEnEtreFantastique);
            assertEquals(attendue, bonhomme.getFraicheur());
            assertTrue(bonhomme.isEnVie());
            assertTrue(bonhomme.estEnInterieur());
            assertSame(ecole, bonhomme.getLocalisation());
        }

        int faimAvantFonteFinale = bonhomme.getIndicateurFaim();
        int fatigueAvantFonteFinale = bonhomme.getIndicateurFatigue();
        int magieAvantFonteFinale = bonhomme.getIndicateurMagie();

        assertDoesNotThrow(bonhomme::agirEnEtreFantastique);

        assertEquals(0, bonhomme.getFraicheur());
        assertFalse(bonhomme.isEnVie());
        assertFalse(bonhomme.estEnInterieur());
        assertNull(bonhomme.getLocalisation());
        assertFalse(ecole.getPersonnages().contains(bonhomme));
        assertEquals(faimAvantFonteFinale, bonhomme.getIndicateurFaim());
        assertEquals(fatigueAvantFonteFinale, bonhomme.getIndicateurFatigue());
        assertEquals(magieAvantFonteFinale, bonhomme.getIndicateurMagie());

        assertThrows(IllegalStateException.class, bonhomme::agirEnEtreFantastique);
        assertThrows(IllegalStateException.class, bonhomme::baisserFraicheur);
        assertThrows(IllegalStateException.class, bonhomme::augmenterFraicheur);
    }

    @Test
    void bonhommeDeNeigeFondCompletementEnInterieurParReposSansException() {
        Enclos enclos = new Enclos(true);
        BonhommeDeNeige bonhomme = new BonhommeDeNeige("Givré", Sexe.AUTRE, 5, 0, 20, 20, false);

        bonhomme.seDeplacer(enclos);
        assertTrue(bonhomme.estEnInterieur());
        assertSame(enclos, bonhomme.getLocalisation());
        assertEquals(10, bonhomme.getFraicheur());

        for (int attendue = 9; attendue >= 1; attendue--) {
            assertDoesNotThrow(bonhomme::seReposer);
            assertEquals(attendue, bonhomme.getFraicheur());
            assertTrue(bonhomme.isEnVie());
            assertTrue(bonhomme.isEnRepos());
            assertSame(enclos, bonhomme.getLocalisation());
        }

        assertDoesNotThrow(bonhomme::seReposer);

        assertEquals(0, bonhomme.getFraicheur());
        assertFalse(bonhomme.isEnVie());
        assertFalse(bonhomme.estEnInterieur());
        assertNull(bonhomme.getLocalisation());
        assertFalse(enclos.getPersonnages().contains(bonhomme));

        assertThrows(IllegalStateException.class, bonhomme::seReposer);
        assertThrows(IllegalStateException.class, bonhomme::seMettreEnActivite);
    }

    @Test
    void bonhommeDeNeigeRecupereSaFraicheurEnExterieurAvecPlafondADix() {
        EcoleMagie ecole = new EcoleMagie();
        ecole.ouvrir();
        BonhommeDeNeige bonhomme = new BonhommeDeNeige("Flocon", Sexe.AUTRE, 3, 0, 0, 0, false);

        bonhomme.seDeplacer(ecole);
        bonhomme.agirEnEtreFantastique();
        bonhomme.agirEnEtreFantastique();
        assertEquals(8, bonhomme.getFraicheur());

        bonhomme.seDeplacer(null);
        assertFalse(bonhomme.estEnInterieur());

        bonhomme.agirEnEtreFantastique();
        assertEquals(9, bonhomme.getFraicheur());
        bonhomme.agirEnEtreFantastique();
        assertEquals(10, bonhomme.getFraicheur());
        bonhomme.agirEnEtreFantastique();
        assertEquals(10, bonhomme.getFraicheur());
    }

    @Test
    void actionsDesSousClassesTuentSansExceptionQuandFaimOuFatigueAtteintCent() {
        Lutin lutinFatigue = new Lutin("LF", Sexe.HOMME, 30, 0, 90, 10, false);
        assertDoesNotThrow(lutinFatigue::travailler);
        assertFalse(lutinFatigue.isEnVie());
        assertEquals(100, lutinFatigue.getIndicateurFatigue());
        assertThrows(IllegalStateException.class, lutinFatigue::travailler);

        ElfePostier elfe = new ElfePostier("EF", Sexe.AUTRE, 25, 95, 90, 10, false);
        assertDoesNotThrow(elfe::travailler);
        assertFalse(elfe.isEnVie());
        assertEquals(100, elfe.getIndicateurFatigue());
        assertThrows(IllegalStateException.class, elfe::travailler);

        EnfantVisiteur enfant = new EnfantVisiteur("EV", Sexe.FEMME, 8, 85, 0, 10, false);
        assertDoesNotThrow(enfant::seDivertir);
        assertFalse(enfant.isEnVie());
        assertEquals(100, enfant.getIndicateurFaim());
        assertThrows(IllegalStateException.class, enfant::seDivertir);

        Lycanthrope lycan = new Lycanthrope("LY", Sexe.HOMME, 40, 75, 10, 10, false);
        assertDoesNotThrow(lycan::agirEnEtreFantastique);
        assertFalse(lycan.isEnVie());
        assertEquals(100, lycan.getIndicateurFaim());
        assertThrows(IllegalStateException.class, lycan::agirEnEtreFantastique);

        BonhommeDeNeige bonhomme = new BonhommeDeNeige("BN", Sexe.AUTRE, 5, 99, 99, 10, false);
        assertDoesNotThrow(bonhomme::agirEnEtreFantastique);
        assertFalse(bonhomme.isEnVie());
        assertEquals(100, bonhomme.getIndicateurFatigue());
        assertThrows(IllegalStateException.class, bonhomme::agirEnEtreFantastique);
    }
}
