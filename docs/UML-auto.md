# UML généré automatiquement (`main`)

> Ce fichier est mis à jour automatiquement par GitHub Actions à chaque merge sur `main`.

## Vue d'ensemble par package (actuel)
- **(default)** : `Main` (class)
- **personnages** : `BonhommeDeNeige` (class), `Creature` (class), `ElfePostier` (class), `EnfantVisiteur` (class), `EspritDuNord` (class), `FeeDeNoel` (class), `Humanoide` (class), `Lutin` (class), `Lycanthrope` (class), `Nourriture` (enum), `Personnage` (class), `Renne` (class), `Sexe` (enum)

## Diagramme de classes actuel

```mermaid
classDiagram
    class Main {
        +main(String[] args)$ void
    }
    class BonhommeDeNeige {
        +BonhommeDeNeige(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }
    class Creature {
        <<abstract>>
        +Creature(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
    }
    class ElfePostier {
        +ElfePostier(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }
    class EnfantVisiteur {
        +EnfantVisiteur(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }
    class EspritDuNord {
        +EspritDuNord(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }
    class FeeDeNoel {
        +FeeDeNoel(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }
    class Humanoide {
        <<abstract>>
        +Humanoide(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
    }
    class Lutin {
        +Lutin(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }
    class Lycanthrope {
        +Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }
    class Nourriture {
        <<enumeration>>
        BISCUITS
        CHOCOLATCHAUD
        GUIMAUVES
        GRUAUDAVOINE
        BONBONS
        SUCREDORGE
        -String nom
        -int valeurNutritive
        ~Nourriture(String nom, int valeurNutritive)
        +getValeurNutritive() int
        +getNom() String
        +toString() String
    }
    class Personnage {
        <<abstract>>
        -String nom
        -Sexe sexe
        -int age
        -int indicateurFaim
        -int indicateurFatigue
        -int indicateurMagie
        +Personnage(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +getNom() String
        +setNom(String nom) void
        +getSexe() Sexe
        +setSexe(Sexe sexe) void
        +getAge() int
        +setAge(int age) void
        +getIndicateurFaim() int
        +setIndicateurFaim(int indicateurFaim) void
        +getIndicateurFatigue() int
        +setIndicateurFatigue(int indicateurFatigue) void
        +getIndicateurMagie() int
        +setIndicateurMagie(int indicateurMagie) void
        +emettreSon()* String
        +seDeplacer() void
        +seRestaurer() void
        +seReposer() void
        +seMettreEnActivite() void
        +augmenterMagie(int i) void
        +baisserMagie(int i) void
        +toString() String
    }
    class Renne {
        +Renne(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }
    class Sexe {
        <<enumeration>>
    }

    Creature <|-- BonhommeDeNeige
    Creature <|-- EspritDuNord
    Creature <|-- Lycanthrope
    Creature <|-- Renne
    Humanoide <|-- ElfePostier
    Humanoide <|-- EnfantVisiteur
    Humanoide <|-- FeeDeNoel
    Humanoide <|-- Lutin
    Personnage --> Sexe
    Personnage <|-- Creature
    Personnage <|-- Humanoide
```

## Évolutions possibles selon le cahier des charges

- **personnages** (13/16) — reste à implémenter : `Travailleur`, `Divertissable`, `EtreFantastique`
- **batiments** (0/13) — reste à implémenter : `DegreProprete`, `Batiment`, `MaisonDuPereNoel`, `TourDeLHorloge`, `ChaletDortoir`, `Enclos`, `Confiserie`, `AtelierFabrication`, `BureauDePoste`, `EcoleDeMagie`, `BoutiqueDeJouets`, `AireDeJeux`, `Reserve`
- **village** (0/3) — reste à implémenter : `PereNoel`, `Village`, `MenuPereNoel`

### Diagramme des prochains ajouts recommandés

```mermaid
classDiagram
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
        +agirEnEtreFantastique() void
    }
    class DegreProprete {
        <<enumeration>>
        MAUVAIS
        CORRECT
        BON
    }
    class Batiment {
        <<abstract>>
        -double superficie
        -int capaciteAccueil
        -DegreProprete proprete
        -List~Personnage~ occupants
        +accueillir(Personnage p) boolean
        +retirer(Personnage p) boolean
        +entretenir() boolean
        +executerActivites() void
    }
    class MaisonDuPereNoel {
        <<Singleton>>
    }
    class TourDeLHorloge {
        <<Singleton / Observer>>
        -int magieTotale
        +donnerHeure() String
    }
    class ChaletDortoir {
        -Sexe sexeAccepte
    }
    class Enclos {
        -boolean ouvert
    }
    class Confiserie {
    }
    class AtelierFabrication {
    }
    class BureauDePoste {
    }
    class EcoleDeMagie {
    }
    class BoutiqueDeJouets {
    }
    class AireDeJeux {
    }
    class Reserve {
        -Map~Nourriture, Integer~ stock
        +reapprovisionner(Nourriture n, int q) void
    }
    class PereNoel {
        <<Singleton>>
        -PereNoel instance$
        +getInstance()$ PereNoel
        +examinerBatiment(Batiment b) String
        +demanderEntretien(Batiment b) boolean
        +transfererPersonnage(Personnage p, Batiment o, Batiment d) boolean
    }
    class Village {
        -PereNoel pereNoel
        -double superficieMaximale
        -int capaciteAccueilMaximale
        -List~Batiment~ batiments
        +ajouterBatiment(Batiment b) boolean
        +calculerMagieTotale() int
        +lancerSimulation(MenuPereNoel m) void
    }
    class MenuPereNoel {
        -Scanner scanner
        -int actionsMaxParTour
        +jouerTour(Village v) void
    }
    class BonhommeDeNeige {
        <<existant sur main>>
    }
    class ElfePostier {
        <<existant sur main>>
    }
    class EnfantVisiteur {
        <<existant sur main>>
    }
    class EspritDuNord {
        <<existant sur main>>
    }
    class FeeDeNoel {
        <<existant sur main>>
    }
    class Lutin {
        <<existant sur main>>
    }
    class Lycanthrope {
        <<existant sur main>>
    }
    class Personnage {
        <<existant sur main>>
    }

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
    Batiment <|-- MaisonDuPereNoel
    Batiment <|-- TourDeLHorloge
    Batiment <|-- ChaletDortoir
    Batiment <|-- Enclos
    Batiment <|-- Confiserie
    Batiment <|-- AtelierFabrication
    Batiment <|-- BureauDePoste
    Batiment <|-- EcoleDeMagie
    Batiment <|-- BoutiqueDeJouets
    Batiment <|-- AireDeJeux
    Batiment <|-- Reserve
    Batiment --> DegreProprete
    Batiment o-- Personnage
    Village --> PereNoel
    Village o-- Batiment
    Village ..> MenuPereNoel
    PereNoel ..> Batiment
    PereNoel ..> Personnage
```
