# Étude de conception et Clôture du projet

Projet Java — R3.04 : Qualité de développement (IUT d'Aix-Marseille)
**Auteurs :** Aouad Ikram, Béghin Timothée (`timothee.beghin@etu.univ-amu.fr`), Dumont Vladislav
**GitHub :** https://github.com/DUMONT-Vladislav-25009525/VillageDuPereNoel
**Date :** 10 décembre 2026 — Version 1.0

## Sommaire

1. Introduction et répartition du travail
2. Package *characters* (Dumont Vladislav)
3. Package *village* et colonie de lycanthropes (Béghin Timothée)
4. Package *buildings* (Aouad Ikram)
5. Clôture du projet
6. Sources et glossaire

## 1. Introduction et répartition du travail

### 1.1 Objectif

Le projet simule en Java le Village du Père Noël (*TD3*) et une colonie de lycanthropes (*TD4*). Les bâtiments accueillent des personnages (lutins, fées, rennes, bonshommes de neige, etc.) et produisent de la magie de Noël. Les lycanthropes vivent en meutes hiérarchisées dirigées par un couple alpha.

### 1.2 Répartition des paquets

- *characters* (*humanoids*, *creatures*, *interfaces*, base de *werewolves*) : **Dumont Vladislav**.
- *village* (simulation, *Santa*, *SantaMenu*, *VillageFrame*, patrons de conception, colonie *werewolves*) : **Béghin Timothée**.
- *buildings* (*Building*, *Activity*, *Cleanliness*, *rules*, *types*) : **Aouad Ikram**.

## 2. Package *characters* (Dumont Vladislav)

### 2.1 Classe mère *Npc*

La classe abstraite scellée *Npc* (*sealed abstract class Npc permits Humanoid, Creature*) regroupe les données communes : *name*, *gender* (*Gender* : *MALE*, *FEMALE*, *OTHER*), *age* (> 0), *hunger*, *fatigue*, *magic* (bornés de 0 à 100), *resting*, *alive*, *noiseLevel* (*NoiseLevel* : *QUIET*, *NOISY*) et *location* (*Building*, ou *null* si dehors).

Si *hunger* ou *fatigue* atteint 100, *die()* passe *alive* à *false*, met *location* à *null* et *noiseLevel* à *QUIET*. La méthode *eat(Food)* utilise l'énumération *Food* (6 aliments avec valeur nutritive) pour réduire la faim. L'émission de son suit le patron *Template Method* : *emitSound()* vérifie que le personnage est vivant et actif, le passe à *NOISY*, puis appelle *produceSound()*.

*Tableau 1 – Attributs principaux de Npc*

| Attribut | Type | Règle |
|---|---|---|
| *name* | *String* | Nom du personnage |
| *gender* | *Gender* | *MALE*, *FEMALE* ou *OTHER* |
| *age* | *int* | Strictement positif |
| *hunger*, *fatigue*, *magic* | *int* | Entre 0 et 100 (mort à 100 de faim/fatigue) |
| *resting*, *alive* | *boolean* | État de repos et de vie |
| *noiseLevel* | *NoiseLevel* | *QUIET* ou *NOISY* |
| *location* | *Building* | *null* = à l'extérieur |

### 2.2 Sous-classes et interfaces

- *Humanoid* : *PostmanElf* (*Worker*), *VisitingChild* (*Entertainable*, magie ×2), *ChristmasFairy* (*Worker*, *FantasticBeing*), *Human*, et *Elf* (*Worker*, *Entertainable*, *FantasticBeing*).
- *Elf* (lutin farceur) : *becomePrankster()* active les farces (*Prank*). *playPrank(Prank)* rend le lutin *NOISY*, baisse la magie des créatures du bâtiment et augmente celle des humanoïdes (hors lieux de travail).
- *Creature* : peut dévorer un humanoïde vivant au même endroit (*devour(Humanoid)*, utilisé dans *DeadlyEncounter*). Sous-classes : *Reindeer*, *NorthSpirit* (*FantasticBeing*), *Snowman* (*FantasticBeing*, *freshness* de 0 à 10, meurt à 0 en intérieur), et *Werewolf*.

### 2.3 Contribution sur *werewolves*

Dans *characters.creatures.werewolves*, la contribution couvre les hurlements (*Howl*, *HowlType* : *BELONGING*, *DOMINATION*, *SUBMISSION*, *AGGRESSION*) et le départ d'un membre (*leavePack()*, *transformIntoHuman()*), qui peut dissoudre la meute ou reformer le couple alpha (*AlphaCouple*).

## 3. Package *village* et colonie (Béghin Timothée)

### 3.1 Cœur de la simulation

- *Village* : stocke les bâtiments, gère la superficie/capacité max, calcule la magie totale (*VisitingChild* ×2) et vérifie la victoire, la défaite ou l'arrêt anticipé si tous les lycanthropes disparaissent.
- *Santa* (Singleton via *getInstance()*) : examine un bâtiment (*examineBuilding*), demande son nettoyage (*requestMaintenance*) ou transfère un personnage (*transferCharacter*).
- *SantaMenu* : menu texte en console pour jouer tour par tour.

*Tableau 2 – Classes principales du package village*

| Classe | Rôle | Mécanisme |
|---|---|---|
| *Village* | Bâtiments, tours, événements, colonie | Observable (*VillageObserver*) |
| *Santa* | Actions du Père Noël | Singleton |
| *SantaMenu* | Contrôleur console | *Scanner* |
| *VillageFrame* | Interface graphique Swing | MVC + Observer |
| *VillageClockThread* | Chronomètre temps réel | *Thread* démon |
| *SimulationRegistry* | Registre générique typé | Généricité + *Iterator* |
| *SimulationException* | Erreurs métier | *RuntimeException* |

### 3.2 Interface Swing et Mode Auto

*VillageFrame* démarre en plein écran, affiche 4 bâtiments par ligne, la barre de magie, le chronomètre (*VillageClockThread*), un bandeau d'alertes et un journal redimensionnable (*JSplitPane*). Elle propose les actions manuelles, *Annuler*, *Rejouer* (avec tirage aléatoire dans *Main.createDefaultVillage()*), et le *Mode Auto* temps réel (*Play* / *Pause*, *x1* à 1,1 s ou *x2* à 0,55 s).

### 3.3 Patrons de conception et critères Java

- *Observer* : *VillageObserver* met à jour *VillageFrame* à chaque changement.
- *Command* : *SantaCommand* (*TransferCommand*, *MaintainCommand*) permet l'annulation (*undoStack*).
- *Strategy* : *AutoPlayStrategy* propose trois IA : *SmartAutoStrategy* (score d'utilité + *canWelcome*), *BalancedAutoStrategy* (survie puis travail) et *SpeedrunAutoStrategy* (magie rapide).
- Critères Java : *Npc* est *sealed*, *SimulationRegistry* utilise généricité et *Iterator*, *VillageClockThread* gère le thread d'horloge, *Pack* et *Village* utilisent *Comparator* pour le tri.

### 3.4 Colonie de lycanthropes

Dans *Village*, *foundPackIfReady(Enclosure)* crée une meute dès qu'un mâle et une femelle adultes solitaires sont réunis. Chaque tour, *updateWerewolfColony(int)* gère dominations, omégas solitaires, vieillissement, hurlements, reproduction en saison des amours (*AlphaCouple*) et transformations en humain, en stoppant la boucle si la meute se dissout (*pack.isDissolved()*).

## 4. Package *buildings* (Aouad Ikram)

### 4.1 Classe mère *Building*

La classe abstraite *Building* regroupe les caractéristiques communes aux bâtiments : superficie, capacité, état d'ouverture, propreté (*Cleanliness* : *BAD*, *FAIR*, *GOOD*), occupants et activités (*Activity*). La méthode *welcome(Npc)* vérifie l'admission avec *canWelcome(Npc)*, lance les activités du bâtiment et dégrade sa propreté.

*Tableau 3 – Attributs principaux de Building*

| Attribut | Rôle |
|---|---|
| *area*, *capacity* | Superficie et nombre maximal d'occupants |
| *open* | Indique si le bâtiment peut accueillir des personnages |
| *cleanliness* | État de propreté : *BAD*, *FAIR* ou *GOOD* |
| *characters* | Personnages présents dans le bâtiment |
| *activities* | Activités exécutées lors de l'accueil |

### 4.2 Types de bâtiments et règles d'admission

Les bâtiments spécialisés définissent leurs propres activités et conditions d'accueil : le *Chalet* permet le repos, l'*Enclosure* accueille les créatures et les meutes, tandis que le *Workshop* et le *PostOffice* sont associés au travail. *Storage* gère les aliments. *SantaHouse* et *ClockTower* sont des Singletons.

Le package *buildings.rules* utilise le patron *Composite* : *AdmissionRule* définit une règle, les règles simples comme *HumanoidRule*, *CreatureRule*, *SameGenderRule* et *SameSpeciesRule* vérifient des critères, puis *AndRule* et *OrRule* les combinent.

### 4.3 Contribution sur les lycanthropes

Le package *characters.creatures.werewolves* gère les meutes avec *Pack*, leurs rangs et le couple alpha avec *AlphaCouple*. Les hurlements (*Howl*, *HowlType*) sont transmis aux membres de la meute, avec une réponse possible aux hurlements d'appartenance. *leavePack()* met à jour l'appartenance à la meute ; *transformIntoHuman()* permet au lycanthrope de la quitter pour devenir un humain. Le couple alpha peut être reformé à l'aide de *AlphaCouple.form(...)*.

## 5. Clôture du projet

- **Synthèse :** Application Java complète unifiant le Village du Père Noël (*TD3*) et la colonie de lycanthropes (*TD4*), avec double interface console/Swing, Mode Auto temps réel et 188 tests unitaires.
- **Bilan technique :** 3 paquets clairs, 7 patrons (*Singleton*, *Composite*, *Template Method*, *Observer*, *Strategy*, *Command*, *MVC*), critères Java avancés validés, Javadoc complète et CI GitHub Actions + JaCoCo.
- **Problèmes rencontrés :** Effets de bord complexes lors du départ/transformation d'un lycanthrope (*AlphaCouple* et dissolution de *Pack*), prise en main du code entre coéquipiers, régressions corrigées par les tests lors du renommage anglais, et manque de temps sur les deux dernières semaines (examens).
- **Écarts avec les prévisions :** Bonus non essentiels (chat IA, sauvegarde de partie, scores) gardés en issues GitHub pour fiabiliser le cœur du jeu ; renommage anglais finalisé en fin de projet.
- **Améliorations possibles :** Modéliser les cas limites de meute avant de coder, activer les PRs + CI dès le début et prévoir les semaines d'examens dans le planning.

## 6. Sources et glossaire

### 6.1 Sources

- Martin-Nevot, Mickaël. *TD4-2 (V5.0.0), TD4 (V3.2.0), TD5 (V3.4.1), Projet (V7.3.2), Vade-mecum communication écrite (V1.3.0)*. https://www.mickael-martin-nevot.com. Consulté le 10 décembre 2026.
- Gamma, Helm, Johnson, Vlissides. *Design Patterns*.
- Oracle. *Java 21 API Specification*. https://docs.oracle.com/en/java/javase/21/docs/api/. Consulté le 10 décembre 2026.

### 6.2 Glossaire

- *Singleton* : classe à instance unique.
- *Observer* : notification automatique d'une vue lors d'un changement du modèle.
- *Command* : action encapsulée pour permettre l'annulation (*undo*).
- *Strategy* : algorithme interchangeable à l'exécution.
- *Composite* : combinaison arborescente de règles ou d'objets.
- *Template Method* : méthode mère fixant les étapes et déléguant le détail aux sous-classes.

## Table des matières

*[À générer dans Google Docs via Insertion → Table des matières.]*
