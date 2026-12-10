import buildings.types.*;
import characters.Food;
import characters.Gender;
import characters.creatures.Snowman;
import characters.creatures.NorthSpirit;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.Reindeer;
import characters.humanoids.PostmanElf;
import characters.humanoids.VisitingChild;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;
import village.SantaMenu;
import village.Village;
import village.VillageFrame;

import javax.swing.SwingUtilities;
import java.awt.GraphicsEnvironment;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("Mode graphique indisponible (headless), bascule en mode console.");
            try (Scanner scanner = new Scanner(System.in)) {
                SantaMenu menu = new SantaMenu(scanner, 3);
                createDefaultVillage().startSimulation(menu);
            }
        } else {
            launchGui();
        }
    }

    public static void launchGui() {
        SwingUtilities.invokeLater(() -> new VillageFrame(createDefaultVillage(), 3, Main::launchGui).setVisible(true));
    }

    private static Village createDefaultVillage() {
        Village village = new Village("Village du Père Noël", 5000.0, 250, 280, 50, 24);

        SantaHouse house = SantaHouse.getInstance();
        ClockTower clockTower = ClockTower.getInstance();
        Storage storage = new Storage();
        storage.restock(Food.COOKIES, 30);
        storage.restock(Food.HOT_CHOCOLATE, 20);

        Workshop workshop = new Workshop();
        PostOffice postOffice = new PostOffice();
        Chalet chaletZom = new Chalet();
        Chalet chaletFem = new Chalet();
        CandyShop candyShop = new CandyShop();
        Shop toyShop = new Shop();
        MagicSchool magicSchool = new MagicSchool();
        Playground playground = new Playground();
        Enclosure reindeerEnclosure = new Enclosure(true);
        Enclosure wolfEnclosure = new Enclosure(true);

        workshop.open();
        postOffice.open();
        chaletZom.open();
        chaletFem.open();
        candyShop.open();
        toyShop.open();
        magicSchool.open();
        playground.open();

        village.addBuilding(house, "Maison du Père Noël");
        village.addBuilding(clockTower, "Tour de l'Horloge");
        village.addBuilding(storage, "Réserve");
        village.addBuilding(workshop, "Atelier");
        village.addBuilding(postOffice, "Bureau de Poste");
        village.addBuilding(chaletZom, "Chalet Hommes");
        village.addBuilding(chaletFem, "Chalet Femmes");
        village.addBuilding(candyShop, "Confiserie");
        village.addBuilding(toyShop, "Boutique de Jouets");
        village.addBuilding(magicSchool, "École de Magie");
        village.addBuilding(playground, "Aire de Jeux");
        village.addBuilding(reindeerEnclosure, "Enclos des Rennes");
        village.addBuilding(wolfEnclosure, "Enclos des Loups");

        workshop.welcome(new Elf("Alix", Gender.FEMALE, 30, 10, 10, 5, false));
        workshop.welcome(new Elf("Balthazar", Gender.MALE, 45, 15, 15, 5, false));
        workshop.welcome(new ChristmasFairy("Clochette", Gender.FEMALE, 120, 5, 10, 5, false));
        postOffice.welcome(new PostmanElf("Facto", Gender.MALE, 35, 10, 15, 5, false));
        toyShop.welcome(new VisitingChild("Léo", Gender.MALE, 8, 10, 5, 5, false));
        reindeerEnclosure.welcome(new Reindeer("Rudolph", Gender.MALE, 6, 10, 10, 10, false));
        wolfEnclosure.welcome(new Werewolf("Fenrir", Gender.MALE, 40, 15, 10, 10, false));
        playground.welcome(new Snowman("Olaf", Gender.OTHER, 3, 0, 5, 5, false));
        magicSchool.welcome(new NorthSpirit("Boréal", Gender.OTHER, 300, 5, 5, 10, false));
        return village;
    }
}
