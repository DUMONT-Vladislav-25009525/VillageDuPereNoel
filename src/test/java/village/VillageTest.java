package village;

import batiments.Confiserie;
import batiments.EcoleMagie;
import batiments.TourHorloge;
import org.junit.jupiter.api.Test;
import personnages.EnfantVisiteur;
import personnages.FeeDeNoel;
import personnages.Sexe;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.ZoneId;
import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.*;

class VillageTest {

    @Test
    void ecoleDeMagiePeutEtreAjouteeDansVillageDeCapaciteCent() {
        Village village = new Village("Test", 5000, 100, 500, 0);

        assertTrue(village.ajouterBatiment(new EcoleMagie()));
    }

    @Test
    void villageCalculeMagieActuelleEtHorlogeAfficheHeureCourante() {
        Village village = new Village("Test", 5000, 100, 500, 0);
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        assertTrue(village.ajouterBatiment(confiserie));

        EnfantVisiteur enfant = new EnfantVisiteur("E", Sexe.AUTRE, 8, 0, 0, 12, false);
        FeeDeNoel fee = new FeeDeNoel("F", Sexe.AUTRE, 30, 0, 0, 7, false);
        assertTrue(confiserie.accueillir(enfant));
        assertTrue(confiserie.accueillir(fee));
        assertEquals(33, village.calculerMagieTotale());

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream previousOutput = System.out;
        ZonedDateTime before = ZonedDateTime.now(ZoneId.of("UTC")).minusSeconds(1);
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            TourHorloge horloge = TourHorloge.getInstance();
            assertSame(horloge, TourHorloge.getInstance());
            horloge.afficherMagieTotale(village.calculerMagieTotale());
            horloge.donnerHeure();
        } finally {
            System.setOut(previousOutput);
        }

        assertTrue(output.toString(StandardCharsets.UTF_8).contains("33"));
        String prefix = "Heure au village du Père Noël : ";
        String timeText = output.toString(StandardCharsets.UTF_8)
                .substring(output.toString(StandardCharsets.UTF_8).indexOf(prefix) + prefix.length())
                .trim();
        ZonedDateTime displayedTime = ZonedDateTime.parse(timeText);
        ZonedDateTime after = ZonedDateTime.now(ZoneId.of("UTC")).plusSeconds(1);
        assertFalse(displayedTime.isBefore(before));
        assertFalse(displayedTime.isAfter(after));
        enfant.setIndicateurMagie(20);
        assertEquals(47, village.calculerMagieTotale());
    }
}
