package personnages;

import batiments.types.Atelier;
import batiments.types.Confiserie;
import org.junit.jupiter.api.Test;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.Renne;
import personnages.humanoides.ElfePostier;
import personnages.humanoides.Farce;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;

import static org.junit.jupiter.api.Assertions.*;

class LutinFarceurTest {

    @Test
    void lutinEstNormalParDefautEtChangeEtatEtSonEnDevenantFarceur() {
        Lutin lutin = new Lutin("Farceur", Sexe.HOMME, 45, 0, 0, 20, false);

        assertFalse(lutin.isFarceur());
        assertEquals("J'adore travailler pour le Pere Noël !", lutin.emettreSon());

        lutin.devenirFarceur();
        assertTrue(lutin.isFarceur());
        assertEquals("Niark niark niark, je suis malicieux...", lutin.emettreSon());

        lutin.redevenirNormal();
        assertFalse(lutin.isFarceur());
        assertEquals("J'adore travailler pour le Pere Noël !", lutin.emettreSon());
    }

    @Test
    void faireUneFarceLeveIllegalStateExceptionSiLutinNestPasFarceur() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        Lutin lutin = new Lutin("Lutin", Sexe.AUTRE, 30, 0, 0, 20, false);
        lutin.seDeplacer(confiserie);

        assertThrows(IllegalStateException.class, () -> lutin.faireUneFarce(Farce.YEUX_REMUANTS));

        lutin.devenirFarceur();
        assertDoesNotThrow(() -> lutin.faireUneFarce(Farce.YEUX_REMUANTS));

        lutin.redevenirNormal();
        assertThrows(IllegalStateException.class, () -> lutin.faireUneFarce(Farce.YEUX_REMUANTS));
    }

    @Test
    void faireUneFarceALExterieurNeModifieAucunPersonnage() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();

        Lutin lutinExterieur = new Lutin("LutinExterieur", Sexe.HOMME, 30, 0, 0, 20, false);
        FeeDeNoel feeDansBatiment = new FeeDeNoel("Fee", Sexe.FEMME, 80, 0, 0, 40, false);
        Renne renneExterieur = new Renne("Renne", Sexe.AUTRE, 6, 0, 0, 35, false);

        feeDansBatiment.seDeplacer(confiserie);
        lutinExterieur.devenirFarceur();

        assertDoesNotThrow(() -> lutinExterieur.faireUneFarce(Farce.TYROLIENNE));
        assertEquals(20, lutinExterieur.getIndicateurMagie());
        assertEquals(40, feeDansBatiment.getIndicateurMagie());
        assertEquals(35, renneExterieur.getIndicateurMagie());
    }

    @Test
    void faireUneFarceAugmenteMagieDesAutresHumanoidesEtBaisseCelleDesCreaturesDuMemeBatiment() {
        Confiserie confiserie = new Confiserie();
        Confiserie autreConfiserie = new Confiserie();
        confiserie.ouvrir();
        autreConfiserie.ouvrir();

        Lutin farceur = new Lutin("Farceur", Sexe.HOMME, 40, 0, 0, 30, false);
        Lutin autreLutin = new Lutin("AutreLutin", Sexe.FEMME, 35, 0, 0, 20, false);
        ElfePostier elfe = new ElfePostier("Elfe", Sexe.AUTRE, 50, 0, 0, 10, false);
        Renne renne = new Renne("Renne", Sexe.HOMME, 7, 0, 0, 40, false);
        Lycanthrope lycan = new Lycanthrope("Lycan", Sexe.HOMME, 60, 0, 0, 25, false);
        FeeDeNoel feeAilleurs = new FeeDeNoel("FeeAilleurs", Sexe.FEMME, 90, 0, 0, 50, false);
        Renne renneExterieur = new Renne("RenneExterieur", Sexe.FEMME, 5, 0, 0, 50, false);

        farceur.seDeplacer(confiserie);
        autreLutin.seDeplacer(confiserie);
        elfe.seDeplacer(confiserie);
        renne.seDeplacer(confiserie);
        lycan.seDeplacer(confiserie);
        feeAilleurs.seDeplacer(autreConfiserie);

        farceur.devenirFarceur();
        farceur.faireUneFarce(Farce.PAPIER_TOILETTE_ROULE); // niveau = 15

        assertEquals(30, farceur.getIndicateurMagie());
        assertEquals(35, autreLutin.getIndicateurMagie());
        assertEquals(25, elfe.getIndicateurMagie());
        assertEquals(25, renne.getIndicateurMagie());
        assertEquals(10, lycan.getIndicateurMagie());
        assertEquals(50, feeAilleurs.getIndicateurMagie());
        assertEquals(50, renneExterieur.getIndicateurMagie());
    }

    @Test
    void faireUneFarceBorneLaMagieEntreZeroEtCent() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();

        Lutin farceur = new Lutin("Farceur", Sexe.AUTRE, 40, 0, 0, 50, false);
        FeeDeNoel feeQuasiMax = new FeeDeNoel("Fee", Sexe.FEMME, 100, 0, 0, 92, false);
        Renne renneQuasiZero = new Renne("Renne", Sexe.HOMME, 8, 0, 0, 5, false);

        farceur.seDeplacer(confiserie);
        feeQuasiMax.seDeplacer(confiserie);
        renneQuasiZero.seDeplacer(confiserie);

        farceur.devenirFarceur();
        farceur.faireUneFarce(Farce.TYROLIENNE); // niveau = 20

        assertEquals(50, farceur.getIndicateurMagie());
        assertEquals(100, feeQuasiMax.getIndicateurMagie());
        assertEquals(0, renneQuasiZero.getIndicateurMagie());
    }

    @Test
    void faireUneFarceAvecFarceNulleDansUnBatimentLeveIllegalArgumentException() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();

        Lutin farceur = new Lutin("Farceur", Sexe.AUTRE, 40, 0, 0, 50, false);
        farceur.seDeplacer(confiserie);
        farceur.devenirFarceur();

        assertThrows(IllegalArgumentException.class, () -> farceur.faireUneFarce(null));
    }

    @Test
    void faireUneFarceEnReposLeveIllegalStateException(){
        Lutin lutin = new Lutin("Farceur", Sexe.HOMME, 45, 0, 0, 20, false);
        lutin.devenirFarceur();
        lutin.seReposer();

        assertThrows(IllegalStateException.class, () -> lutin.faireUneFarce(Farce.PAPIER_TOILETTE_ROULE));
    }

    @Test
    void faireUneFarceEnLieuDeTravailNAugmentePasLaMagieDesHumanoides() {
        Lutin lutin = new Lutin("Farceur", Sexe.HOMME, 45, 0, 0, 20, false);
        lutin.devenirFarceur();
        FeeDeNoel fee = new FeeDeNoel("Fee", Sexe.FEMME, 80, 0, 0, 10, false);

        Atelier atelier = new Atelier();
        atelier.ouvrir();
        assertTrue(atelier.accueillir(lutin));
        assertTrue(atelier.accueillir(fee));

        int magieAvantFarce = fee.getIndicateurMagie();
        lutin.faireUneFarce(Farce.LAIT_MAGIQUE);

        assertEquals(magieAvantFarce, fee.getIndicateurMagie());
    }

    @Test
    void farceExposeLesNiveauxAttendus() {
        assertEquals(8, Farce.LAIT_MAGIQUE.getNiveau());
        assertEquals(10, Farce.SOUPE_AU_BAS.getNiveau());
        assertEquals(15, Farce.PAPIER_TOILETTE_ROULE.getNiveau());
        assertEquals(5, Farce.YEUX_REMUANTS.getNiveau());
        assertEquals(20, Farce.TYROLIENNE.getNiveau());
    }

    @Test
    void faireUneFarceRendLeLutinBruyant() {
        Lutin lutin = new Lutin("Fripouille", Sexe.HOMME, 30, 5, 5, 20, false);
        assertEquals(Bruyance.CALME, lutin.getBruyance());

        lutin.devenirFarceur();
        lutin.faireUneFarce(Farce.LAIT_MAGIQUE);

        assertEquals(Bruyance.BRUYANT, lutin.getBruyance());
    }
}
