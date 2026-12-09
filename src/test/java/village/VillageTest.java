package village;

import batiments.types.Atelier;
import batiments.types.Boutique;
import batiments.types.Confiserie;
import org.junit.jupiter.api.Test;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;
import personnages.Sexe;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class VillageTest {

    @Test
    void constructeurRefuseParametresInvalides() {
        assertThrows(IllegalArgumentException.class, () -> new Village("", 1000, 50, 100, 0));
        assertThrows(IllegalArgumentException.class, () -> new Village("Village", 0, 50, 100, 0));
        assertThrows(IllegalArgumentException.class, () -> new Village("Village", 1000, 0, 100, 0));
        assertThrows(IllegalArgumentException.class, () -> new Village("Village", 1000, 50, 100, 100));
        assertThrows(IllegalArgumentException.class, () -> new Village("Village", 1000, 50, 100, 0, 0));
    }

    @Test
    void ajouterBatimentRespecteLimitesEtDoublons() {
        // Un Atelier fait 150.0 / 20 places, une Boutique fait 50.0 / 5 places
        Village village = new Village("Pôle Nord", 160, 22, 200, 0);
        Atelier atelier = new Atelier();
        Boutique boutique = new Boutique();

        assertTrue(village.ajouterBatiment(atelier));
        assertFalse(village.ajouterBatiment(atelier)); // doublon refusé
        assertFalse(village.ajouterBatiment(null));

        // La boutique dépasse la superficie et la capacité restantes
        assertFalse(village.ajouterBatiment(boutique));
        assertEquals(1, village.getBatiments().size());
    }

    @Test
    void calculerMagieTotaleDoublePourEnfantVisiteur() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        village.ajouterBatiment(confiserie);

        EnfantVisiteur enfant = new EnfantVisiteur("Léo", Sexe.HOMME, 8, 0, 0, 12, false);
        FeeDeNoel fee = new FeeDeNoel("Clochette", Sexe.FEMME, 30, 0, 0, 10, false);
        confiserie.accueillir(enfant);
        confiserie.accueillir(fee);

        // accueillir() déclenche une activité sur l'enfant (+40 magie) : on vérifie avec les valeurs actuelles
        int attendu = enfant.getIndicateurMagie() * 2 + fee.getIndicateurMagie();
        assertEquals(2, village.getNombrePersonnages());
        assertEquals(attendu, village.calculerMagieTotale());
    }

    @Test
    void detecteVictoireEtDefaiteSelonSeuils() {
        Village village = new Village("Pôle Nord", 5000, 200, 50, 5);
        Atelier atelier = new Atelier();
        atelier.ouvrir();
        village.ajouterBatiment(atelier);

        Lutin lutin = new Lutin("Alix", Sexe.FEMME, 25, 0, 0, 10, false);
        atelier.accueillir(lutin);

        // Entre 5 et 50 -> partie en cours
        lutin.setIndicateurMagie(20);
        assertFalse(village.estVictoire());
        assertFalse(village.estDefaite());
        assertFalse(village.estPartieTerminee());

        // >= 50 -> victoire
        lutin.setIndicateurMagie(50);
        assertTrue(village.estVictoire());
        assertTrue(village.estPartieTerminee());

        // <= 5 -> défaite
        lutin.setIndicateurMagie(5);
        assertTrue(village.estDefaite());
        assertTrue(village.estPartieTerminee());
    }

    @Test
    void lancerSimulationSarreteGraceAToursMax() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0, 1);
        Atelier atelier = new Atelier();
        atelier.ouvrir();
        village.ajouterBatiment(atelier);

        Lutin lutin = new Lutin("Alix", Sexe.FEMME, 25, 0, 0, 20, false);
        atelier.accueillir(lutin);

        MenuPereNoel menu = new MenuPereNoel(new Scanner("0\n"), 2);
        assertDoesNotThrow(() -> village.lancerSimulation(menu));
    }
}
