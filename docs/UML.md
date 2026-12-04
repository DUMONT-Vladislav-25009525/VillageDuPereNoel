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

    class BatimentSimulable {
        <<interface>>
        +getNom() String
        +getSuperficie() double
        +getCapaciteAccueil() int
        +getPersonnages() List~Personnage~
        +afficherCaracteristiques() String
        +accueillir(Personnage p) boolean
        +retirer(Personnage p) boolean
        +entretenir() boolean
        +degraderProprete() void
        +estReserve() boolean
        +reapprovisionner(Nourriture n, int quantite) void
    }

    class PereNoel {
        <<Singleton>>
        -PereNoel instance$
        -PereNoel()
        +getInstance()$ PereNoel
        +examinerBatiment(BatimentSimulable b) String
        +demanderEntretien(BatimentSimulable b) boolean
        +transfererPersonnage(Personnage p, BatimentSimulable origine, BatimentSimulable destination) boolean
    }

    class MenuPereNoel {
        -final Scanner scanner
        -final int actionsMaxParTour
        +MenuPereNoel(Scanner scanner, int actionsMaxParTour)
        +jouerTour(Village village) void
        -choisirBatiment(Village village) BatimentSimulable
        -choisirPersonnage(BatimentSimulable batiment) Personnage
    }

    class Village {
        -final String nom
        -final PereNoel pereNoel
        -final double superficieMaximale
        -final int capaciteAccueilMaximale
        -final List~BatimentSimulable~ batiments
        -final int seuilVictoire
        -final int seuilDefaite
        -final Random random
        +Village(String nom, double superficieMaximale, int capaciteAccueilMaximale, int seuilVictoire, int seuilDefaite)
        +ajouterBatiment(BatimentSimulable b) boolean
        +getBatiments() List~BatimentSimulable~
        +getPereNoel() PereNoel
        +getNombrePersonnages() int
        +afficherNombrePersonnages() void
        +afficherPersonnagesDeTousLesBatiments() void
        +calculerMagieTotale() int
        +executerEvenementsAleatoires() void
        +estVictoire() boolean
        +estDefaite() boolean
        +estPartieTerminee() boolean
        +lancerSimulation(MenuPereNoel menu) void
    }

    Main ..> Village : crée et lance
    Main ..> MenuPereNoel : crée
    Village --> "1" PereNoel : dirigé par
    Village o-- "*" BatimentSimulable : contient
    Village ..> MenuPereNoel : délègue tour joueur
    PereNoel ..> BatimentSimulable : examine / entretient / transfère
    BatimentSimulable o-- "*" Personnage : accueille
```

> **Note d'intégration avec Ikram (`batiments`)** : dès que la classe `batiments.Batiment` sera mergée, il suffira qu'elle implémente `village.BatimentSimulable` (ou de remplacer l'interface par `Batiment`) sans casser `Village` ni `PereNoel`.
