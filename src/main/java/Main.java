import village.MenuPereNoel;
import village.Village;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Village village = new Village("Village du Père Noël", 5000.0, 200, 500, 0);

        if (village.getBuildings().isEmpty()) {
            System.out.println("Le " + village.getName() + " est prêt !");
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            MenuPereNoel menu = new MenuPereNoel(scanner, 3);
            village.startSimulation(menu);
        }
    }
}
