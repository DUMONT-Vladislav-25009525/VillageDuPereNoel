# Clôture du projet — Simulation du Village du Père Noël

**Ressource R3.04 — Qualité de développement**  
**IUT d'Aix-Marseille — 10 décembre 2026**  
**Trinôme :** Béghin Timothée (`timothee.beghin@etu.univ-amu.fr`), Dumont Vladislav, Ikram  

---

## 1. Synthèse générale du projet

Ce projet avait pour objectif de concevoir et développer en Java une simulation orientée objet complète combinant la gestion du Village du Père Noël (*TD3*) et la dynamique sociale d'une colonie de lycanthropes (*TD4*). Au-delà des fonctionnalités attendues, l'enjeu portait sur la qualité logicielle : modularité des paquets, usage de patrons de conception adaptés, tests unitaires automatisés, couverture de code, intégration continue et documentation complète.

## 2. Bilan technique

L'application finale s'articule autour de trois paquets métiers (`characters`, `buildings`, `village`) et répond à l'ensemble des exigences techniques :
- **Modélisation Java avancée** : hiérarchie scellée (`Npc` `sealed` → `Humanoid`, `Creature`), généricité et itérateurs (`SimulationRegistry<T>`), exception dédiée (`SimulationException`), multithreading (`VillageClockThread`), algorithmes de tri (`Comparator` dans `Pack` et `Village`).
- **Patrons de conception** : intégration de 7 patrons (`Singleton`, `Composite`, `Template Method`, `Observer`, `Strategy`, `Command`, `MVC`).
- **Interface et jouabilité** : double interface (mode console `SantaMenu` et tableau de bord graphique Swing `VillageFrame` en plein écran avec panneau de journal redimensionnable, bouton `↻ Rejouer`, et Mode Auto temps réel `▶ Play`/`⏸ Pause` `x1`/`x2` piloté par une IA à score d'utilité `SmartAutoStrategy`).
- **Qualité et automatisation** : 188 tests unitaires JUnit 5 exécutés avec succès, suivi de couverture JaCoCo, pipeline GitHub Actions et génération automatique de Javadoc.

## 3. Problèmes rencontrés et analyse des causes

- **Complexité métier et effets de bord (`Werewolf` / `Pack` / `AlphaCouple`)** : la gestion de la transformation en humain et du départ d'un lycanthrope remet en cause les invariants de la meute (reconstitution du couple alpha, dissolution automatique lorsqu'il n'y a plus assez de mâles et de femelles adultes, détachement de l'enclos).
- **Reprise de code en équipe** : intervenir sur des classes écrites par des coéquipiers (notamment autour de la colonie et des règles d'admission) a nécessité une phase d'appropriation pour éviter les régressions.
- **Régressions lors des refactorings** : le renommage complet de la base de code en anglais et l'introduction des patrons de conception ont temporairement cassé plusieurs assertions de tests et règles d'admission, nécessitant une vérification systématique via JUnit.
- **Contraintes calendaires et disponibilité** : les deux dernières semaines ont coïncidé avec une période d'examens dense, réduisant les créneaux de travail synchrone et compliquant la coordination en trinôme.

## 4. Écarts avec les prévisions initiales

- **Priorisation du cœur fonctionnel sur les fonctionnalités bonus** : plusieurs pistes envisagées en cours de projet (sauvegarde/chargement de partie, mini-IA de chat conversationnel, tableau des scores persistant) ont été reportées ou laissées en issues GitHub afin de sécuriser la simulation principale, le Mode Auto temps réel et la couverture de tests.
- **Harmonisation tardive du nommage en anglais** : le passage intégral des identifiants en anglais (`Npc`, `Elf`, `Werewolf`, `CandyShop`, `Santa`, etc.) a été finalisé en fin de projet, ce qui a demandé un effort supplémentaire d'adaptation des tests.

## 5. Mesures d'amélioration

- **Modélisation amont des cas limites** : formaliser davantage les diagrammes d'états-transitions (notamment pour la dissolution de meute et le couple alpha) avant l'implémentation.
- **Revues de code et CI dès le premier jour** : imposer des Pull Requests courtes avec exécution systématique de `mvn test` dès le début du projet pour détecter toute régression immédiatement.
- **Planification et synchronisation** : anticiper les semaines d'examens dans le rétroplanning en livrant le noyau métier plus tôt et en instaurant de courts points de synchronisation réguliers.
