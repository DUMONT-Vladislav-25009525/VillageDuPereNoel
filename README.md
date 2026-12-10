# VillageDuPereNoel

Simulation orientée objet en Java du **Village du Père Noël**, réalisée dans le cadre de la ressource **R3.04 — Qualité de développement** (IUT d'Aix-Marseille).

## Dépôt GitHub
- URL : https://github.com/DUMONT-Vladislav-25009525/VillageDuPereNoel

## Prérequis
- **Java 21** (ou supérieur)
- **Maven 3.9+** (ou import direct dans **Eclipse** / IntelliJ IDEA via `pom.xml`, `.project`, `.classpath`)

## Compilation, tests et exécution

```bash
# Compiler et exécuter les 187 tests unitaires + rapport JaCoCo
mvn test

# Générer la Javadoc complète (dans target/site/apidocs)
mvn javadoc:javadoc

# Lancer l'application (interface graphique Swing ou mode console selon l'environnement)
mvn compile exec:java -Dexec.mainClass="Main"
```

## Architecture des packages
- `village` : orchestration de la simulation (`Village`), acteur unique (`Santa`), interfaces console (`SantaMenu`) et graphique Swing (`VillageFrame`), patrons (`Observer`, `Command`, `Strategy`, `Singleton`), registre générique (`SimulationRegistry<T>`), thread horloge (`VillageClockThread`), exception métier (`SimulationException`).
- `buildings` (`buildings.rules`, `buildings.types`) : hiérarchie des bâtiments (`Building`), propreté (`Cleanliness`), activités (`Activity`), règles d'admission composables (`AdmissionRule`) et bâtiments concrets (`Workshop`, `CandyShop`, `Chalet`, `Enclosure`, `MagicSchool`, `Playground`, `PostOffice`, `Shop`, `Storage`, `SantaHouse`, `ClockTower`).
- `characters` (`characters.humanoids`, `characters.creatures`, `characters.creatures.werewolves`, `characters.interfaces`) : hiérarchie scellée (`Npc` `sealed` → `Humanoid`, `Creature`), interfaces comportementales (`Worker`, `Entertainable`, `FantasticBeing`), créatures et humanoïdes (`Elf`, `ChristmasFairy`, `PostmanElf`, `VisitingChild`, `Snowman`, `NorthSpirit`, `Reindeer`) et colonie de lycanthropes (`Werewolf`, `Pack`, `AlphaCouple`, `Howl`, `Rank`, `AgeCategory`).

## Documentation
- [Manuel d'utilisation (scénarios pas à pas)](docs/MANUEL_UTILISATEUR.md)
- [Diagramme UML automatique](docs/UML-auto.md)
- [Diagrammes UML (`characters` et `village`)](docs/UML.md)
- [Diagramme UML éditable draw.io (`village`)](docs/uml-village.drawio)
