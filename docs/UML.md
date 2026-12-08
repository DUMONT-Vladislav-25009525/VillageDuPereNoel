# Diagrammes UML — Village du Père Noël

Ce document regroupe les diagrammes UML à jour du projet :
- Package `personnages` (état actuel sur `main` + PR #9)
- Package `village` (`PereNoel`, `Village`, `MenuPereNoel`, `BatimentSimulable`, `Main`) — également éditable dans [uml-village.drawio](uml-village.drawio).

---

## 1. UML du package `personnages` (état actuel)

```mermaid
classDiagram
    class Sexe {
        <<enumeration>>
        HOMME
        FEMME
        AUTRE
    }

    class Nourriture {
        <<enumeration>>
        BISCUITS
        CHOCOLAT_CHAUD
        GUIMAUVES
        GRUAU_D_AVOINE
        BONBONS
        SUCRE_D_ORGE
        -final String nom
        -final int valeurNutritive
        +getNom() String
        +getValeurNutritive() int
    }

    class Travailleur {
        <<interface>>
        +travailler() void
    }

    class Divertissable {
        <<interface>>
        +seDivertir() void
    }

    class EtreFantastique {
        <<interface>>
        +etreFantastique() void
    }

    class Personnage {
        <<abstract>>
        -String nom
        -Sexe sexe
        -int age
        -int indicateurFaim
        -int indicateurFatigue
        -int indicateurMagie
        +emettreSon()* String
        +seDeplacer() void
        +seRestaurer(Nourriture nourriture) void
        +seReposer() void
        +seMettreEnActivite() void
        +augmenterMagie(int i) void
        +baisserMagie(int i) void
        +toString() String
    }

    class Humanoide {
        <<abstract>>
    }

    class Creature {
        <<abstract>>
    }

    class Lutin {
        +emettreSon() String
    }
    class ElfePostier {
        +emettreSon() String
    }
    class FeeDeNoel {
        +emettreSon() String
    }
    class EnfantVisiteur {
        +emettreSon() String
    }
    class Renne {
        +emettreSon() String
    }
    class Lycanthrope {
        +emettreSon() String
    }
    class BonhommeDeNeige {
        +emettreSon() String
    }
    class EspritDuNord {
        +emettreSon() String
    }

    Personnage --> Sexe
    Personnage ..> Nourriture : seRestaurer
    Personnage <|-- Humanoide
    Personnage <|-- Creature

    Humanoide <|-- Lutin
    Humanoide <|-- ElfePostier
    Humanoide <|-- FeeDeNoel
    Humanoide <|-- EnfantVisiteur

    Creature <|-- Renne
    Creature <|-- Lycanthrope
    Creature <|-- BonhommeDeNeige
    Creature <|-- EspritDuNord

    Travailleur <|.. Lutin
    Travailleur <|.. ElfePostier
    Travailleur <|.. FeeDeNoel

    Divertissable <|.. Lutin
    Divertissable <|.. EnfantVisiteur

    EtreFantastique <|.. Lutin
    EtreFantastique <|.. FeeDeNoel
    EtreFantastique <|.. Lycanthrope
    EtreFantastique <|.. BonhommeDeNeige
    EtreFantastique <|.. EspritDuNord
```

---

## 2. UML du package `village`

```mermaid
classDiagram
    class Main {
        +main(String[] args)$ void
    }

    class Batiment {
        <<abstract / package batiments>>
        +getSuperficie() double
        +getCapaciteAccueil() int
        +getPersonnages() List~Personnage~
        +afficher() void
        +accueillir(Personnage p) boolean
        +quitter(Personnage p) boolean
        +transferer(Personnage p, Batiment dest) boolean
        +entretenir() boolean
        +salir() void
        +tourDeSimulation() void
    }

    class PereNoel {
        <<Singleton>>
        -final PereNoel instance$
        -PereNoel()
        +getInstance()$ PereNoel
        +examinerBatiment(Batiment b) void
        +demanderEntretien(Batiment b) boolean
        +transfererPersonnage(Personnage p, Batiment origine, Batiment destination) boolean
    }

    class MenuPereNoel {
        -final Scanner scanner
        -final int actionsMaxParTour
        +MenuPereNoel(Scanner scanner, int actionsMaxParTour)
        +getActionsMaxParTour() int
        +jouerTour(Village village) void
        -choisirBatiment(Village village, String message) Batiment
        -choisirPersonnage(Batiment batiment) Personnage
        -lireEntier() int
    }

    class Village {
        -final String nom
        -final PereNoel pereNoel
        -final double superficieMaximale
        -final int capaciteAccueilMaximale
        -final List~Batiment~ batiments
        -final int seuilVictoire
        -final int seuilDefaite
        -final int toursMax
        -final Random random
        +Village(String nom, double superficieMaximale, int capaciteAccueilMaximale, int seuilVictoire, int seuilDefaite)
        +Village(String nom, double superficieMaximale, int capaciteAccueilMaximale, int seuilVictoire, int seuilDefaite, int toursMax)
        +ajouterBatiment(Batiment b) boolean
        +getBatiments() List~Batiment~
        +getPereNoel() PereNoel
        +getToursMax() int
        +getNombrePersonnages() int
        +afficherNombrePersonnages() void
        +afficherPersonnagesDeTousLesBatiments() void
        +calculerMagieTotale() int
        +executerEvenementsAleatoires() void
        +estVictoire() boolean
        +estDefaite() boolean
        +estPartieTerminee() boolean
        +lancerSimulation(MenuPereNoel menu) void
        -rencontreFunebre(Batiment b) void
    }

    Main ..> Village : crée et lance
    Main ..> MenuPereNoel : crée
    Village --> "1" PereNoel : dirigé par
    Village o-- "*" Batiment : contient
    Village ..> MenuPereNoel : délègue tour joueur
    PereNoel ..> Batiment : examine / entretient / transfère
    Batiment o-- "*" Personnage : accueille
```
