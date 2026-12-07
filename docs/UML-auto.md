# UML généré automatiquement (`main`)

> Ce fichier est mis à jour automatiquement par GitHub Actions à chaque merge sur `main`.

## Vue d'ensemble par package (actuel)
- **(default)** : `Main` (class)
- **batiments** : `Activite` (enum), `ActiviteTest` (class), `AdmissionTest` (class), `AireDeJeux` (class), `Atelier` (class), `Batiment` (class), `BatimentTest` (class), `Boutique` (class), `BureauPoste` (class), `Chalet` (class), `Confiserie` (class), `EcoleMagie` (class), `Enclos` (class), `MaisonPereNoel` (class), `Proprete` (enum), `RegleAdmission` (interface), `RegleCreature` (class), `RegleDivertissant` (class), `RegleElfePostier` (class), `RegleEt` (class), `RegleFantastique` (class), `RegleHumanoide` (class), `RegleMemeEspece` (class), `RegleMemeSexe` (class), `RegleOu` (class), `RegleTous` (class), `Reserve` (class), `ReserveTest` (class), `TourHorloge` (class)
- **personnages** : `BonhommeDeNeige` (class), `Creature` (class), `Divertissable` (interface), `ElfePostier` (class), `EnfantVisiteur` (class), `EspritDuNord` (class), `EtreFantastique` (interface), `FeeDeNoel` (class), `Humanoide` (class), `Lutin` (class), `Lycanthrope` (class), `Nourriture` (enum), `Personnage` (class), `Renne` (class), `Sexe` (enum), `Travailleur` (interface)

## Diagramme de classes actuel

```mermaid
classDiagram
    class Main {
        +main(String[] args)$ void
    }
    class Activite {
        <<enumeration>>
        SE_REPOSER
        SE_RESTAURER
        TRAVAILLER
        SE_DIVERTIR
        COMPORTEMENT_FANTASTIQUE
        +executer(Personnage p) void
    }
    class ActiviteTest {
        ~lesActivitesProfessionnellesEtFantastiquesSortentDuReposEtAugmententLaMagie() void
        ~unEnfantSeDivertitDansUneConfiserieEtPendantChaqueTour() void
        ~unEnfantSeDivertitPuisSeReposeDansUnChalet() void
    }
    class AdmissionTest {
        -personnageLutin(String nom, Sexe sexe)$ Lutin
        -renne(String nom)$ Renne
        ~chaletAdmetMemeSexeHumanoidesSeulement() void
        ~enclosAdmetMemeClasseCreaturesSeulement() void
        ~bureauPosteAdmetElfesPostiersSeulement() void
        ~atelierAdmetLutinsEtFeesMaisPasLesCreaturesOuLesAutresHumanoides() void
        ~confiserieAdmetTousLesTypesDePersonnages() void
        ~ecoleDeMagieAdmetLesEtresFantastiquesSeulement() void
        ~boutiqueAdmetLesHumanoidesMaisPasLesCreatures() void
        ~aireDeJeuxEstOuverteEtAdmetLesDivertissablesEtLesEtresFantastiques() void
        ~aireDeJeuxSeDegradePlusViteQuUnBatimentOrdinaire() void
        ~lesBatimentsSontFermesParDefautSaufMentionContraire() void
        ~maisonEtTourSontUniquesEtNePeuventAccueillirPersonne() void
        ~reserveNeSeDegradePas() void
        ~reserveNePeutAccueillirAucunPersonnage() void
    }
    class AireDeJeux {
        -double SUPERFICIE$
        -int CAPACITE$
        -boolean OUVERT$
        +AireDeJeux()
        #degradation() void
    }
    class Atelier {
        -double SUPERFICIE$
        -int CAPACITE$
        +Atelier()
    }
    class Batiment {
        <<abstract>>
        -double superficie
        -int capaciteAccueil
        -Proprete proprete
        -List~Personnage~ personnages
        -List~RegleAdmission~ regles
        -List~Activite~ activites
        -int visites
        -boolean ouvert
        #Batiment(double superficie, int capaciteAccueil, List~Activite~ activites, List~RegleAdmission~ regles, boolean ouvert)
        #Batiment(double superficie, int capaciteAccueil, List~Activite~ activites, List~RegleAdmission~ regles)
        -estAdmis(Personnage p) boolean
        -executerActivites(Personnage p) void
        +accueillir(Personnage p) boolean
        +transferer(Personnage p, Batiment destination) boolean
        +tourDeSimulation() void
        +quitter(Personnage p) boolean
        +retirer(Personnage p) boolean
        +degraderProprete() void
        +estReserve() boolean
        +reapprovisionner(Nourriture nourriture, int quantite) boolean
        #degradation() void
        +salir() void
        +peutEtreEntretenu() boolean
        +entretenir() boolean
        +getNbPersonnages() int
        +getPersonnages() List~Personnage~
        +getSuperficie() double
        +getCapaciteAccueil() int
        +getNom() String
        +getProprete() Proprete
        +estOuvert() boolean
        +ouvrir() void
        +fermer() void
        +afficherCaracteristiques() String
        +afficher() void
    }
    class BatimentTest {
        -personnage(String nom)$ Personnage
        ~accueillirNecessiteBatimentOuvertEtEnregistrePersonnage() void
        ~accueilRespecteLaCapaciteMaximale() void
        ~affichageContientLesCaracteristiquesDuBatimentEtDeSesOccupants() void
        ~transfertRestaurePersonnageSiDestinationRefuse() void
        ~entretienReussitSeulementSiBatimentEstSaleEtVide() void
    }
    class Boutique {
        -double SUPERFICIE$
        -int CAPACITE$
        +Boutique()
    }
    class BureauPoste {
        -double SUPERFICIE$
        -int CAPACITE$
        +BureauPoste()
    }
    class Chalet {
        -double SUPERFICIE$
        -int CAPACITE$
        +Chalet()
    }
    class Confiserie {
        -double SUPERFICIE$
        -int CAPACITE$
        +Confiserie()
    }
    class EcoleMagie {
        -double SUPERFICIE$
        -int CAPACITE$
        +EcoleMagie()
    }
    class Enclos {
        -double SUPERFICIE$
        -int CAPACITE$
        +Enclos()
        +Enclos(boolean ouvert)
    }
    class MaisonPereNoel {
        -double SUPERFICIE$
        -MaisonPereNoel INSTANCE$
        -MaisonPereNoel()
        +getInstance()$ MaisonPereNoel
    }
    class Proprete {
        <<enumeration>>
    }
    class RegleAdmission {
        <<interface>>
        +autorise(Batiment b, Personnage p)* boolean
    }
    class RegleCreature {
        +autorise(Batiment b, Personnage p) boolean
    }
    class RegleDivertissant {
        +autorise(Batiment b, Personnage p) boolean
    }
    class RegleElfePostier {
        +autorise(Batiment b, Personnage p) boolean
    }
    class RegleEt {
        -List~RegleAdmission~ regles
        +RegleEt(RegleAdmission... regles)
        +autorise(Batiment batiment, Personnage personnage) boolean
    }
    class RegleFantastique {
        +autorise(Batiment b, Personnage p) boolean
    }
    class RegleHumanoide {
        +autorise(Batiment b, Personnage p) boolean
    }
    class RegleMemeEspece {
        +autorise(Batiment b, Personnage p) boolean
    }
    class RegleMemeSexe {
        +autorise(Batiment b, Personnage p) boolean
    }
    class RegleOu {
        -List~RegleAdmission~ regles
        +RegleOu(RegleAdmission... regles)
        +autorise(Batiment batiment, Personnage personnage) boolean
    }
    class RegleTous {
        +autorise(Batiment b, Personnage p) boolean
    }
    class Reserve {
        -double SUPERFICIE$
        -int CAPACITE$
        -int CAPACITE_STOCK$
        -Map~Nourriture, Integer~ stockNourriture
        +Reserve()
        #degradation() void
        +salir() void
        +reapprovisionner(Nourriture nourriture, int quantite) boolean
        +estReserve() boolean
        +retirerNourriture(Nourriture nourriture, int quantite) boolean
        +afficherStock() void
    }
    class ReserveTest {
        ~stockEstTypeLimiteEtPeutEtreRetire() void
    }
    class TourHorloge {
        -TourHorloge INSTANCE$
        -double SUPERFICIE$
        -TourHorloge()
        +getInstance()$ TourHorloge
        +afficherMagieTotale(int magieTotale) void
        +donnerHeure() void
    }
    class BonhommeDeNeige {
        +BonhommeDeNeige(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +emettreSon() String
        +agirEnEtreFantastique() void
    }
    class Creature {
        <<abstract>>
        +Creature(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
    }
    class Divertissable {
        <<interface>>
        +seDivertir()* void
    }
    class ElfePostier {
        +ElfePostier(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +emettreSon() String
        +travailler() void
    }
    class EnfantVisiteur {
        +EnfantVisiteur(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +emettreSon() String
        +seDivertir() void
    }
    class EspritDuNord {
        +EspritDuNord(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +emettreSon() String
        +agirEnEtreFantastique() void
    }
    class EtreFantastique {
        <<interface>>
        +agirEnEtreFantastique()* void
    }
    class FeeDeNoel {
        +FeeDeNoel(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +emettreSon() String
        +agirEnEtreFantastique() void
        +travailler() void
    }
    class Humanoide {
        <<abstract>>
        +Humanoide(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
    }
    class Lutin {
        +Lutin(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +emettreSon() String
        +seDivertir() void
        +agirEnEtreFantastique() void
        +travailler() void
    }
    class Lycanthrope {
        +Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +emettreSon() String
        +agirEnEtreFantastique() void
    }
    class Nourriture {
        <<enumeration>>
        BISCUITS
        CHOCOLAT_CHAUD
        GUIMAUVES
        GRUAU_D_AVOINE
        BONBONS
        SUCRE_D_ORGE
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
        -boolean enRepos
        +Personnage(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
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
        +isEnRepos() boolean
        +setEnRepos(boolean enRepos) void
        +emettreSon()* String
        +seDeplacer() void
        +seRestaurer(Nourriture nourriture) void
        +seReposer() void
        +seMettreEnActivite() void
        +augmenterMagie(int i) void
        +baisserMagie(int i) void
        +toString() String
    }
    class Renne {
        +Renne(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +emettreSon() String
    }
    class Sexe {
        <<enumeration>>
    }
    class Travailleur {
        <<interface>>
        +travailler()* void
    }

    Batiment --> Proprete
    Batiment <|-- AireDeJeux
    Batiment <|-- Atelier
    Batiment <|-- Boutique
    Batiment <|-- BureauPoste
    Batiment <|-- Chalet
    Batiment <|-- Confiserie
    Batiment <|-- EcoleMagie
    Batiment <|-- Enclos
    Batiment <|-- MaisonPereNoel
    Batiment <|-- Reserve
    Batiment <|-- TourHorloge
    Batiment o-- Activite
    Batiment o-- Personnage
    Batiment o-- RegleAdmission
    Creature <|-- BonhommeDeNeige
    Creature <|-- EspritDuNord
    Creature <|-- Lycanthrope
    Creature <|-- Renne
    Divertissable <|.. EnfantVisiteur
    Divertissable <|.. Lutin
    EtreFantastique <|.. BonhommeDeNeige
    EtreFantastique <|.. EspritDuNord
    EtreFantastique <|.. FeeDeNoel
    EtreFantastique <|.. Lutin
    EtreFantastique <|.. Lycanthrope
    Humanoide <|-- ElfePostier
    Humanoide <|-- EnfantVisiteur
    Humanoide <|-- FeeDeNoel
    Humanoide <|-- Lutin
    Personnage --> Sexe
    Personnage <|-- Creature
    Personnage <|-- Humanoide
    RegleAdmission <|.. RegleCreature
    RegleAdmission <|.. RegleDivertissant
    RegleAdmission <|.. RegleElfePostier
    RegleAdmission <|.. RegleEt
    RegleAdmission <|.. RegleFantastique
    RegleAdmission <|.. RegleHumanoide
    RegleAdmission <|.. RegleMemeEspece
    RegleAdmission <|.. RegleMemeSexe
    RegleAdmission <|.. RegleOu
    RegleAdmission <|.. RegleTous
    RegleEt o-- RegleAdmission
    RegleOu o-- RegleAdmission
    Reserve o-- Nourriture
    Travailleur <|.. ElfePostier
    Travailleur <|.. FeeDeNoel
    Travailleur <|.. Lutin
```

## Évolutions possibles selon le cahier des charges

- **personnages** (16/16) — complet
- **batiments** (5/13) — reste à implémenter : `DegreProprete`, `MaisonDuPereNoel`, `TourDeLHorloge`, `ChaletDortoir`, `AtelierFabrication`, `BureauDePoste`, `EcoleDeMagie`, `BoutiqueDeJouets`
- **village** (0/3) — reste à implémenter : `PereNoel`, `Village`, `MenuPereNoel`

### Diagramme des prochains ajouts recommandés

```mermaid
classDiagram
    class DegreProprete {
        <<enumeration>>
        MAUVAIS
        CORRECT
        BON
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
    class AtelierFabrication {
    }
    class BureauDePoste {
    }
    class EcoleDeMagie {
    }
    class BoutiqueDeJouets {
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
    class Personnage {
        <<existant sur main>>
    }

    Village --> PereNoel
    Village ..> MenuPereNoel
    PereNoel ..> Personnage
```
