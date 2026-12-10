package village;

import batiments.types.Atelier;
import batiments.types.Chalet;
import batiments.types.Confiserie;
import org.junit.jupiter.api.Test;
import personnages.Bruyance;
import personnages.RencontreFunebre;
import personnages.Sexe;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SimulationIntegrationTest {

    private static Random randomFixe(double valeur) {
        return new Random() {
            @Override
            public double nextDouble() {
                return valeur;
            }
        };
    }

    @Test
    void bruyanceEtRencontreFunebreImpactentLaMagieEtLaDefaiteDuVillage() {
        Village village = new Village("Pôle Nord", 5000, 200, 300, 40);
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        assertTrue(village.addBuilding(confiserie));

        Lycanthrope lycan = new Lycanthrope("Fenrir", Sexe.HOMME, 45, 0, 0, 10, false);
        Lutin lutin = new Lutin("Alix", Sexe.FEMME, 25, 0, 0, 30, false);
        FeeDeNoel fee = new FeeDeNoel("Clochette", Sexe.FEMME, 80, 0, 0, 95, false);

        lutin.seDeplacer(confiserie);
        fee.seDeplacer(confiserie);
        lycan.seDeplacer(confiserie);

        assertEquals(Bruyance.CALME, lutin.getBruyance());
        assertEquals(135, village.calculateTotalMagic());
        assertFalse(village.isDefeat());

        // Tant que le lutin est calme (proba = 0.35), un tirage à 0.40 le laisse en vie
        RencontreFunebre rencontre = new RencontreFunebre(randomFixe(0.40));
        rencontre.seDerouler(lutin, lycan);
        assertTrue(lutin.isEnVie());

        // En émettant un son, le lutin devient bruyant (proba = 0.45) : le même tirage à 0.40 devient fatal
        lutin.emettreSon();
        assertEquals(Bruyance.BRUYANT, lutin.getBruyance());

        rencontre.seDerouler(lutin, lycan);

        assertFalse(lutin.isEnVie());
        assertFalse(confiserie.getPersonnages().contains(lutin));
        assertEquals(15, fee.getIndicateurMagie());
        assertEquals(10, lycan.getIndicateurMagie());
        assertEquals(25, village.calculateTotalMagic());
        assertTrue(village.isDefeat());
    }

    @Test
    void mortParFaimDansUnBatimentEvinceLePersonnageEtPermetLEntretien() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        confiserie.salir();
        confiserie.salir();

        EnfantVisiteur enfant = new EnfantVisiteur("Léo", Sexe.HOMME, 8, 65, 0, 20, false);
        enfant.seDeplacer(confiserie);
        // Entrée en confiserie : SE_DIVERTIR (+20 faim -> 85) puis SE_RESTAURER (-25 -> 60)
        assertTrue(enfant.isEnVie());
        assertEquals(1, confiserie.getNbPersonnages());
        assertFalse(PereNoel.getInstance().requestMaintenance(confiserie));

        // On amène sa faim à 85 : le prochain tour de simulation exécutera SE_DIVERTIR (+20 -> 100) avant SE_RESTAURER
        enfant.setIndicateurFaim(85);
        assertDoesNotThrow(confiserie::tourDeSimulation);

        assertFalse(enfant.isEnVie());
        assertNull(enfant.getLocalisation());
        assertEquals(0, confiserie.getNbPersonnages());
        assertTrue(PereNoel.getInstance().requestMaintenance(confiserie));
    }

    @Test
    void entreeEnChaletAvecFaimCritiqueTueSansPlanterLaSuiteDesActivites() {
        Chalet chalet = new Chalet();
        chalet.ouvrir();

        EnfantVisiteur enfant = new EnfantVisiteur("Mia", Sexe.FEMME, 9, 85, 10, 10, false);
        assertDoesNotThrow(() -> enfant.seDeplacer(chalet));

        assertFalse(enfant.isEnVie());
        assertNull(enfant.getLocalisation());
        assertTrue(chalet.getPersonnages().isEmpty());
    }

    @Test
    void runRandomEventsSupporteLaMortParFaimOuFatigue() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Atelier atelier = new Atelier();
        atelier.ouvrir();
        village.addBuilding(atelier);

        Lutin lutin = new Lutin("Épuisé", Sexe.AUTRE, 30, 89, 79, 20, false);
        assertTrue(atelier.accueillir(lutin));
        assertTrue(lutin.isEnVie());
        assertEquals(95, lutin.getIndicateurFaim());
        assertEquals(95, lutin.getIndicateurFatigue());

        assertDoesNotThrow(() -> {
            for (int i = 0; i < 20; i++) {
                village.runRandomEvents();
            }
        });
        assertFalse(lutin.isEnVie());
        assertFalse(atelier.getPersonnages().contains(lutin));
    }
}
