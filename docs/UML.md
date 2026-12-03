# Diagrammes UML — Package `personnages`

Ce document présente l'architecture UML actuelle implémentée sur `main` ainsi que la proposition d'évolution pour couvrir l'ensemble du cahier des charges du **Village du Père Noël**.

---

## 1. UML actuel (état de `main`)

Correspond aux classes présentes dans `src/personnages/` et `src/Main.java`.

```mermaid
classDiagram
    class Main {
        +main(String[] args)$ void
    }

    class Sexe {
        <<enumeration>>
        HOMME
        FEMME
        AUTRE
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

    class Humanoide {
        <<abstract>>
        +Humanoide(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
    }

    class Lutin {
        +Lutin(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }

    class ElfePostier {
        +ElfePostier(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }

    class FeeDeNoel {
        +FeeDeNoel(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }

    class EnfantVisiteur {
        +EnfantVisiteur(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie)
        +emettreSon() String
    }

    Personnage --> Sexe
    Personnage <|-- Humanoide
    Humanoide <|-- Lutin
    Humanoide <|-- ElfePostier
    Humanoide <|-- FeeDeNoel
    Humanoide <|-- EnfantVisiteur
```

---

## 2. UML cible proposé (évolutions)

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
        BISCUIT
        CHOCOLAT_CHAUD
        GUIMAUVE
        GRUAU_AVOINE
        SUCRE_ORGE
        BONBON
        -int valeurNutritive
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
        +agirEnEtreFantastique() void
    }

    class Personnage {
        <<abstract>>
        -final String nom
        -final Sexe sexe
        -int age
        -int indicateurFaim
        -int indicateurFatigue
        -int indicateurMagie
        -boolean enRepos
        +emettreSon()* String
        +seDeplacer() void
        +seRestaurer(Nourriture n) void
        +seReposer() void
        +seMettreEnActivite() void
        +estEnRepos() boolean
        +augmenterMagie(int delta) void
        +baisserMagie(int delta) void
        +getMagieEffective() int
    }

    class Humanoide {
        <<abstract>>
    }

    class Creature {
        <<abstract>>
        +devorer(Humanoide h) void
    }

    class Lutin {
        -boolean farceur
        +emettreSon() String
        +travailler() void
        +seDivertir() void
        +agirEnEtreFantastique() void
        +faireFarce() String
    }

    class ElfePostier {
        +emettreSon() String
        +travailler() void
    }

    class FeeDeNoel {
        +emettreSon() String
        +travailler() void
        +agirEnEtreFantastique() void
    }

    class EnfantVisiteur {
        +emettreSon() String
        +seDivertir() void
        +getMagieEffective() int
    }

    class Renne {
        +emettreSon() String
    }

    class Lycanthrope {
        +emettreSon() String
        +agirEnEtreFantastique() void
    }

    class BonhommeDeNeige {
        -int tempsEnInterieur
        -boolean vivant
        +emettreSon() String
        +agirEnEtreFantastique() void
        +estVivant() boolean
    }

    class EspritDuNord {
        +emettreSon() String
        +agirEnEtreFantastique() void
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

### Changements proposés
- **Interfaces de rôles** (`Travailleur`, `Divertissable`, `EtreFantastique`) pour permettre aux bâtiments de filtrer les accès et déclencher les bonnes activités.
- **Branche `Creature`** (`Renne`, `Lycanthrope`, `BonhommeDeNeige`, `EspritDuNord`) et gestion des rencontres funèbres.
- **Enum `Nourriture`** avec valeur nutritive, passé en paramètre de `seRestaurer(Nourriture)` (interdit si `estEnRepos()`).
- **Spécificités métier** : `EnfantVisiteur` (magie ×2 via `getMagieEffective()`), `Lutin` (mode `farceur` temporaire), `BonhommeDeNeige` (fonte en intérieur).
- **Encapsulation** : passer `nom` et `sexe` en `final`, ajouter des validations sur les indicateurs et utiliser `getClass().getSimpleName()` dans `Personnage.toString()`.
