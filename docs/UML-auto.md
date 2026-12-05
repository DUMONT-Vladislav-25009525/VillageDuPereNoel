# UML généré automatiquement (`main`)

> Ce fichier est mis à jour automatiquement par GitHub Actions à chaque merge sur `main`.

## Vue d'ensemble par package
- **(default)** : `Main` (class)
- **personnages** : `BonhommeDeNeige` (class), `Creature` (class), `ElfePostier` (class), `EnfantVisiteur` (class), `EspritDuNord` (class), `FeeDeNoel` (class), `Humanoide` (class), `Lutin` (class), `Lycanthrope` (class), `Nourriture` (enum), `Personnage` (class), `Renne` (class), `Sexe` (enum)

## Diagramme de classes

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
