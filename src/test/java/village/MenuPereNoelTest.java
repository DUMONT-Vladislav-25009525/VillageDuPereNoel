package village;

import batiments.Proprete;
import batiments.types.Atelier;
import batiments.types.Boutique;
import org.junit.jupiter.api.Test;
import personnages.Sexe;
import personnages.humanoides.Lutin;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class MenuPereNoelTest {

    @Test
    void playTurnSupportsExamineMaintainTransferDisplayAndInvalidInput() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Atelier workshop = new Atelier();
        Boutique dirtyShop = new Boutique();
        workshop.ouvrir();
        dirtyShop.ouvrir();
        dirtyShop.salir();
        dirtyShop.salir();

        village.addBuilding(workshop, "Atelier");
        village.addBuilding(dirtyShop, "Boutique de Jouets");

        Lutin alix = new Lutin("Alix", Sexe.FEMME, 25, 0, 0, 10, false);
        workshop.accueillir(alix);

        // 4 (afficher gratuit), abc (entrée invalide), 1 -> 1 (examiner Atelier),
        // 2 -> 2 (entretenir Boutique), 3 -> 1 -> 1 -> 2 (transférer Alix vers Boutique), 0 (fin)
        String input = "4\nabc\n1\n1\n2\n2\n3\n1\n1\n2\n0\n";
        MenuPereNoel menu = new MenuPereNoel(new Scanner(input), 3);

        assertDoesNotThrow(() -> menu.playTurn(village));
        assertEquals(Proprete.BON, dirtyShop.getProprete());
        assertFalse(workshop.getPersonnages().contains(alix));
        assertTrue(dirtyShop.getPersonnages().contains(alix));
    }
}
