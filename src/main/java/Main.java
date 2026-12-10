import buildings.Building;
import buildings.types.*;
import characters.Food;
import characters.Gender;
import characters.Npc;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/** Represents Main in the Santa's Village simulation. */
public class Main {
    /** Executes main. */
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

    /** Executes launchGui. */
    public static void launchGui() {
        SwingUtilities.invokeLater(() -> new VillageFrame(createDefaultVillage(), 3, Main::launchGui).setVisible(true));
    }

    /** Executes createDefaultVillage. */
    public static Village createDefaultVillage() {
        Random rng = new Random();
        int goal = 400 + rng.nextInt(100);
        Village village = new Village("Village du Père Noël", 5000.0, 250, goal, 50, 24);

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

        List<Building> candidates = new ArrayList<>(List.of(
                candyShop, chaletZom, chaletFem, playground,
                workshop, postOffice, toyShop, magicSchool
        ));

        placeRandomly(new Elf("Alix", Gender.FEMALE, 30, 5 + rng.nextInt(31), 5 + rng.nextInt(31), 2 + rng.nextInt(11), false), candidates, rng);
        placeRandomly(new Elf("Balthazar", Gender.MALE, 45, 5 + rng.nextInt(31), 5 + rng.nextInt(31), 2 + rng.nextInt(11), false), candidates, rng);
        placeRandomly(new ChristmasFairy("Clochette", Gender.FEMALE, 120, 5 + rng.nextInt(31), 5 + rng.nextInt(31), 2 + rng.nextInt(11), false), candidates, rng);
        placeRandomly(new PostmanElf("Facto", Gender.MALE, 35, 5 + rng.nextInt(31), 5 + rng.nextInt(31), 2 + rng.nextInt(11), false), candidates, rng);
        placeRandomly(new VisitingChild("Léo", Gender.MALE, 8, 5 + rng.nextInt(31), 5 + rng.nextInt(31), 2 + rng.nextInt(11), false), candidates, rng);
        placeRandomly(new Reindeer("Rudolph", Gender.MALE, 6, 5 + rng.nextInt(31), 5 + rng.nextInt(31), 5 + rng.nextInt(10), false), List.of(reindeerEnclosure), rng);
        placeRandomly(new Werewolf("Fenrir", Gender.MALE, 40, 5 + rng.nextInt(31), 5 + rng.nextInt(31), 5 + rng.nextInt(10), false), List.of(wolfEnclosure), rng);
        placeRandomly(new Snowman("Olaf", Gender.OTHER, 3, 0, 5 + rng.nextInt(25), 2 + rng.nextInt(11), false), candidates, rng);
        placeRandomly(new NorthSpirit("Boréal", Gender.OTHER, 300, 5 + rng.nextInt(31), 5 + rng.nextInt(31), 5 + rng.nextInt(11), false), candidates, rng);
        return village;
    }

    private static void placeRandomly(Npc npc, List<Building> candidates, Random rng) {
        List<Building> shuffled = new ArrayList<>(candidates);
        Collections.shuffle(shuffled, rng);
        for (Building b : shuffled) {
            if (b.canWelcome(npc) && b.welcome(npc)) {
                return;
            }
        }
    }
}
