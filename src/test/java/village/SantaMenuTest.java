package village;

import buildings.Cleanliness;
import buildings.types.Workshop;
import buildings.types.Shop;
import org.junit.jupiter.api.Test;
import characters.Gender;
import characters.humanoids.Elf;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class SantaMenuTest {

    @Test
    void playTurnSupportsExamineMaintainTransferDisplayAndInvalidInput() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Workshop workshop = new Workshop();
        Shop dirtyShop = new Shop();
        workshop.open();
        dirtyShop.open();
        dirtyShop.dirty();
        dirtyShop.dirty();

        village.addBuilding(workshop, "Atelier");
        village.addBuilding(dirtyShop, "Boutique de Jouets");

        Elf alix = new Elf("Alix", Gender.FEMALE, 25, 0, 0, 10, false);
        workshop.welcome(alix);

        // 4 (afficher gratuit), abc (entrée invalide), 1 -> 1 (examiner Atelier),
        // 2 -> 2 (entretenir Boutique), 3 -> 1 -> 1 -> 2 (transférer Alix vers Boutique), 0 (fin)
        String input = "4\nabc\n1\n1\n2\n2\n3\n1\n1\n2\n0\n";
        SantaMenu menu = new SantaMenu(new Scanner(input), 3);

        assertDoesNotThrow(() -> menu.playTurn(village));
        assertEquals(Cleanliness.GOOD, dirtyShop.getCleanliness());
        assertFalse(workshop.getCharacters().contains(alix));
        assertTrue(dirtyShop.getCharacters().contains(alix));
    }
}
