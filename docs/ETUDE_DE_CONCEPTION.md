# Étude de conception — Simulation du Village du Père Noël

Projet Java — Ressource R3.04 : Qualité de développement
IUT d'Aix-Marseille

**Auteurs :** Aouad Ikram, Béghin Timothée (`timothee.beghin@etu.univ-amu.fr`), Dumont Vladislav
**Dépôt GitHub :** https://github.com/DUMONT-Vladislav-25009525/VillageDuPereNoel
**Date :** 10 décembre 2026 — Version 1.0

## Sommaire

1. Préface, introduction et répartition des rôles
2. Conception du package *characters* (Dumont Vladislav)
3. Conception du package *village* et de la dynamique de colonie (Béghin Timothée)
4. Conception du package *buildings* (Aouad Ikram — à compléter)
5. Bibliographie, webographie et glossaire

## 1. Préface, introduction et répartition des rôles

### 1.1 Introduction

En pleine période hivernale, et notamment à l'approche des fêtes de fin d'année, il nous a été demandé de concevoir une simulation fonctionnelle qui respecte une architecture orientée objet détaillée et exigeante. Cette simulation met en scène un village du Père Noël, où des bâtiments (chalet, confiserie, atelier, etc.) accueillent des personnages (lutins, rennes, bonshommes de neige, etc.).

Notre mission a également consisté à y intégrer des créatures fantastiques : les lycanthropes. Ces créatures vivent en meutes, avec une hiérarchie stricte dirigée par un couple α, et possèdent des mécaniques propres (rangs, dominations, hurlements, reproduction, transformation en humain).

### 1.2 Conventions et répartition des rôles

Ce document présente l'étude de conception de l'application Java *VillageDuPereNoel*, réalisée dans le cadre des travaux dirigés *TD3 : Java, cas pratique* et *TD4 : Algorithmique « avancée »*. Il suit la classification numérique et les conventions typographiques du *Vade-mecum communication écrite (V1.3.0)* : police avec empattements, corps de texte justifié, titres hiérarchisés sans ponctuation finale et légendes en italique.

L'architecture du code source est structurée en trois paquets principaux, répartis entre les membres du trinôme :

- *characters* (*humanoids*, *creatures*, *interfaces*, et contribution sur *werewolves*) : conçu et rédigé par **Dumont Vladislav**.
- *village* (simulation, *Santa*, *SantaMenu*, interface graphique *VillageFrame*, patrons de conception et dynamique de colonie *werewolves*) : conçu et rédigé par **Béghin Timothée**.
- *buildings* (*Building*, *Activity*, *Cleanliness*, *rules*, *types*) : conçu et rédigé par **Aouad Ikram**.

## 2. Conception du package *characters* (Dumont Vladislav)

### 2.1 Organisation générale du package *characters*

Le package *characters* regroupe l'ensemble des éléments relatifs aux personnages de l'application et sert de socle aux sous-packages spécialisés (*creatures*, *humanoids*, *interfaces*, ainsi que *werewolves* au sein de *creatures*). Cette organisation permet de mutualiser les comportements communs tout en préparant la spécialisation des différents types de personnages.

### 2.2 La classe abstraite scellée *Npc* et ses énumérations

La classe scellée *Npc* (*sealed abstract class Npc permits Humanoid, Creature*) définit l'état commun à tout personnage. Elle comporte notamment un nom (*name*, chaîne de caractères) et un sexe (*gender*) représenté par l'énumération *Gender* comportant trois valeurs distinctes (*MALE*, *FEMALE*, *OTHER*).

Les indicateurs de faim (*hunger*), de fatigue (*fatigue*) et de magie (*magic*) sont initialisés à zéro ou validés dans les bornes autorisées. Un niveau de bruyance (*noiseLevel*), modélisé par l'énumération *NoiseLevel* (*QUIET*, *NOISY*) et défini par défaut à *QUIET*, qualifie l'activité sonore du personnage.

L'état d'activité et de survie repose sur deux booléens : *resting* (au repos) et *alive* (initialisé à *true*). La localisation (*location*) est représentée par une référence vers un objet *Building* ; sa valeur *null* par défaut signifie que le personnage se trouve à l'extérieur.

L'instanciation d'un personnage s'appuie sur le constructeur et sur des mutateurs dédiés afin de garantir la cohérence des données dès la création : l'âge doit être positif et les indicateurs (*hunger*, *fatigue*, *magic*) doivent rester compris entre 0 et 100. Si la faim ou la fatigue atteint 100, le personnage meurt (*die()*), ce qui passe *alive* à *false*, réinitialise *location* à *null* et fixe *noiseLevel* à *QUIET*.

Lorsqu'un personnage se restaure (*eat(Food)*), l'opération s'appuie sur l'énumération *Food* (*COOKIES*, *HOT_CHOCOLATE*, *MARSHMALLOWS*, *OATMEAL*, *CANDIES*, *CANDY_CANE*) et sa valeur nutritive associée pour réduire la faim. L'émission d'un son suit le patron *Template Method* : *emitSound()* vérifie que le personnage est en vie et non au repos, passe *noiseLevel* à *NOISY*, puis délègue la fabrication du son à *produceSound()*.

*Tableau 1 – Principaux attributs et énumérations de la classe Npc*

| Attribut ou propriété | Type ou nature | Règle ou rôle principal |
|---|---|---|
| name | String | Identifie le personnage |
| gender | Gender (MALE, FEMALE, OTHER) | Caractérise le sexe du personnage |
| age | int | Doit être strictement positif |
| hunger, fatigue, magic | int | Bornés entre 0 et 100 (décès à 100 de faim ou fatigue) |
| resting | boolean | Indique si le personnage se repose |
| location | Building | null indique que le personnage est à l'extérieur |
| alive | boolean | Passe à false lors du décès (die()) |
| noiseLevel | NoiseLevel (QUIET, NOISY) | Encadre le niveau sonore du personnage |
| Food | Énumération (6 valeurs) | Associe une valeur nutritive à chaque aliment |

### 2.3 Sous-classes de *Npc* et interfaces comportementales

Deux spécialisations principales structurent la hiérarchie : *Humanoid* (qui regroupe les humanoïdes) et *Creature* (qui rassemble les créatures). Une *Creature* possède la capacité de dévorer un humanoïde (*devour(Humanoid)*) : avant d'exécuter l'action, la méthode vérifie que la créature n'est pas en repos, que l'humanoïde est en vie et que les deux personnages se trouvent au même endroit, puis déclenche le décès de la cible (mécanisme mobilisé par *DeadlyEncounter*).

Les classes concrètes s'appuient sur trois interfaces comportementales : *Entertainable* (*entertain()*), *FantasticBeing* (*actAsFantasticBeing()*) et *Worker* (*work()*). Chaque classe définit ses propres variations de magie, de faim et de fatigue :

- *Humanoïdes* : *PostmanElf* (*Worker*), *VisitingChild* (*Entertainable*, dont la magie compte double), *ChristmasFairy* (*Worker* et *FantasticBeing*), *Human*, et *Elf* (*Worker*, *Entertainable*, *FantasticBeing*).
- *Cas particulier de Elf (lutin farceur)* : un lutin peut passer à l'état farceur (*becomePrankster()* / *becomeNormal()*), ce qui modifie son son et lui permet d'exécuter une farce issue de l'énumération *Prank* (*playPrank(Prank)*). La farce rend le lutin bruyant (*NoiseLevel.NOISY*), baisse la magie des créatures présentes dans le même bâtiment et augmente celle des humanoïdes du bâtiment (hors lieux de travail).
- *Créatures* : *Snowman* (*FantasticBeing*, doté d'un indicateur de fraîcheur *freshness* entre 0 et 10 qui baisse en intérieur et entraîne la mort à 0), *NorthSpirit* (*FantasticBeing*), *Reindeer*, et *Werewolf*.

### 2.4 Contribution au sous-package *werewolves*

Le sous-package *characters.creatures.werewolves* a été co-réalisé au sein du groupe. La contribution a porté notamment sur le mécanisme de hurlement (*Howl*, *HowlType* : *BELONGING*, *DOMINATION*, *SUBMISSION*, *AGGRESSION*), avec propagation et réponse aux hurlements d'appartenance, ainsi que sur la gestion du départ d'un membre de la meute (*leavePack()*, *transformIntoHuman()*), pouvant entraîner la dissolution de la meute ou la reconstitution du couple alpha (*AlphaCouple*).

## 3. Conception du package *village* et de la dynamique de colonie (Béghin Timothée)

### 3.1 Organisation générale et responsabilités du module

Le package *village* orchestre la simulation du village du Père Noël, l'interaction avec l'utilisateur et la coordination entre les bâtiments et les personnages. Il s'appuie sur la classe centrale *Village*, l'acteur unique *Santa*, deux interfaces utilisateur (*SantaMenu* en console et *VillageFrame* en Swing) ainsi que plusieurs patrons de conception garantissant la modularité et l'extensibilité de l'application.

La classe *Village* gère la liste des bâtiments (*buildings*), leur nom d'affichage (*buildingNames*), les limites globales (superficie maximale *maxArea*, capacité maximale *maxCapacity*), le nombre maximal de tours (*maxTurns*) et les seuils de victoire et de défaite en magie (*victoryThreshold*, *defeatThreshold*). Elle calcule la magie totale (*calculateTotalMagic()*, avec coefficient multiplicateur de 2 pour *VisitingChild*) et évalue les conditions de fin de partie (*isVictory()*, *isDefeat()*, *isGameOver()*).

Le Père Noël est modélisé par *Santa* selon le patron *Singleton* (*Santa.getInstance()*). Sans attributs métier propres, il centralise les trois actions autorisées par le cahier des charges : examiner un bâtiment (*examineBuilding*), demander son entretien (*requestMaintenance*) et transférer un personnage (*transferCharacter*).

*Tableau 2 – Principales classes du package village et leurs responsabilités*

| Classe ou interface | Rôle principal | Patron ou mécanisme associé |
|---|---|---|
| Village | Gère les bâtiments, les tours, les événements et la colonie | Observable (List de VillageObserver) |
| Santa | Acteur unique dirigeant le village | Singleton (getInstance()) |
| SantaMenu | Interface interactive en ligne de commande | Contrôleur console (Scanner) |
| VillageFrame | Tableau de bord graphique Swing temps réel | MVC et Observer (JFrame) |
| VillageClockThread | Horloge asynchrone en arrière-plan | Multithreading (Thread démon) |
| SimulationRegistry | Registre générique d'éléments simulés | Généricité et Iterable / Iterator |
| SimulationException | Signale les erreurs métier de simulation | Exception non vérifiée |

### 3.2 Boucle de simulation et interfaces utilisateur

En mode console, *Village.startSimulation(SantaMenu)* exécute la simulation tour par tour : à chaque tour, la méthode affiche l'heure via *ClockTower*, met à jour la colonie de lycanthropes (*updateWerewolfColony*), déclenche les événements aléatoires (*runRandomEvents* : faim, salissure, réapprovisionnement des réserves, sons, rencontres funèbres), affiche la magie et les alertes, puis passe la main à *SantaMenu.playTurn*. Si le village contenait des lycanthropes et que tous disparaissent, la simulation s'arrête de manière anticipée.

En mode graphique, *VillageFrame* (lancée maximisée par *Main.launchGui()*) implémente *VillageObserver* et affiche les bâtiments en grille de quatre colonnes, une barre de progression de magie, un chronomètre temps réel (*VillageClockThread*), un bandeau de conseil, et un journal des événements redimensionnable via un *JSplitPane*. L'utilisateur dispose d'actions manuelles, d'un bouton d'annulation (*Annuler*), d'un bouton *Rejouer* (avec tirage aléatoire des positions et statistiques initiales dans *Main.createDefaultVillage()*), ainsi que d'un *Mode Auto* continu (*Play* / *Pause*, vitesse *x1* à 1,1 s ou *x2* à 0,55 s par action) piloté par un *Timer* Swing.

### 3.3 Patrons de conception et critères techniques avancés

Pour découpler l'interface graphique du modèle, *Village* notifie ses observateurs via l'interface fonctionnelle *VillageObserver* (*onVillageUpdated(Village)*). Les actions du Père Noël sont encapsulées par le patron *Command* via *SantaCommand* (*execute()*, *undo()*, *getDescription()*), implémenté par *TransferCommand* et *MaintainCommand*, permettant l'annulation dans *VillageFrame* grâce à une pile *Deque*.

L'automatisation des décisions repose sur le patron *Strategy* via *AutoPlayStrategy* (*chooseNextAction*, *getName*), déclinée en trois implémentations interchangeables :

- *SmartAutoStrategy* (*Optimale (IA)*) : évalue un score d'utilité par action en vérifiant *Building.canWelcome(Npc)* au préalable, sauve les personnages en danger critique, ramène les personnages reposés ou nourris au travail (en priorisant *VisitingChild*) et nettoie les bâtiments vides en état *Cleanliness.BAD*.
- *BalancedAutoStrategy* (*Prudente*) : privilégie la survie, la séparation des humanoïdes et des lycanthropes, le nettoyage, puis le travail.
- *SpeedrunAutoStrategy* (*Rapide*) : maximise l'envoi immédiat vers les bâtiments producteurs de magie.

*Tableau 3 – Patrons de conception et mécanismes Java avancés du projet*

| Mécanisme | Implémentation dans le projet | Apport principal |
|---|---|---|
| Singleton | Santa, SantaHouse, ClockTower | Unicité des acteurs et repères du village |
| Composite | AdmissionRule (AndRule, OrRule) | Composition modulaire des règles d'admission |
| Observer | VillageObserver, VillageFrame | Rafraîchissement réactif de l'interface |
| Command | SantaCommand, TransferCommand, MaintainCommand | Encapsulation et annulation (undo) |
| Strategy | AutoPlayStrategy (3 stratégies) | Choix dynamique d'une IA d'aide au jeu |
| Template Method | Npc.emitSound(), Building.welcome() | Squelette algorithmique factorisé |
| Généricité et Iterator | SimulationRegistry | Collection typée (LinkedHashSet) et parcours sûr |
| Multithreading | VillageClockThread | Horloge temps réel sans blocage de l'EDT Swing |
| Tri | Pack et Village (Comparator) | Classement hiérarchique par rang et force |

### 3.4 Dynamique de la colonie et intégration des lycanthropes

En complément de la modélisation individuelle, le package *village* coordonne la dynamique collective de la colonie de lycanthropes. La méthode *foundPackIfReady(Enclosure)* détecte la présence simultanée d'un mâle adulte et d'une femelle adulte solitaires vivants dans un même enclos afin de fonder une nouvelle meute (*Pack*) et de l'y attacher (*attachPack*).

À chaque tour, *updateWerewolfColony(int)* parcourt les meutes actives pour gérer leur cycle de vie : tentatives de domination, rétrogradation éventuelle en oméga solitaire, vieillissement, hurlements aléatoires, reproduction durant la saison des amours via *AlphaCouple*, et transformation en humain. Si une meute est dissoute en cours de boucle (*pack.isDissolved()*), l'itération s'interrompt immédiatement pour préserver la cohérence de la simulation.

## 4. Conception du package *buildings* (Aouad Ikram)

*[Section à compléter par Aouad Ikram : présentation de Building, Activity, Cleanliness, des règles d'admission composables dans buildings.rules et des types concrets dans buildings.types.]*

## 5. Bibliographie, webographie et glossaire

### 5.1 Bibliographie et webographie

- Martin-Nevot, Mickaël. *TD4-2 : Java, cas pratique — Simulation de village du Père Noël*. V5.0.0. https://www.mickael-martin-nevot.com. Consulté le 10 décembre 2026.
- Martin-Nevot, Mickaël. *TD4 : Algorithmique « avancée » — Simulation de colonies de lycanthropes*. V3.2.0. https://www.mickael-martin-nevot.com. Consulté le 10 décembre 2026.
- Martin-Nevot, Mickaël. *TD5 : Exposé sur les modèles de conception*. V3.4.1. https://www.mickael-martin-nevot.com. Consulté le 10 décembre 2026.
- Martin-Nevot, Mickaël. *Projet — Qualité de développement*. V7.3.2. https://www.mickael-martin-nevot.com. Consulté le 10 décembre 2026.
- Martin-Nevot, Mickaël. *Vade-mecum communication écrite*. V1.3.0. https://www.mickael-martin-nevot.com/recueil-des-cours/?:sxx-vade-mecum-communication-ecrite.pdf. Consulté le 10 décembre 2026.
- Gamma, Erich ; Helm, Richard ; Johnson, Ralph ; Vlissides, John. *Design Patterns — Catalogue des modèles de conception réutilisables*.
- Oracle. *Java Platform, Standard Edition 21 API Specification*. https://docs.oracle.com/en/java/javase/21/docs/api/. Consulté le 10 décembre 2026.

### 5.2 Glossaire

- *Patron de méthode (Template Method)* : patron comportemental définissant le squelette d'un algorithme dans une classe mère tout en déléguant certaines étapes aux sous-classes.
- *Singleton* : patron de création garantissant qu'une classe ne possède qu'une seule instance accessible globalement.
- *Observer* : patron comportemental permettant à un objet observé de notifier automatiquement ses observateurs lors d'un changement d'état.
- *Command* : patron comportemental encapsulant une requête sous forme d'objet afin de permettre sa journalisation et son annulation (*undo*).
- *Strategy* : patron comportemental permettant de permuter dynamiquement des algorithmes interchangeables.
- *Type scellé (sealed)* : fonctionnalité Java restreignant explicitement les sous-classes autorisées à hériter d'une classe ou implémenter une interface.

## Table des matières

*[À générer automatiquement dans Google Docs via Insertion → Table des matières après ajout de la section 4.]*
