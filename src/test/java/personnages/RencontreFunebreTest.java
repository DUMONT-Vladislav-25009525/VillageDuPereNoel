package personnages;

import batiments.types.Confiserie;
import org.junit.jupiter.api.Test;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.Renne;
import personnages.humanoides.ElfePostier;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class RencontreFunebreTest {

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
        RencontreFunebre rencontre = new RencontreFunebre();
        assertNotNull(rencontre);
    }

    @Test
    void seDeroulerValideLesPreconditions() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();

        Renne renne = new Renne("Renne", Sexe.HOMME, 8, 0, 0, 10, false);
        Lutin lutin = new Lutin("Lutin", Sexe.FEMME, 20, 0, 0, 10, false);
        RencontreFunebre toujoursDevore = new RencontreFunebre(randomFixe(0.0));

        assertThrows(IllegalArgumentException.class, () -> toujoursDevore.seDerouler(null, renne));
        assertThrows(IllegalArgumentException.class, () -> toujoursDevore.seDerouler(lutin, null));

        lutin.seDeplacer(confiserie);
        assertThrows(IllegalStateException.class, () -> toujoursDevore.seDerouler(lutin, renne));

        renne.seDeplacer(confiserie);
        renne.seReposer();
        assertThrows(IllegalStateException.class, () -> toujoursDevore.seDerouler(lutin, renne));
        assertTrue(lutin.isEnVie());

        renne.seMettreEnActivite();
        lutin.mourir();
        assertThrows(IllegalStateException.class, () -> toujoursDevore.seDerouler(lutin, renne));

        Lutin autre = new Lutin("Autre", Sexe.AUTRE, 20, 0, 0, 10, false);
        autre.seDeplacer(confiserie);
        renne.mourir();
        assertThrows(IllegalStateException.class, () -> toujoursDevore.seDerouler(autre, renne));
    }

    @Test
    void probabiliteDeBasePourCreatureNonLycanthropeEtHumanoideCalmeEveillé() {
        Renne renne = new Renne("Renne", Sexe.AUTRE, 6, 0, 0, 10, false);

        Lutin survit = new Lutin("Survie", Sexe.HOMME, 20, 0, 0, 10, false);
        new RencontreFunebre(randomFixe(0.15)).seDerouler(survit, renne);
        assertTrue(survit.isEnVie());

        Lutin meurt = new Lutin("Mort", Sexe.HOMME, 20, 0, 0, 10, false);
        new RencontreFunebre(randomFixe(0.1499)).seDerouler(meurt, renne);
        assertFalse(meurt.isEnVie());
    }

    @Test
    void probabiliteAugmenteSiHumanoideEstBruyant() {
        Renne renne = new Renne("Renne", Sexe.AUTRE, 6, 0, 0, 10, false);

        Lutin survit = new Lutin("Survie", Sexe.HOMME, 20, 0, 0, 10, false);
        survit.etreBruyant();
        new RencontreFunebre(randomFixe(0.25)).seDerouler(survit, renne);
        assertTrue(survit.isEnVie());

        Lutin meurt = new Lutin("Mort", Sexe.HOMME, 20, 0, 0, 10, false);
        meurt.etreBruyant();
        new RencontreFunebre(randomFixe(0.2499)).seDerouler(meurt, renne);
        assertFalse(meurt.isEnVie());
    }

    @Test
    void probabiliteAugmenteSiHumanoideEstEnReposSansCumulerLeBruit() {
        Renne renne = new Renne("Renne", Sexe.AUTRE, 6, 0, 0, 10, false);

        Lutin survit = new Lutin("Survie", Sexe.HOMME, 20, 0, 0, 10, true);
        survit.setBruyance(Bruyance.BRUYANT);
        new RencontreFunebre(randomFixe(0.50)).seDerouler(survit, renne);
        assertTrue(survit.isEnVie());

        Lutin meurt = new Lutin("Mort", Sexe.HOMME, 20, 0, 0, 10, true);
        new RencontreFunebre(randomFixe(0.4999)).seDerouler(meurt, renne);
        assertFalse(meurt.isEnVie());
    }

    @Test
    void probabiliteCumuleBonusLycanthropeAvecCalmeBruitOuRepos() {
        Lycanthrope lycan = new Lycanthrope("Lycan", Sexe.HOMME, 40, 0, 0, 20, false);

        // Calme éveillé + Lycanthrope = 0.15 + 0.20 = 0.35
        Lutin calmeSurvit = new Lutin("CalmeSurvit", Sexe.AUTRE, 20, 0, 0, 10, false);
        new RencontreFunebre(randomFixe(0.35)).seDerouler(calmeSurvit, lycan);
        assertTrue(calmeSurvit.isEnVie());

        Lutin calmeMeurt = new Lutin("CalmeMeurt", Sexe.AUTRE, 20, 0, 0, 10, false);
        new RencontreFunebre(randomFixe(0.3499)).seDerouler(calmeMeurt, lycan);
        assertFalse(calmeMeurt.isEnVie());

        // Bruyant + Lycanthrope = 0.15 + 0.10 + 0.20 = 0.45
        Lutin bruyantSurvit = new Lutin("BruyantSurvit", Sexe.AUTRE, 20, 0, 0, 10, false);
        bruyantSurvit.etreBruyant();
        new RencontreFunebre(randomFixe(0.45)).seDerouler(bruyantSurvit, lycan);
        assertTrue(bruyantSurvit.isEnVie());

        Lutin bruyantMeurt = new Lutin("BruyantMeurt", Sexe.AUTRE, 20, 0, 0, 10, false);
        bruyantMeurt.etreBruyant();
        new RencontreFunebre(randomFixe(0.4499)).seDerouler(bruyantMeurt, lycan);
        assertFalse(bruyantMeurt.isEnVie());

        // En repos + Lycanthrope = 0.15 + 0.35 + 0.20 = 0.70
        Lutin reposSurvit = new Lutin("ReposSurvit", Sexe.AUTRE, 20, 0, 0, 10, true);
        new RencontreFunebre(randomFixe(0.70)).seDerouler(reposSurvit, lycan);
        assertTrue(reposSurvit.isEnVie());

        Lutin reposMeurt = new Lutin("ReposMeurt", Sexe.AUTRE, 20, 0, 0, 10, true);
        new RencontreFunebre(randomFixe(0.6999)).seDerouler(reposMeurt, lycan);
        assertFalse(reposMeurt.isEnVie());
    }

    @Test
    void devorationDansUnBatimentEffraieUniquementLesAutresHumanoidesDuMemeBatiment() {
        Confiserie confiserie = new Confiserie();
        Confiserie autreConfiserie = new Confiserie();
        confiserie.ouvrir();
        autreConfiserie.ouvrir();

        Lycanthrope lycan = new Lycanthrope("Lycan", Sexe.HOMME, 40, 0, 0, 50, false);
        Renne renneTemoin = new Renne("Renne", Sexe.FEMME, 6, 0, 0, 60, false);
        Lutin victime = new Lutin("Victime", Sexe.HOMME, 25, 0, 0, 40, false);
        FeeDeNoel feeTemoin = new FeeDeNoel("Fee", Sexe.FEMME, 80, 0, 0, 90, false);
        ElfePostier elfeTemoin = new ElfePostier("Elfe", Sexe.AUTRE, 30, 0, 0, 30, false);
        EnfantVisiteur enfantExterieur = new EnfantVisiteur("Exterieur", Sexe.AUTRE, 8, 0, 0, 50, false);
        Lutin lutinAilleurs = new Lutin("Ailleurs", Sexe.FEMME, 20, 0, 0, 50, false);

        lycan.seDeplacer(confiserie);
        renneTemoin.seDeplacer(confiserie);
        victime.seDeplacer(confiserie);
        feeTemoin.seDeplacer(confiserie);
        elfeTemoin.seDeplacer(confiserie);
        lutinAilleurs.seDeplacer(autreConfiserie);

        new RencontreFunebre(randomFixe(0.0)).seDerouler(victime, lycan);

        assertFalse(victime.isEnVie());
        assertNull(victime.getLocalisation());
        assertFalse(confiserie.getPersonnages().contains(victime));

        assertEquals(10, feeTemoin.getIndicateurMagie());
        assertEquals(0, elfeTemoin.getIndicateurMagie());
        assertEquals(50, lycan.getIndicateurMagie());
        assertEquals(60, renneTemoin.getIndicateurMagie());
        assertEquals(50, enfantExterieur.getIndicateurMagie());
        assertEquals(50, lutinAilleurs.getIndicateurMagie());
    }

    @Test
    void rencontreALExterieurSansEchecOuSansDevorationNeReduitPasLaMagie() {
        Lycanthrope lycan = new Lycanthrope("Lycan", Sexe.HOMME, 40, 0, 0, 50, false);
        Lutin victime = new Lutin("Victime", Sexe.HOMME, 25, 0, 0, 40, false);
        Lutin passantExterieur = new Lutin("Passant", Sexe.FEMME, 25, 0, 0, 75, false);

        new RencontreFunebre(randomFixe(0.90)).seDerouler(victime, lycan);
        assertTrue(victime.isEnVie());
        assertEquals(40, victime.getIndicateurMagie());
        assertEquals(75, passantExterieur.getIndicateurMagie());

        new RencontreFunebre(randomFixe(0.10)).seDerouler(victime, lycan);
        assertFalse(victime.isEnVie());
        assertEquals(75, passantExterieur.getIndicateurMagie());
    }
}
