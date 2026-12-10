import batiments.types.*;
import personnages.Nourriture;
import personnages.Sexe;
import personnages.creatures.BonhommeDeNeige;
import personnages.creatures.EspritDuNord;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.Renne;
import personnages.humanoides.ElfePostier;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;
import village.MenuPereNoel;
import village.Village;
import village.VillageFrame;

import javax.swing.SwingUtilities;
import java.awt.GraphicsEnvironment;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Village village = new Village("Village du Père Noël", 5000.0, 250, 500, 50, 24  );

        MaisonPereNoel house = MaisonPereNoel.getInstance();
        TourHorloge clockTower = TourHorloge.getInstance();
        Reserve storage = new Reserve();
        storage.reapprovisionner(Nourriture.BISCUITS, 30);
        storage.reapprovisionner(Nourriture.CHOCOLAT_CHAUD, 20);

        Atelier workshop = new Atelier();
        BureauPoste postOffice = new BureauPoste();
        Chalet chaletZom = new Chalet();
        Chalet chaletFem = new Chalet();
        Confiserie candyShop = new Confiserie();
        Boutique toyShop = new Boutique();
        EcoleMagie magicSchool = new EcoleMagie();
        AireDeJeux playground = new AireDeJeux();
        Enclos reindeerEnclosure = new Enclos(true);
        Enclos wolfEnclosure = new Enclos(true);

        workshop.ouvrir();
        postOffice.ouvrir();
        chaletZom.ouvrir();
        chaletFem.ouvrir();
        candyShop.ouvrir();
        toyShop.ouvrir();
        magicSchool.ouvrir();
        playground.ouvrir();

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

        workshop.accueillir(new Lutin("Alix", Sexe.FEMME, 30, 10, 10, 5, false));
        workshop.accueillir(new Lutin("Balthazar", Sexe.HOMME, 45, 15, 15, 5, false));
        workshop.accueillir(new FeeDeNoel("Clochette", Sexe.FEMME, 120, 5, 10, 5, false));
        postOffice.accueillir(new ElfePostier("Facto", Sexe.HOMME, 35, 10, 15, 5, false));
        toyShop.accueillir(new EnfantVisiteur("Léo", Sexe.HOMME, 8, 10, 5, 5, false));
        reindeerEnclosure.accueillir(new Renne("Rudolph", Sexe.HOMME, 6, 10, 10, 10, false));
        wolfEnclosure.accueillir(new Lycanthrope("Fenrir", Sexe.HOMME, 40, 15, 10, 10, false));
        playground.accueillir(new BonhommeDeNeige("Olaf", Sexe.AUTRE, 3, 0, 5, 5, false));
        magicSchool.accueillir(new EspritDuNord("Boréal", Sexe.AUTRE, 300, 5, 5, 10, false));

        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("Mode graphique indisponible (headless), bascule en mode console.");
            try (Scanner scanner = new Scanner(System.in)) {
                MenuPereNoel menu = new MenuPereNoel(scanner, 3);
                village.startSimulation(menu);
            }
        } else {
            SwingUtilities.invokeLater(() -> new VillageFrame(village, 3).setVisible(true));
        }
    }
}
