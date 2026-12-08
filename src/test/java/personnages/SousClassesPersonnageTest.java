package personnages;

import org.junit.jupiter.api.Test;
import personnages.creatures.BonhommeDeNeige;
import personnages.creatures.EspritDuNord;
import personnages.creatures.Lycanthrope;
import personnages.creatures.Renne;
import personnages.humanoides.ElfePostier;
import personnages.humanoides.EnfantVisiteur;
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
        FeeDeNoel fee = new FeeDeNoel("F", Sexe.FEMME, 120, 95, 98, 90, false);

        assertEquals("Noël c'est vraiment magique !", fee.emettreSon());

        fee.agirEnEtreFantastique();
        assertEquals(100, fee.getIndicateurMagie());
        assertEquals(100, fee.getIndicateurFaim());
        assertEquals(100, fee.getIndicateurFatigue());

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
        assertEquals("Je fais le loup très méchant.", lycan.emettreSon());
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
}
