# UML généré automatiquement (`main`)

> Ce fichier est mis à jour automatiquement par GitHub Actions à chaque merge sur `main`.

## Vue d'ensemble par package (actuel)
- **(default)** : `Main` (class)
- **buildings** : `Activity` (enum), `ActivityTest` (class), `AdmissionTest` (class), `Building` (class), `BuildingTest` (class), `Cleanliness` (enum), `EnclosurePackTest` (class), `StorageTest` (class)
- **buildings.rules** : `AdmissionRule` (interface), `AllRule` (class), `AndRule` (class), `CreatureRule` (class), `EntertainingRule` (class), `FantasticRule` (class), `HumanoidRule` (class), `OrRule` (class), `PostmanElfRule` (class), `SameGenderRule` (class), `SameSpeciesRule` (class)
- **buildings.types** : `CandyShop` (class), `Chalet` (class), `ClockTower` (class), `Enclosure` (class), `MagicSchool` (class), `Playground` (class), `PostOffice` (class), `SantaHouse` (class), `Shop` (class), `Storage` (class), `Workshop` (class)
- **characters** : `Creature` (class), `CreatureDevourTest` (class), `DeadlyEncounter` (class), `DeadlyEncounterTest` (class), `Food` (enum), `Gender` (enum), `Humanoid` (class), `NoiseLevel` (enum), `NoiseLevelTest` (class), `NpcSubclassesTest` (class), `NpcTest` (class), `PranksterElfTest` (class)
- **characters.creatures** : `NorthSpirit` (class), `Reindeer` (class), `Snowman` (class)
- **characters.creatures.werewolves** : `AgeCategory` (enum), `AgeCategoryTest` (class), `AlphaCouple` (class), `AlphaCoupleTest` (class), `Couple` (class), `Howl` (class), `HowlTest` (class), `HowlType` (enum), `HowlTypeTest` (class), `Pack` (class), `PackHierarchyTest` (class), `PackTest` (class), `Rank` (enum), `RankTest` (class), `Werewolf` (class), `WerewolfTest` (class)
- **characters.humanoids** : `ChristmasFairy` (class), `Elf` (class), `Human` (class), `PostmanElf` (class), `Prank` (enum), `VisitingChild` (class)
- **characters.interfaces** : `Entertainable` (interface), `FantasticBeing` (interface), `Worker` (interface)
- **village** : `AutoPlayStrategy` (interface), `AutoPlayTest` (class), `BalancedAutoStrategy` (class), `DesignPatternsTest` (class), `GradingCriteriaTest` (class), `MaintainCommand` (class), `Santa` (class), `SantaCommand` (interface), `SantaMenu` (class), `SantaMenuTest` (class), `SantaTest` (class), `SimulationException` (class), `SimulationIntegrationTest` (class), `SmartAutoStrategy` (class), `SpeedrunAutoStrategy` (class), `TransferCommand` (class), `Village` (class), `VillageClockThread` (class), `VillageFrame` (class), `VillageObserver` (interface), `VillageTest` (class), `WerewolfColonyTest` (class)

## Diagramme de classes actuel

```mermaid
classDiagram
    class Main {
        +main(String[] args)$ void
        +launchGui()$ void
        +createDefaultVillage()$ Village
        -placeRandomly(Npc npc, List~Building~ candidates, Random rng)$ void
    }
    class Activity {
        <<enumeration>>
        REST
        EAT
        WORK
        ENTERTAIN
        FANTASTIC_BEHAVIOR
        +execute(Npc p) void
    }
    class ActivityTest {
        ~lesActivitesProfessionnellesEtFantastiquesSortentDuReposEtAugmententLaMagie() void
        ~unEnfantSeDivertitDansUneConfiserieEtPendantChaqueTour() void
        ~unEnfantSeDivertitPuisSeReposeDansUnChalet() void
    }
    class AdmissionTest {
        -personnageLutin(String name, Gender gender)$ Elf
        -renne(String name)$ Reindeer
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
    class Building {
        <<abstract>>
        -double area
        -int capacity
        -Cleanliness cleanliness
        -List~Npc~ characters
        -List~AdmissionRule~ rules
        -List~Activity~ activities
        -int visites
        -boolean open
        #Building(double area, int capacity, List~Activity~ activities, List~AdmissionRule~ rules, boolean open)
        #Building(double area, int capacity, List~Activity~ activities, List~AdmissionRule~ rules)
        -isAdmitted(Npc p) boolean
        -executeActivities(Npc p) void
        +canWelcome(Npc p) boolean
        +welcome(Npc p) boolean
        +transfer(Npc p, Building destination) boolean
        +simulationTurn() void
        +leave(Npc p) boolean
        +removeCharacter(Npc p) boolean
        +degradeCleanliness() void
        +isStorage() boolean
        +restock(Food nourriture, int quantite) boolean
        #degrade() void
        +dirty() void
        +canBeMaintained() boolean
        +maintain() boolean
        +getCharacterCount() int
        +getCharacters() List~Npc~
        +getArea() double
        +getCapacity() int
        +getName() String
        +getCleanliness() Cleanliness
        +isOpen() boolean
        +open() void
        +close() void
        +displayCharacteristics() String
        +display() void
    }
    class BuildingTest {
        -personnage(String name)$ Npc
        ~accueillirNecessiteBatimentOuvertEtEnregistrePersonnage() void
        ~accueilRespecteLaCapaciteMaximale() void
        ~affichageContientLesCaracteristiquesDuBatimentEtDeSesOccupants() void
        ~transfertRestaurePersonnageSiDestinationRefuse() void
        ~entretienReussitSeulementSiBatimentEstSaleEtVide() void
    }
    class Cleanliness {
        <<enumeration>>
    }
    class EnclosurePackTest {
        ~enclosAcceptsOnePackAndRefusesSecondPack() void
        ~enclosRefusesLycanthropeFromAnotherPackAndSyncsOnAddAndRemove() void
        ~enclosSyncsTransferAndProtectsAlphaCouple() void
        ~enclosWithNonLycanthropeRefusesPackAttachmentAndDisplaysDetails() void
        ~samePackCannotBeAttachedToTwoEnclosuresAndTransferBetweenPacksWorks() void
    }
    class StorageTest {
        ~stockEstTypeLimiteEtPeutEtreRetire() void
    }
    class AdmissionRule {
        <<interface>>
        +allows(Building b, Npc p)* boolean
    }
    class AllRule {
        +allows(Building b, Npc p) boolean
    }
    class AndRule {
        -List~AdmissionRule~ rules
        +AndRule(AdmissionRule... rules)
        +allows(Building batiment, Npc personnage) boolean
    }
    class CreatureRule {
        +allows(Building b, Npc p) boolean
    }
    class EntertainingRule {
        +allows(Building b, Npc p) boolean
    }
    class FantasticRule {
        +allows(Building b, Npc p) boolean
    }
    class HumanoidRule {
        +allows(Building b, Npc p) boolean
    }
    class OrRule {
        -List~AdmissionRule~ rules
        +OrRule(AdmissionRule... rules)
        +allows(Building batiment, Npc personnage) boolean
    }
    class PostmanElfRule {
        +allows(Building b, Npc p) boolean
    }
    class SameGenderRule {
        +allows(Building b, Npc p) boolean
    }
    class SameSpeciesRule {
        +allows(Building b, Npc p) boolean
    }
    class CandyShop {
        -double SUPERFICIE$
        -int CAPACITE$
        +CandyShop()
    }
    class Chalet {
        -double SUPERFICIE$
        -int CAPACITE$
        +Chalet()
    }
    class ClockTower {
        -ClockTower INSTANCE$
        -double SUPERFICIE$
        -ClockTower()
        +getInstance()$ ClockTower
        +displayTotalMagic(int magieTotale) void
        +tellTime() void
    }
    class Enclosure {
        -double SUPERFICIE$
        -int CAPACITE$
        -Set~Pack~ ATTACHED_PACKS$
        -Pack pack
        +Enclosure()
        +Enclosure(boolean open)
        -createAdmissionRule()$ AdmissionRule
        -allowsPackAdmission(Npc personnage) boolean
        +getPack() Pack
        -detachIfDissolved() void
        +attachPack(Pack newPack) boolean
        -hasMemberInOtherBuilding(Pack candidatePack) boolean
        #degrade() void
        +leave(Npc p) boolean
        +transfer(Npc p, Building destination) boolean
        +displayCharacteristics() String
    }
    class MagicSchool {
        -double SUPERFICIE$
        -int CAPACITE$
        +MagicSchool()
    }
    class Playground {
        -double SUPERFICIE$
        -int CAPACITE$
        -boolean OUVERT$
        +Playground()
        #degrade() void
    }
    class PostOffice {
        -double SUPERFICIE$
        -int CAPACITE$
        +PostOffice()
    }
    class SantaHouse {
        -double SUPERFICIE$
        -SantaHouse INSTANCE$
        -SantaHouse()
        +getInstance()$ SantaHouse
    }
    class Shop {
        -double SUPERFICIE$
        -int CAPACITE$
        +Shop()
    }
    class Storage {
        -double SUPERFICIE$
        -int CAPACITE$
        -int CAPACITE_STOCK$
        -Map~Food, Integer~ stockNourriture
        +Storage()
        #degrade() void
        +dirty() void
        +restock(Food nourriture, int quantite) boolean
        +isStorage() boolean
        +consumeFood(Food nourriture, int quantite) boolean
        +displayStock() void
    }
    class Workshop {
        -double SUPERFICIE$
        -int CAPACITE$
        +Workshop()
    }
    class Creature {
        <<abstract>>
        +Creature(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
        +devour(Humanoid h) void
    }
    class CreatureDevourTest {
        ~devorerReussitALExterieurEtTueLaVictime() void
        ~devorerReussitDansUnMemeBatimentEtEvinceLaVictime() void
        ~devorerPeutMangerUnHumanoideEnReposAuMemeEndroit() void
        ~devorerLeveExceptionSiCreatureEnReposOuDecedee() void
        ~devorerLeveExceptionSiHumanoideNullOuDejaDecede() void
        ~devorerLeveExceptionSiLesPersonnagesNeSontPasAuMemeEndroit() void
    }
    class DeadlyEncounter {
        -double PROBA_BASE$
        -double BONUS_REPOS$
        -double BONUS_BRUIT$
        -double BONUS_LYCANTHROPE$
        -int PEUR$
        -Random random
        +DeadlyEncounter()
        +DeadlyEncounter(Random random)
        -computeProbability(Humanoid h, Creature c)$ double
        +occur(Humanoid h, Creature c) void
    }
    class DeadlyEncounterTest {
        -randomFixe(double valeur)$ Random
        ~constructeurParDefautEstUtilisable() void
        ~seDeroulerValideLesPreconditions() void
        ~probabiliteDeBasePourCreatureNonLycanthropeEtHumanoideCalmeEveillé() void
        ~probabiliteAugmenteSiHumanoideEstBruyant() void
        ~probabiliteAugmenteSiHumanoideEstEnReposSansCumulerLeBruit() void
        ~probabiliteCumuleBonusLycanthropeAvecCalmeBruitOuRepos() void
        ~devorationDansUnBatimentEffraieUniquementLesAutresHumanoidesDuMemeBatiment() void
        ~rencontreALExterieurSansEchecOuSansDevorationNeReduitPasLaMagie() void
    }
    class Food {
        <<enumeration>>
        COOKIES
        HOT_CHOCOLATE
        MARSHMALLOWS
        OATMEAL
        CANDIES
        CANDY_CANE
        -String name
        -int nutritionalValue
        ~Food(String name, int nutritionalValue)
        +getNutritionalValue() int
        +getName() String
        +toString() String
    }
    class Gender {
        <<enumeration>>
    }
    class Humanoid {
        <<abstract>>
        +Humanoid(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
    }
    class NoiseLevel {
        <<enumeration>>
    }
    class NoiseLevelTest {
        ~enumExposeCalmeEtBruyant() void
        ~personnageEstCalmeParDefaut() void
        ~etreBruyantRendBruyantHorsReposEtRejetteReposOuDeces() void
        ~emettreSonRendBruyantSeulementSiPersonnageNestPasEnRepos() void
        ~seMettreEnActiviteRendBruyantEtSeDeplacerRemetCalme() void
        ~bonhommeDeNeigeGereSaBruyanceEntreActiviteEtRepos() void
        ~mourirEtSetBruyanceMettentAJourBruyance() void
    }
    class NpcSubclassesTest {
        ~lutinEmetSonEtExecuteSesActionsAvecBornageEtVerificationRepos() void
        ~feeDeNoelEmetSonEtExecuteSesActions() void
        ~elfePostierEmetSonEtTravaille() void
        ~enfantVisiteurEmetSonEtSeDivertit() void
        ~creaturesEmettentLeurSonEtRespectentRepos() void
        ~nourritureExposeNomValeurNutritiveEtToString() void
        ~sousClassesDecedeesRejettentLeursActions() void
        ~bonhommeDeNeigeFondCompletementEnInterieurParActionSansException() void
        ~bonhommeDeNeigeFondCompletementEnInterieurParReposSansException() void
        ~bonhommeDeNeigeRecupereSaFraicheurEnExterieurAvecPlafondADix() void
        ~actionsDesSousClassesTuentSansExceptionQuandFaimOuFatigueAtteintCent() void
    }
    class NpcTest {
        -creerPersonnage(int age, int faim, int fatigue, int magie, boolean resting)$ Npc
        ~constructeurEtSettersBornentLAgeEtLesIndicateurs() void
        ~setAgeAccepteZeroEtBorneLesValeursNegativesAZero() void
        ~indicateursRestentBornesEntreZeroEtCentLorsDesVariations() void
        ~variationsNegativesLeventIllegalArgumentException() void
        ~seReposerMetEnReposEtDiminueFatigueEtMagieAvecBornageAZero() void
        ~verifierNonReposEtSeMettreEnActiviteGerentLEtatDeRepos() void
        ~seRestaurerDiminueLaFaimEtBorneAZero() void
        ~seRestaurerLeveDesExceptionsSiEnReposOuNourritureNulle() void
        ~seDeplacerDepuisExterieurVersBatimentOuvertEtAdmissibleMetAJourLocalisation() void
        ~seDeplacerDepuisExterieurVersBatimentFermeGardeLocalisationNull() void
        ~seDeplacerDepuisExterieurVersBatimentRefusantLePersonnageGardeLocalisationNull() void
        ~seDeplacerEntreDeuxBatimentsOuvertsTransfereLePersonnage() void
        ~seDeplacerVersBatimentRefusantDepuisUnBatimentConserveAncienneLocalisation() void
        ~seDeplacerVersNullDepuisUnBatimentFaitQuitterLeBatiment() void
        ~seDeplacerVersNullDepuisExterieurLaisseLocalisationNull() void
        ~seDeplacerVersLeMemeBatimentConserveUneUniquePresenceEtNeReexecutePasLesActivites() void
        ~seDeplacerDepuisUnBatimentVersBatimentInadmissibleConserveAncienneLocalisation() void
        ~seDeplacerVersBatimentPleinRefuseEntreeEtConserveAncienneLocalisation() void
        ~toStringContientLesInformationsDuPersonnage() void
        ~isEnVieEtMourirSansBatimentMettentAJourEtatDeVie() void
        ~mourirFaitSortirLePersonnageDuBatiment() void
        ~personnageDecedeRejetteToutesLesActions() void
        ~constructeurAvecFaimOuFatigueACentTueLePersonnage() void
        ~atteindreCentDeFaimTueLePersonnageEtLeFaitQuitterSonBatiment() void
        ~atteindreCentDeFatigueTueLePersonnageEtLeFaitQuitterSonBatiment() void
        ~setIndicateurFaimEtFatigueACentTuentLePersonnage() void
    }
    class PranksterElfTest {
        ~lutinEstNormalParDefautEtChangeEtatEtSonEnDevenantFarceur() void
        ~faireUneFarceLeveIllegalStateExceptionSiLutinNestPasFarceur() void
        ~faireUneFarceALExterieurNeModifieAucunPersonnage() void
        ~faireUneFarceAugmenteMagieDesAutresHumanoidesEtBaisseCelleDesCreaturesDuMemeBatiment() void
        ~faireUneFarceBorneLaMagieEntreZeroEtCent() void
        ~faireUneFarceAvecFarceNulleDansUnBatimentLeveIllegalArgumentException() void
        ~faireUneFarceEnReposLeveIllegalStateException() void
        ~faireUneFarceEnLieuDeTravailNAugmentePasLaMagieDesHumanoides() void
        ~farceExposeLesNiveauxAttendus() void
        ~faireUneFarceRendLeLutinBruyant() void
    }
    class NorthSpirit {
        +NorthSpirit(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
        #produceSound() String
        +actAsFantasticBeing() void
    }
    class Reindeer {
        +Reindeer(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
        #produceSound() String
    }
    class Snowman {
        -int freshness
        +Snowman(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
        +getFreshness() int
        +increaseFreshness() void
        +decreaseFreshness() void
        -updateFreshness() void
        +isIndoors() boolean
        #produceSound() String
        +actAsFantasticBeing() void
        +rest() void
        +startActivity() void
    }
    class AgeCategory {
        <<enumeration>>
        YOUNG
        ADULT
        OLD
        -String label
        -int ageMinimum
        ~AgeCategory(String label, int ageMinimum)
        +fromAge(int age)$ AgeCategory
        +toString() String
    }
    class AgeCategoryTest {
        ~ageThresholdsAreInclusiveAtCategoryBoundaries() void
        ~negativeAgeIsRejected() void
        ~lycanthropeCategoryTracksItsAge() void
    }
    class AlphaCouple {
        -List~String~ OFFSPRING_NAMES$
        -List~String~ OFFSPRING_NAMES_SUFFIXES$
        +AlphaCouple(Werewolf male, Werewolf female)
        -AlphaCouple(Werewolf male, Werewolf female, boolean validateStrengthOrder)
        +form(Pack pack)$ AlphaCouple
        +form(Werewolf male)$ AlphaCouple
        +reconstituteAfterDominance(Werewolf newAlpha) AlphaCouple
        +reformAfterMaleLeft() AlphaCouple
        +reformAfterFemaleLeft() AlphaCouple
        +getMale() Werewolf
        +getFemale() Werewolf
        -resolvePack() Pack
        -strongestAdultByStrength(Pack pack, Gender gender)$ Werewolf
        -strongestAdultFemaleExcluding(Pack pack, Werewolf excluded)$ Werewolf
        -strongestAdultByLevel(Pack pack, Gender gender)$ Werewolf
        -isAdultAndAlive(Werewolf lycanthrope)$ boolean
        +reproduce() List~Werewolf~
    }
    class AlphaCoupleTest {
        -createLycanthrope(String name, Gender gender, int age, int strength) Werewolf
        ~formsWithTheStrongestAdultMaleAndFemale() void
        ~requiresTheMaleButNotTheFemaleToHaveAlphaRank() void
        ~constructorRejectsSameSexPairs() void
        ~constructorRejectsNullOrIdenticalMembers() void
        ~constructorRejectsMembersFromDifferentPacks() void
        ~constructorRejectsDeadOrYoungMembers() void
        ~reconstitutesAfterDominanceWithTheHighestLevelAdultFemale() void
        ~failedReconstitutionDoesNotDemoteTheCurrentAlphaCouple() void
        ~reproductionCreatesOneToSevenYoungWithTheAvailableRank() void
        ~newbornsAreGammaWhenThePackAlreadyHasBetas() void
        ~leavingAlphaMaleReformsAlphaCoupleOrDissolvesWhenOnlyOneSexRemains() void
        ~leavingAlphaFemaleReformsAlphaCoupleWithStrongestFemale() void
    }
    class Couple {
        -Werewolf firstWerewolf
        -Werewolf secondWerewolf
        +Couple(Werewolf firstWerewolf, Werewolf secondWerewolf)
        +getFirstWerewolf() Werewolf
        +getSecondWerewolf() Werewolf
        +toString() String
    }
    class Howl {
        -HowlType type
        -Werewolf sender
        -boolean response
        +Howl(HowlType type, Werewolf sender, boolean response)
        +Howl(HowlType type, Werewolf sender)
        +getType() HowlType
        +getSender() Werewolf
        +isResponse() boolean
    }
    class HowlTest {
        -createLycanthrope() Werewolf
        ~storesItsTypeAndSender() void
        ~requiresBothTypeAndSender() void
        ~rejectsADeadSender() void
        ~solitaryLycanthropeHearsItsOwnHowl() void
        ~belongingHowlTriggersResponseWithoutInfiniteLoop() void
        ~deadLycanthropeIgnoresHowlWithoutException() void
    }
    class HowlType {
        <<enumeration>>
        BELONGING
        DOMINATION
        SUBMISSION
        AGGRESSION
        -String label
        ~HowlType(String label)
        +toString() String
    }
    class HowlTypeTest {
        ~howlTypesUseEnglishNamesAndFrenchDisplayLabels() void
    }
    class Pack {
        +int DOMINATION_LOSS_THRESHOLD$
        +double OMEGA_STRENGTH_RATIO$
        -String name
        -List~Werewolf~ members
        -AlphaCouple alphaCouple
        -boolean dissolved
        +Pack(String name)
        +getName() String
        +getMembers() List~Werewolf~
        +getAlphaCouple() AlphaCouple
        ~setAlphaCouple(AlphaCouple alphaCouple) void
        +isDissolved() boolean
        +hasBothSexesAlive() boolean
        +dissolve() void
        +add(Werewolf lycanthrope) boolean
        +assignRank(Werewolf lycanthrope, Rank rank) void
        +isInAlphaCouple(Werewolf lycanthrope) boolean
        +clearAlphaCouple() void
        +remove(Werewolf lycanthrope) boolean
        +displayCharacteristics() String
        +display() void
        ~broadcast(Howl howl) void
        +createHierarchy(Collection~Werewolf~ werewolves) void
        +formAlphaCouple(Werewolf alphaMale) AlphaCouple
        +attemptDomination(Werewolf aggressor, Werewolf target) boolean
        +decreaseRanks() void
        +declareOmegas() void
        -findStrongestAdult(Gender gender) Werewolf
        -countBySexAndRank(Gender gender, Rank rank) int
    }
    class PackHierarchyTest {
        -wolf(String name, Gender gender, int age, int strength, double impetuosity) Werewolf
        ~createHierarchyElectsAlphaCoupleAndRanksByLevel() void
        ~dominationRefusedAgainstAlphaFemaleOrTooStrongTarget() void
        ~successfulDominationSwapsRanksUpdatesFactorsAndDoesNotKill() void
        ~failedDominationTriggersAggressionLowersAggressorFactorAndDoesNotKill() void
        ~dominatingAlphaMaleFormsNewCoupleAndDethronedFemaleTakesExPartnersRank() void
        ~decreaseRanksDemotesBelowThresholdExceptLastOfSexAtRank() void
        ~declareOmegasMarksWeakAdultsAsOmega() void
        ~higherRankedDominatingOmegaKeepsHigherRankAndNonAdultCannotChallengeAlpha() void
    }
    class PackTest {
        -createLycanthrope(String name) Werewolf
        ~requiresANonBlankName() void
        ~addAndRemoveKeepMembershipInSync() void
        ~duplicateAddIsRejectedAndAddingToAnotherPackMovesMember() void
        ~ranksCanOnlyBeAssignedToMembersAndAreClearedWhenLeaving() void
        ~broadcastReachesLivingMembersAndRemovesDeadMembers() void
        ~membersListCannotBeModifiedDirectly() void
        ~hasBothSexesAliveAndDissolveWorkCorrectly() void
        ~alphaCoupleDisplaysDetailsAndRemovingLastMaleDissolvesPack() void
    }
    class Rank {
        <<enumeration>>
        ALPHA
        BETA
        GAMMA
        DELTA
        EPSILON
        ZETA
        ETA
        THETA
        IOTA
        KAPPA
        LAMBDA
        MU
        NU
        XI
        OMICRON
        PI
        RHO
        SIGMA
        TAU
        UPSILON
        PHI
        CHI
        PSI
        OMEGA
        -String symbol
        ~Rank(String symbol)
        +getSymbol() String
        +isHigherThan(Rank other) boolean
        +isLowerThan(Rank other) boolean
        +getLowerRank() Rank
        +getHigherRank() Rank
        +toString() String
    }
    class RankTest {
        ~ranksAreOrderedFromAlphaToOmega() void
        ~adjacentRanksFollowTheDominanceOrder() void
        ~ranksCompareByTheirMeaningInTheDominanceHierarchy() void
        ~everyRankHasItsGreekSymbolAndDisplaysIt() void
    }
    class Werewolf {
        -int MIN_STRENGTH$
        -int MAX_STRENGTH$
        -double MIN_IMPETUOSITY_FACTOR$
        -double MAX_IMPETUOSITY_FACTOR$
        ~double MAX_TRANSFORMATION_LEVEL$
        -int strength
        -int dominationsExercised
        -int dominationsSuffered
        -Rank rank
        -double impetuosityFactor
        -Pack pack
        -Howl lastHeardHowl
        -Random random
        +Werewolf(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
        +Werewolf(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting, int strength, double impetuosityFactor)
        -validateGender(Gender gender)$ Gender
        +setGender(Gender gender) void
        #produceSound() String
        +actAsFantasticBeing() void
        +getAgeCategory() AgeCategory
        +getStrength() int
        +setStrength(int strength) void
        +getDominationFactor() int
        ~registerDominationExercised() void
        ~registerDominationSuffered() void
        +getRank() Rank
        ~setRank(Rank rank) void
        +computeLevel() int
        +getImpetuosityFactor() double
        +setImpetuosityFactor(double impetuosityFactor) void
        +getPack() Pack
        ~setPack(Pack pack) void
        +getLastHeardHowl() Howl
        +display() void
        +getCharacteristics() String
        +howl(HowlType type) void
        +hear(Howl howl) void
        +leavePack() void
        -getTransformationProbability() double
        +transform() Optional~Human~
        ~transform(Random rng) Optional~Human~
        +transformIntoHuman() Human
    }
    class WerewolfTest {
        -createLycanthrope(String name) Werewolf
        ~levelUsesAgeStrengthDominationFactorAndRank() void
        ~ageCategoryIsDerivedFromTheInheritedAge() void
        ~otherSexIsRejected() void
        ~solitaryLycanthropeHasNoRankOrPack() void
        ~strengthAndImpetuosityMustStayWithinTheirRanges() void
        ~fantasticalActivityUsesTheLycanthropeBehavior() void
        ~leavingPackRemovesLycanthropeFromBothSides() void
        ~howlIsDeliveredToEveryPackMemberIncludingSender() void
        ~transformationCreatesHumanWithInheritedCharacteristics() void
        ~transformationRemovesLycanthropeFromPack() void
        ~transformIntoHumanThrowsWhenDead() void
        ~transformReturnsEmptyWhenDead() void
        ~transformRespectsProbabilityWithRandom() void
    }
    class ChristmasFairy {
        +ChristmasFairy(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
        #produceSound() String
        +actAsFantasticBeing() void
        +work() void
    }
    class Elf {
        -boolean prankster
        +Elf(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
        #produceSound() String
        +isPrankster() boolean
        +becomePrankster() void
        +becomeNormal() void
        +playPrank(Prank farce) void
        +entertain() void
        +actAsFantasticBeing() void
        +work() void
    }
    class Human {
        +Human(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
        #produceSound() String
    }
    class PostmanElf {
        +PostmanElf(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
        #produceSound() String
        +work() void
    }
    class Prank {
        <<enumeration>>
        MAGIC_MILK
        SOCK_SOUP
        TOILET_PAPER_ROLL
        GOOGLY_EYES
        ZIPLINE
        -int niveau
        ~Prank(int niveau)
        +getLevel() int
    }
    class VisitingChild {
        +VisitingChild(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting)
        #produceSound() String
        +entertain() void
    }
    class Entertainable {
        <<interface>>
        +entertain()* void
    }
    class FantasticBeing {
        <<interface>>
        +actAsFantasticBeing()* void
    }
    class Worker {
        <<interface>>
        +work()* void
    }
    class AutoPlayStrategy {
        <<interface>>
        +chooseNextAction(Village village, Santa santa)* SantaCommand
        +getName()* String
    }
    class AutoPlayTest {
        ~maintainCommandCleansDirtyEmptyBuildingAndSupportsUndo() void
        ~maintainCommandRejectsNullArguments() void
        ~balancedStrategyPrioritizesCleaningEmptyBadBuildingBeforeWork() void
        ~speedrunStrategyMovesElfToWorkshopAndReachesVictory() void
        ~smartStrategyWinsMainVillageScenario() void
    }
    class BalancedAutoStrategy {
        +getName() String
        +chooseNextAction(Village village, Santa santa) SantaCommand
        -findBuilding(Village village, Class~? extends Building~ type, Npc candidate) Building
        -findRestBuilding(Village village, Npc p, Building origin) Building
    }
    class DesignPatternsTest {
        ~observerIsNotifiedWhenRandomEventsRun() void
        ~transferCommandExecutesAndUndoesTransfer() void
        ~autoPlayStrategiesChooseAppropriateActions() void
        ~strategiesDoNotSendNonFantasticCharactersToMagicSchool() void
    }
    class GradingCriteriaTest {
        ~personnageHierarchyIsSealedToHumanoideAndCreature() void
        ~genericRegistryUsesLinkedHashSetAndExplicitIteratorRemoval() void
        ~villageClockThreadTicksAndStopsCleanly() void
    }
    class MaintainCommand {
        -Santa santa
        -Village village
        -Building building
        -boolean executed
        +MaintainCommand(Santa santa, Village village, Building building)
        +execute() boolean
        +undo() void
        +getDescription() String
    }
    class Santa {
        -Santa INSTANCE$
        -Santa()
        +getInstance()$ Santa
        +examineBuilding(Building building) void
        +requestMaintenance(Building building) boolean
        +transferCharacter(Npc character, Building origin, Building destination) boolean
    }
    class SantaCommand {
        <<interface>>
        +execute()* boolean
        +undo()* void
        +getDescription()* String
    }
    class SantaMenu {
        -Scanner scanner
        -int maxActionsPerTurn
        +SantaMenu(Scanner scanner, int maxActionsPerTurn)
        +getMaxActionsPerTurn() int
        +playTurn(Village village) void
        -chooseBuilding(Village village, String message) Building
        -chooseCharacter(Village village, Building building) Npc
        -readInt() int
    }
    class SantaMenuTest {
        ~playTurnSupportsExamineMaintainTransferDisplayAndInvalidInput() void
    }
    class SantaTest {
        ~pereNoelIsSingleton() void
        ~requestMaintenanceOnlyWorksWhenDirtyAndEmpty() void
        ~transferCharacterMovesCharacter() void
        ~refusedTransferKeepsCharacterInOrigin() void
        ~nullBuildingThrowsException() void
        ~nullTransferArgumentsThrowException() void
    }
    class SimulationException {
        +SimulationException(String message)
        +SimulationException(String message, Throwable cause)
    }
    class SimulationIntegrationTest {
        -randomFixe(double valeur)$ Random
        ~bruyanceEtRencontreFunebreImpactentLaMagieEtLaDefaiteDuVillage() void
        ~mortParFaimDansUnBatimentEvinceLePersonnageEtPermetLEntretien() void
        ~entreeEnChaletAvecFaimCritiqueTueSansPlanterLaSuiteDesActivites() void
        ~runRandomEventsSupporteLaMortParFaimOuFatigue() void
    }
    class SmartAutoStrategy {
        +getName() String
        +chooseNextAction(Village village, Santa santa) SantaCommand
        -findBestMagicBuilding(Village village, Building origin, Npc p) Building
        -findBestTarget(Village village, Class~? extends Building~ type, Building origin, Npc p) Building
        -findBestRestTarget(Village village, Building origin, Npc p) Building
    }
    class SpeedrunAutoStrategy {
        +getName() String
        +chooseNextAction(Village village, Santa santa) SantaCommand
        -findOpenBuilding(Village village, Class~? extends Building~ type) Building
    }
    class TransferCommand {
        -Santa santa
        -Village village
        -Npc character
        -Building origin
        -Building destination
        -boolean executed
        +TransferCommand(Santa santa, Village village, Npc character, Building origin, Building destination)
        +execute() boolean
        +undo() void
        +getDescription() String
    }
    class Village {
        -int DEFAULT_MAX_TURNS$
        -String name
        -Santa santa
        -double maxArea
        -int maxCapacity
        -List~Building~ buildings
        -Map~Building, String~ buildingNames
        -int victoryThreshold
        -int defeatThreshold
        -int maxTurns
        -Random random
        -List~VillageObserver~ observers
        -int YEAR_LENGTH$
        -int MATING_START$
        -int MATING_DURATION$
        -double DOMINATION_CHANCE$
        -double SOLITARY_OMEGA_CHANCE$
        -double AGING_CHANCE$
        -double RANDOM_HOWL_CHANCE$
        -double TRANSFORM_CHANCE$
        +Village(String name, double maxArea, int maxCapacity, int victoryThreshold, int defeatThreshold)
        +Village(String name, double maxArea, int maxCapacity, int victoryThreshold, int defeatThreshold, int maxTurns)
        +getName() String
        +getSanta() Santa
        +getMaxArea() double
        +getMaxCapacity() int
        +getVictoryThreshold() int
        +getDefeatThreshold() int
        +getMaxTurns() int
        +getBuildings() List~Building~
        +addObserver(VillageObserver observer) void
        +removeObserver(VillageObserver observer) void
        +notifyObservers() void
        +addBuilding(Building building) boolean
        +addBuilding(Building building, String displayName) boolean
        +getBuildingName(Building building) String
        +getCharacterCount() int
        +displayCharacterCount() void
        +displayAllBuildingCharacters() void
        +calculateTotalMagic() int
        +isVictory() boolean
        +isDefeat() boolean
        +isGameOver() boolean
        +formatMagicBar() String
        +isMatingSeason(int turn)$ boolean
        +isMatingSeasonStart(int turn)$ boolean
        +reproducePacks() void
        -reproduceWithRoom(Pack pack, AlphaCouple alphaCouple, Building host) List~Werewolf~
        -compareByRankThenStrength(Werewolf first, Werewolf second)$ int
        +runRandomEvents() void
        -grimEncounter(Building building) void
        -displayAlerts() void
        +startSimulation(SantaMenu menu) void
        +hasLivingWerewolves() boolean
        +foundPackIfReady(Enclosure enclos) Pack
        +updateWerewolfColony(int turn) void
        +displayAllPacks() void
        -collectActivePacks() List~Pack~
        -welcomeTransformedHuman(Human human) void
    }
    class VillageClockThread {
        -long intervalMs
        -Runnable onTick
        -boolean running
        +VillageClockThread(long intervalMs, Runnable onTick)
        +run() void
        +stopClock() void
        +isRunning() boolean
    }
    class VillageFrame {
        -Village village
        -Santa santa
        -int maxActionsPerTurn
        -Deque~SantaCommand~ undoStack
        -AutoPlayStrategy autoStrategy
        -int currentTurn
        -int remainingActions
        -JLabel turnLabel
        -JLabel actionsLabel
        -JLabel clockLabel
        -JProgressBar magicBar
        -JLabel advisorLabel
        -JPanel buildingsGrid
        -JTextArea logArea
        -JButton undoButton
        -JButton autoActionButton
        -JButton autoPlayButton
        -JButton speedButton
        -JButton restartButton
        -JButton nextTurnButton
        -Timer autoPlayTimer
        -VillageClockThread clockThread
        -Runnable onRestart
        -int elapsedSeconds
        -int speedMultiplier
        +VillageFrame(Village village, int maxActionsPerTurn)
        +VillageFrame(Village village, int maxActionsPerTurn, Runnable onRestart)
        -createHeaderPanel() JPanel
        -createAdvisorBanner() JPanel
        -createCenterPanel() JScrollPane
        -createLogPanel() JPanel
        -refreshUI() void
        +onVillageUpdated(Village updatedVillage) void
        -computeAdvice() String
        -createBuildingCard(Building building) JPanel
        -formatCharacterLine(Npc p, Building building) String
        -getBuildingRole(Building building) String
        -getCardHighlightColor(Building building) Color
        -colorForCleanliness(Cleanliness cleanliness) Color
        -showHelpDialog() void
        -handleExamine(Building building) void
        -handleClean(Building building) void
        -handleTransfer(Building origin) void
        -handleUndo() void
        -handleAutoAction() void
        -toggleAutoPlay() void
        -toggleSpeed() void
        -stopAutoPlay() void
        -performAutoPlayTick() void
        +dispose() void
        -advanceTurn() void
        -restartGame() void
        -showEndGameDialog(String title, String message, int messageType) void
        -captureConsole(Runnable action) String
        -log(String message) void
    }
    class VillageObserver {
        <<interface>>
        +onVillageUpdated(Village village)* void
    }
    class VillageTest {
        ~matingSeasonLastsThreeTurnsPerYear() void
        ~matingSeasonStartsOncePerYear() void
        ~weakestPackMembersBecomeSolitaryToMakeRoomForTheSeasonalLitter() void
        ~separatedAlphaCoupleDoesNotReproduce() void
        ~constructorRejectsInvalidParameters() void
        ~addBuildingRespectsLimitsAndDuplicates() void
        ~calculateTotalMagicDoublesForEnfantVisiteur() void
        ~detectsVictoryAndDefeatFromThresholds() void
        ~startSimulationStopsAtMaxTurns() void
        ~addBuildingWithCustomNameUsesDisplayNameAndFallsBackToClassName() void
        ~runRandomEventsHandlesGrimEncounterAndAlerts() void
    }
    class WerewolfColonyTest {
        ~foundPackIfReadyRequiresAdultMaleAndFemaleSolitairesAndNoExistingPack() void
        ~updateLycanthropeColonyRunsFullLifecycleAcrossMultipleTurns() void
        ~displayAllPacksHandlesEmptyAndPopulatedVillage() void
        ~simulationStopsEarlyWhenAllLycanthropesDisappearDuringTurn() void
        -captureOutput(Runnable action) String
    }

    AdmissionRule <|.. AllRule
    AdmissionRule <|.. AndRule
    AdmissionRule <|.. CreatureRule
    AdmissionRule <|.. EntertainingRule
    AdmissionRule <|.. FantasticRule
    AdmissionRule <|.. HumanoidRule
    AdmissionRule <|.. OrRule
    AdmissionRule <|.. PostmanElfRule
    AdmissionRule <|.. SameGenderRule
    AdmissionRule <|.. SameSpeciesRule
    AndRule o-- AdmissionRule
    AutoPlayStrategy <|.. BalancedAutoStrategy
    AutoPlayStrategy <|.. SmartAutoStrategy
    AutoPlayStrategy <|.. SpeedrunAutoStrategy
    Building --> Cleanliness
    Building <|-- CandyShop
    Building <|-- Chalet
    Building <|-- ClockTower
    Building <|-- Enclosure
    Building <|-- MagicSchool
    Building <|-- Playground
    Building <|-- PostOffice
    Building <|-- SantaHouse
    Building <|-- Shop
    Building <|-- Storage
    Building <|-- Workshop
    Building o-- Activity
    Building o-- AdmissionRule
    Couple --> Werewolf
    Couple <|-- AlphaCouple
    Creature <|-- NorthSpirit
    Creature <|-- Reindeer
    Creature <|-- Snowman
    Creature <|-- Werewolf
    Enclosure --> Pack
    Enclosure o-- Pack
    Entertainable <|.. Elf
    Entertainable <|.. VisitingChild
    FantasticBeing <|.. ChristmasFairy
    FantasticBeing <|.. Elf
    FantasticBeing <|.. NorthSpirit
    FantasticBeing <|.. Snowman
    FantasticBeing <|.. Werewolf
    Howl --> HowlType
    Howl --> Werewolf
    Humanoid <|-- ChristmasFairy
    Humanoid <|-- Elf
    Humanoid <|-- Human
    Humanoid <|-- PostmanElf
    Humanoid <|-- VisitingChild
    MaintainCommand --> Building
    MaintainCommand --> Santa
    MaintainCommand --> Village
    OrRule o-- AdmissionRule
    Pack --> AlphaCouple
    Pack o-- Werewolf
    SantaCommand <|.. MaintainCommand
    SantaCommand <|.. TransferCommand
    Storage o-- Food
    TransferCommand --> Building
    TransferCommand --> Santa
    TransferCommand --> Village
    Village --> Santa
    Village o-- Building
    Village o-- VillageObserver
    VillageFrame --> AutoPlayStrategy
    VillageFrame --> Santa
    VillageFrame --> SantaCommand
    VillageFrame --> Village
    VillageFrame --> VillageClockThread
    VillageObserver <|.. VillageFrame
    Werewolf --> Howl
    Werewolf --> Pack
    Werewolf --> Rank
    Worker <|.. ChristmasFairy
    Worker <|.. Elf
    Worker <|.. PostmanElf
```

## Évolutions possibles selon le cahier des charges

- **personnages** (1/16) — reste à implémenter : `Travailleur`, `Divertissable`, `EtreFantastique`, `Sexe`, `Nourriture`, `Personnage`, `Humanoide`, `Lutin`, `ElfePostier`, `FeeDeNoel`, `EnfantVisiteur`, `Renne`, `Lycanthrope`, `BonhommeDeNeige`, `EspritDuNord`
- **batiments** (0/13) — reste à implémenter : `DegreProprete`, `Batiment`, `MaisonDuPereNoel`, `TourDeLHorloge`, `ChaletDortoir`, `Enclos`, `Confiserie`, `AtelierFabrication`, `BureauDePoste`, `EcoleDeMagie`, `BoutiqueDeJouets`, `AireDeJeux`, `Reserve`
- **village** (1/3) — reste à implémenter : `PereNoel`, `MenuPereNoel`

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
        +getValeurNutritive() int
    }
    class Personnage {
        <<abstract>>
        -final String nom
        -final Sexe sexe
        -boolean enRepos
        +estEnRepos() boolean
        +getMagieEffective() int
    }
    class Humanoide {
        <<abstract>>
    }
    class Lutin {
        -boolean farceur
        +travailler() void
        +seDivertir() void
        +agirEnEtreFantastique() void
        +faireFarce() String
    }
    class ElfePostier {
        +travailler() void
    }
    class FeeDeNoel {
        +travailler() void
        +agirEnEtreFantastique() void
    }
    class EnfantVisiteur {
        +seDivertir() void
        +getMagieEffective() int
    }
    class Renne {
    }
    class Lycanthrope {
        +agirEnEtreFantastique() void
    }
    class BonhommeDeNeige {
        -int tempsEnInterieur
        -boolean vivant
        +agirEnEtreFantastique() void
        +estVivant() boolean
    }
    class EspritDuNord {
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
    class MenuPereNoel {
        -Scanner scanner
        -int actionsMaxParTour
        +jouerTour(Village v) void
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
    PereNoel ..> Batiment
    PereNoel ..> Personnage
```
