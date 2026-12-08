package batiments;

import batiments.types.*;
import org.junit.jupiter.api.Test;
import personnages.*;
import personnages.creatures.BonhommeDeNeige;
import personnages.creatures.EspritDuNord;
import personnages.creatures.Lycanthrope;
import personnages.creatures.Renne;
import personnages.humanoides.ElfePostier;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AdmissionTest {

    private static Lutin personnageLutin(String nom, Sexe sexe) {
        return new Lutin(nom, sexe, 10, 0, 0, 0, false, null);
    }

    private static Renne renne(String nom) {
        return new Renne(nom, Sexe.AUTRE, 5, 0, 0, 0, false, null);
    }

    @Test
    void chaletAdmetMemeSexeHumanoidesSeulement() {
        Chalet chalet = new Chalet();
        chalet.ouvrir();

        assertTrue(chalet.accueillir(personnageLutin("A", Sexe.HOMME)));
        assertFalse(chalet.accueillir(personnageLutin("B", Sexe.FEMME)));
        assertFalse(chalet.accueillir(renne("R")));
    }

    @Test
    void enclosAdmetMemeClasseCreaturesSeulement() {
        Enclos enclos = new Enclos();
        enclos.ouvrir();

        assertTrue(enclos.accueillir(renne("R1")));
        assertTrue(enclos.accueillir(renne("R2")));
        assertFalse(enclos.accueillir(new Lycanthrope("L", Sexe.AUTRE, 40, 0, 0, 0, false, null)));
        assertFalse(enclos.accueillir(personnageLutin("H", Sexe.HOMME)));
    }

    @Test
    void bureauPosteAdmetElfesPostiersSeulement() {
        BureauPoste bureau = new BureauPoste();
        bureau.ouvrir();

        assertTrue(bureau.accueillir(new ElfePostier("E", Sexe.AUTRE, 30, 0, 0, 0, false, null)));
        assertFalse(bureau.accueillir(personnageLutin("L", Sexe.AUTRE)));
        assertFalse(bureau.accueillir(renne("R")));
    }

    @Test
    void atelierAdmetLutinsEtFeesMaisPasLesCreaturesOuLesAutresHumanoides() {
        Atelier atelier = new Atelier();
        atelier.ouvrir();

        assertTrue(atelier.accueillir(personnageLutin("L", Sexe.AUTRE)));
        assertTrue(atelier.accueillir(new FeeDeNoel("F", Sexe.AUTRE, 30, 0, 0, 0, false, null)));
        assertFalse(atelier.accueillir(renne("R")));
        assertFalse(atelier.accueillir(new ElfePostier("E", Sexe.AUTRE, 30, 0, 0, 0, false, null)));
    }

    @Test
    void confiserieAdmetTousLesTypesDePersonnages() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        List<Personnage> personnages = List.of(
                personnageLutin("L", Sexe.AUTRE),
                new ElfePostier("E", Sexe.AUTRE, 30, 0, 0, 0, false, null),
                new FeeDeNoel("F", Sexe.AUTRE, 30, 0, 0, 0, false, null),
                new EnfantVisiteur("V", Sexe.AUTRE, 8, 0, 0, 0, false, null),
                renne("R"),
                new Lycanthrope("Y", Sexe.AUTRE, 40, 0, 0, 0, false, null),
                new BonhommeDeNeige("N", Sexe.AUTRE, 10, 0, 0, 0, false, null),
                new EspritDuNord("S", Sexe.AUTRE, 100, 0, 0, 0, false, null)
        );

        for (Personnage personnage : personnages) {
            assertTrue(confiserie.accueillir(personnage), personnage.getClass().getSimpleName());
        }
    }

    @Test
    void ecoleDeMagieAdmetLesEtresFantastiquesSeulement() {
        EcoleMagie ecole = new EcoleMagie();
        ecole.ouvrir();

        assertTrue(ecole.accueillir(personnageLutin("L", Sexe.AUTRE)));
        assertTrue(ecole.accueillir(new FeeDeNoel("F", Sexe.AUTRE, 30, 0, 0, 0, false, null)));
        assertTrue(ecole.accueillir(new Lycanthrope("Y", Sexe.AUTRE, 40, 0, 0, 0, false, null)));
        assertTrue(ecole.accueillir(new BonhommeDeNeige("N", Sexe.AUTRE, 10, 0, 0, 0, false, null)));
        assertTrue(ecole.accueillir(new EspritDuNord("S", Sexe.AUTRE, 100, 0, 0, 0, false, null)));
        assertFalse(ecole.accueillir(renne("R")));
        assertFalse(ecole.accueillir(new ElfePostier("E", Sexe.AUTRE, 30, 0, 0, 0, false, null)));
    }

    @Test
    void boutiqueAdmetLesHumanoidesMaisPasLesCreatures() {
        Boutique boutique = new Boutique();
        boutique.ouvrir();

        assertTrue(boutique.accueillir(personnageLutin("L", Sexe.AUTRE)));
        assertTrue(boutique.accueillir(new EnfantVisiteur("V", Sexe.AUTRE, 8, 0, 0, 0, false, null)));
        assertTrue(boutique.accueillir(new FeeDeNoel("F", Sexe.AUTRE, 30, 0, 0, 0, false, null)));
        assertTrue(boutique.accueillir(new ElfePostier("E", Sexe.AUTRE, 30, 0, 0, 0, false, null)));
        assertFalse(boutique.accueillir(renne("R")));
        assertFalse(boutique.accueillir(new Lycanthrope("Y", Sexe.AUTRE, 40, 0, 0, 0, false, null)));
        assertFalse(boutique.accueillir(new BonhommeDeNeige("N", Sexe.AUTRE, 10, 0, 0, 0, false, null)));
        assertFalse(boutique.accueillir(new EspritDuNord("S", Sexe.AUTRE, 100, 0, 0, 0, false, null)));
    }

    @Test
    void aireDeJeuxEstOuverteEtAdmetLesDivertissablesEtLesEtresFantastiques() {
        AireDeJeux aire = new AireDeJeux();

        assertTrue(aire.estOuvert());
        assertTrue(aire.accueillir(new EnfantVisiteur("E", Sexe.AUTRE, 8, 0, 0, 0, false, null)));
        assertTrue(aire.accueillir(new FeeDeNoel("F", Sexe.AUTRE, 30, 0, 0, 0, false, null)));
        assertFalse(aire.accueillir(renne("R")));
    }

    @Test
    void aireDeJeuxSeDegradePlusViteQuUnBatimentOrdinaire() {
        AireDeJeux aire = new AireDeJeux();
        Batiment ordinaire = new Chalet();
        ordinaire.ouvrir();

        assertTrue(aire.accueillir(new EnfantVisiteur("E1", Sexe.AUTRE, 8, 0, 0, 0, false, null)));
        assertTrue(ordinaire.accueillir(personnageLutin("L", Sexe.AUTRE)));
        assertEquals(Proprete.CORRECT, aire.getProprete());
        assertEquals(Proprete.BON, ordinaire.getProprete());
    }

    @Test
    void lesBatimentsSontFermesParDefautSaufMentionContraire() {
        assertFalse(new Atelier().estOuvert());
        assertFalse(new Boutique().estOuvert());
        assertFalse(new BureauPoste().estOuvert());
        assertFalse(new Chalet().estOuvert());
        assertFalse(new Confiserie().estOuvert());
        assertFalse(new EcoleMagie().estOuvert());
        assertFalse(new Enclos().estOuvert());
        assertTrue(new Enclos(true).estOuvert());
        assertTrue(new AireDeJeux().estOuvert());

        assertFalse(MaisonPereNoel.getInstance().estOuvert());
        assertFalse(TourHorloge.getInstance().estOuvert());
        assertFalse(new Reserve().estOuvert());
    }

    @Test
    void maisonEtTourSontUniquesEtNePeuventAccueillirPersonne() {
        MaisonPereNoel maison = MaisonPereNoel.getInstance();
        TourHorloge tour = TourHorloge.getInstance();

        assertSame(maison, MaisonPereNoel.getInstance());
        assertSame(tour, TourHorloge.getInstance());
        assertEquals(0, maison.getCapaciteAccueil());
        assertEquals(0, tour.getCapaciteAccueil());

        maison.ouvrir();
        tour.ouvrir();
        assertFalse(maison.accueillir(personnageLutin("L", Sexe.AUTRE)));
        assertFalse(tour.accueillir(personnageLutin("T", Sexe.AUTRE)));
        assertTrue(maison.getPersonnages().isEmpty());
        assertTrue(tour.getPersonnages().isEmpty());

        Enclos enclosOuvert = new Enclos(true);
        assertTrue(enclosOuvert.accueillir(renne("R")));
    }

    @Test
    void reserveNeSeDegradePas() {
        Reserve reserve = new Reserve();

        reserve.degraderProprete();
        reserve.salir();
        assertEquals(Proprete.BON, reserve.getProprete());
        assertTrue(reserve.estReserve());
    }

    @Test
    void reserveNePeutAccueillirAucunPersonnage() {
        Reserve reserve = new Reserve();
        reserve.ouvrir();

        assertFalse(reserve.accueillir(personnageLutin("L", Sexe.AUTRE)));
        assertTrue(reserve.getPersonnages().isEmpty());
    }

}
