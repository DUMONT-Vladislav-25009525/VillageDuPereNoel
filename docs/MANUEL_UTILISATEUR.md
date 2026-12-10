# Manuel d'utilisation — Village du Père Noël

Ce guide présente l'installation, le principe du jeu et plusieurs scénarios d'utilisation pas à pas pour les deux modes disponibles : **Interface graphique Swing (`VillageFrame`)** et **Mode console (`SantaMenu`)**.

---

## 1. Lancement de l'application

### Depuis un terminal (Maven)
```bash
mvn compile exec:java -Dexec.mainClass="Main"
```

### Depuis Eclipse
1. *File → Import → Existing Projects into Workspace* (ou *Existing Maven Projects*).
2. Sélectionner le dossier `VillageDuPereNoel`.
3. Faire un clic droit sur `src/main/java/Main.java` → *Run As → Java Application*.

> **Note :** Si un affichage graphique est disponible, le tableau de bord Swing s'ouvre automatiquement. Dans un terminal sans serveur d'affichage (headless), l'application bascule sur le menu console.

---

## 2. Règles du jeu et objectifs

- **Objectif de victoire :** Atteindre le seuil de magie de Noël (`victoryThreshold`) avant la fin du nombre maximal de tours (`maxTurns`).
- **Condition de défaite :** La magie totale tombe sous ou à égalité du seuil de défaite (`defeatThreshold`), ou le nombre de tours est épuisé.
- **Arrêt anticipé :** Si le village contenait des lycanthropes (`Werewolf`) et que tous disparaissent, la simulation se termine.
- **Rôle du Père Noël :** À chaque tour, vous disposez d'un nombre limité d'actions (par défaut 3) pour examiner les bâtiments, demander leur entretien (s'ils sont sales et vides) ou transférer des personnages vers des bâtiments adaptés.

---

## 3. Scénario 1 — Jouer une partie manuellement en interface graphique (Swing)

1. **Observer le bandeau supérieur :**
   - Consultez le numéro du tour (`Tour X / Y`), les actions restantes, le chronomètre temps réel (`⏱ MM:SS` géré par `VillageClockThread`) et la barre de progression de magie.
   - Lisez le bandeau de conseil jaune : il signale les personnages affamés, épuisés, les bonshommes de neige qui fondent, ou les humanoïdes enfermés avec un lycanthrope.
2. **Transférer un personnage :**
   - Repérez la carte du bâtiment où se trouve un lutin (`Elf`) ou une fée (`ChristmasFairy`) reposé(e).
   - Cliquez sur **Transférer**, choisissez le personnage dans la liste puis sélectionnez le bâtiment de destination (ex. `Workshop` pour produire de la magie, `CandyShop` pour manger, `Chalet` pour se reposer).
   - Si les règles d'admission refusent le transfert (ex. mauvaise espèce, bâtiment fermé ou plein), une alerte s'affiche et aucune action n'est consommée.
3. **Annuler une erreur (`Annuler`) :**
   - Si vous venez d'effectuer un transfert non souhaité, cliquez sur **Annuler** : la commande (`TransferCommand`) est annulée et votre point d'action est restauré.
4. **Entretenir un bâtiment :**
   - Lorsqu'un bâtiment est vide et dégradé (`BAD` ou `FAIR`), cliquez sur **Nettoyer** pour restaurer sa propreté (`GOOD`).
5. **Passer au tour suivant :**
   - Cliquez sur **Tour suivant >>** pour exécuter les événements aléatoires, faire évoluer la colonie de lycanthropes et passer au tour suivant.

---

## 4. Scénario 2 — Utiliser le Mode Auto temps réel (Play / Pause, x1 / x2)

1. **Choisir une stratégie IA** dans la liste déroulante de l'en-tête :
   - **Auto: Prudent (`BalancedAutoStrategy`)** : sauve d'abord les personnages en danger (faim ≥ 70, fatigue ≥ 70, bonhomme de neige qui fond), sépare les humanoïdes des lycanthropes, nettoie les bâtiments `BAD` vides, puis envoie les travailleurs produire de la magie.
   - **Auto: Rapide (`SpeedrunAutoStrategy`)** : envoie prioritairement tous les travailleurs disponibles vers les bâtiments producteurs de magie (`Workshop`, `PostOffice`, `Shop`, `MagicSchool`).
2. **Action unique (`Auto-Action`) :**
   - Cliquez sur **Auto-Action** pour exécuter une seule décision recommandée par la stratégie choisie.
3. **Mode Auto continu (`▶ Play` / `⏸ Pause` et `x1` / `x2`) :**
   - Cliquez sur **`▶ Play`** : l'IA joue automatiquement les actions une par une (cadence **1,1 s par action en `x1`**) puis avance les tours afin que chaque décision reste lisible dans le journal d'événements et sur les cartes.
   - Cliquez sur **`x1`** pour passer en **`x2`** (cadence accélérée à **0,55 s par action**).
   - Cliquez à tout moment sur **`⏸ Pause`** pour reprendre la main manuellement. Le mode Auto s'arrête automatiquement en cas de victoire, défaite ou fin des tours.

---

## 5. Scénario 3 — Jouer en mode console (`SantaMenu`)

1. À chaque tour, le menu affiche les actions restantes et la barre de magie :
   - `1` : Examiner un bâtiment (affiche ses caractéristiques et occupants).
   - `2` : Demander l'entretien d'un bâtiment.
   - `3` : Transférer un personnage d'un bâtiment à un autre.
   - `4` : Afficher l'état complet du village (action gratuite).
   - `0` : Terminer le tour du Père Noël et lancer les événements du village.
2. En fin de simulation, le bilan indique `VICTOIRE`, `DÉFAITE` ou `TEMPS ÉCOULÉ` avec le score final de magie.
