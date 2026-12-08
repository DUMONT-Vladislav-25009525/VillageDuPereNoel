package batiments;

import batiments.regles.RegleTous;
import org.junit.jupiter.api.Test;
import personnages.humanoides.EnfantVisiteur;
import personnages.Personnage;
import personnages.creatures.Renne;
import personnages.Sexe;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BatimentTest {

    private static Personnage personnage(String nom) {
        return new EnfantVisiteur(nom, Sexe.AUTRE, 10, 0, 0, 0, false, null);
    }

    private static final class TestBatiment extends Batiment {
        private TestBatiment() {
            super(10, 10, List.of(), List.of(new RegleTous()));
        }
    }

    @Test
    void accueillirNecessiteBatimentOuvertEtEnregistrePersonnage() {
        TestBatiment batiment = new TestBatiment();
        Personnage personnage = personnage("A");

        assertEquals("TestBatiment", batiment.getNom());
        assertFalse(batiment.accueillir(personnage));
        batiment.ouvrir();
        assertTrue(batiment.accueillir(personnage));
        assertTrue(batiment.getPersonnages().contains(personnage));
        assertEquals(1, batiment.getNbPersonnages());
        assertTrue(batiment.afficherCaracteristiques().contains("TestBatiment"));
        assertTrue(batiment.retirer(personnage));
    }

    @Test
    void accueilRespecteLaCapaciteMaximale() {
        TestBatiment batiment = new TestBatiment();
        batiment.ouvrir();

        for (int i = 0; i < batiment.getCapaciteAccueil(); i++) {
            assertTrue(batiment.accueillir(personnage("P" + i)));
        }

        assertFalse(batiment.accueillir(personnage("Trop")));
        assertEquals(batiment.getCapaciteAccueil(), batiment.getNbPersonnages());
    }

    @Test
    void affichageContientLesCaracteristiquesDuBatimentEtDeSesOccupants() {
        TestBatiment batiment = new TestBatiment();
        batiment.ouvrir();
        batiment.salir();
        Personnage personnage = new Renne("A", Sexe.FEMME, 8, 2, 3, 4, false, null);
        assertTrue(batiment.accueillir(personnage));

        String affichage = batiment.afficherCaracteristiques();

        assertTrue(affichage.contains("Superficie : 10.0"));
        assertTrue(affichage.contains("Capacité : 10"));
        assertTrue(affichage.contains("Propreté : CORRECT"));
        assertTrue(affichage.contains("Ouvert : oui"));
        assertTrue(affichage.contains("Présents : 1"));
        assertTrue(affichage.contains("nom='A'"));
        assertTrue(affichage.contains("sexe=FEMME"));
        assertTrue(affichage.contains("age=8"));
        assertTrue(affichage.contains("indicateurFaim=2"));
        assertTrue(affichage.contains("indicateurFatigue=3"));
        assertTrue(affichage.contains("indicateurMagie=4"));
        assertEquals(1, batiment.getPersonnages().size());
    }

    @Test
    void transfertRestaurePersonnageSiDestinationRefuse() {
        TestBatiment origine = new TestBatiment();
        TestBatiment destinationFermee = new TestBatiment();
        Personnage personnage = personnage("A");
        origine.ouvrir();
        assertTrue(origine.accueillir(personnage));

        assertFalse(origine.transferer(personnage, destinationFermee));
        assertTrue(origine.getPersonnages().contains(personnage));
        assertTrue(destinationFermee.getPersonnages().isEmpty());
    }

    @Test
    void entretienReussitSeulementSiBatimentEstSaleEtVide() {
        TestBatiment batiment = new TestBatiment();
        assertFalse(batiment.entretenir());

        batiment.salir();
        batiment.salir();
        batiment.ouvrir();
        Personnage personnage = personnage("A");
        assertTrue(batiment.accueillir(personnage));
        assertFalse(batiment.entretenir());

        assertTrue(batiment.quitter(personnage));
        assertTrue(batiment.entretenir());
        assertEquals(Proprete.BON, batiment.getProprete());
    }

}
