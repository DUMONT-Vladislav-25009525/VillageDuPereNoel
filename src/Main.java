import village.MenuPereNoel;
import village.Village;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Village village = new Village("Village du Père Noël", 5000.0, 200, 500, 0);

        if (village.getBatiments().isEmpty()) {
            System.out.println("Le " + village.getNom() + " est prêt !");
            System.out.println("Ajoutez des bâtiments (implémentant village.BatimentSimulable) et des personnages pour lancer la simulation.");
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            MenuPereNoel menu = new MenuPereNoel(scanner, 3);
            village.lancerSimulation(menu);
        }
    }
}
