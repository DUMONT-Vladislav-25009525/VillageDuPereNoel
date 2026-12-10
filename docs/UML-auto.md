# UML généré automatiquement (`main`)

> Ce fichier est mis à jour automatiquement par GitHub Actions à chaque merge sur `main`.

## Vue d'ensemble par package (actuel)
- **(default)** : `Main` (class)
- **batiments** : `Activite` (enum), `ActiviteTest` (class), `AdmissionTest` (class), `Batiment` (class), `BatimentTest` (class), `EnclosPackTest` (class), `Proprete` (enum), `ReserveTest` (class)
- **batiments.regles** : `RegleAdmission` (interface), `RegleCreature` (class), `RegleDivertissant` (class), `RegleElfePostier` (class), `RegleEt` (class), `RegleFantastique` (class), `RegleHumanoide` (class), `RegleMemeEspece` (class), `RegleMemeSexe` (class), `RegleOu` (class), `RegleTous` (class)
- **batiments.types** : `AireDeJeux` (class), `Atelier` (class), `Boutique` (class), `BureauPoste` (class), `Chalet` (class), `Confiserie` (class), `EcoleMagie` (class), `Enclos` (class), `MaisonPereNoel` (class), `Reserve` (class), `TourHorloge` (class)
- **personnages** : `Bruyance` (enum), `BruyanceTest` (class), `Creature` (class), `CreatureDevorerTest` (class), `Humanoide` (class), `LutinFarceurTest` (class), `Nourriture` (enum), `PersonnageTest` (class), `RencontreFunebre` (class), `RencontreFunebreTest` (class), `Sexe` (enum), `SousClassesPersonnageTest` (class)
- **personnages.creatures** : `BonhommeDeNeige` (class), `EspritDuNord` (class), `Renne` (class)
- **personnages.creatures.lycanthropes** : `AgeCategory` (enum), `AgeCategoryTest` (class), `AlphaCouple` (class), `AlphaCoupleTest` (class), `Couple` (class), `Howl` (class), `HowlTest` (class), `HowlType` (enum), `HowlTypeTest` (class), `Lycanthrope` (class), `LycanthropeTest` (class), `Pack` (class), `PackHierarchyTest` (class), `PackTest` (class), `Rank` (enum), `RankTest` (class)
- **personnages.humanoides** : `ElfePostier` (class), `EnfantVisiteur` (class), `Farce` (enum), `FeeDeNoel` (class), `Human` (class), `Lutin` (class)
- **personnages.interfaces** : `Divertissable` (interface), `EtreFantastique` (interface), `Travailleur` (interface)
- **village** : `AutoPlayStrategy` (interface), `BalancedAutoStrategy` (class), `DesignPatternsTest` (class), `GradingCriteriaTest` (class), `LycanthropeColonyTest` (class), `MenuPereNoel` (class), `MenuPereNoelTest` (class), `PereNoel` (class), `PereNoelTest` (class), `SantaCommand` (interface), `SimulationException` (class), `SimulationIntegrationTest` (class), `SpeedrunAutoStrategy` (class), `TransferCommand` (class), `Village` (class), `VillageClockThread` (class), `VillageFrame` (class), `VillageObserver` (interface), `VillageTest` (class)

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
    class EnclosPackTest {
        ~enclosAcceptsOnePackAndRefusesSecondPack() void
        ~enclosRefusesLycanthropeFromAnotherPackAndSyncsOnAddAndRemove() void
        ~enclosSyncsTransferAndProtectsAlphaCouple() void
        ~enclosWithNonLycanthropeRefusesPackAttachmentAndDisplaysDetails() void
        ~samePackCannotBeAttachedToTwoEnclosuresAndTransferBetweenPacksWorks() void
    }
    class Proprete {
        <<enumeration>>
    }
    class ReserveTest {
        ~stockEstTypeLimiteEtPeutEtreRetire() void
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
        -Set~Pack~ ATTACHED_PACKS$
        -Pack pack
        +Enclos()
        +Enclos(boolean ouvert)
        -createAdmissionRule()$ RegleAdmission
        -allowsPackAdmission(Personnage personnage) boolean
        +getPack() Pack
        -detachIfDissolved() void
        +attacherMeute(Pack newPack) boolean
        -hasMemberInOtherBuilding(Pack candidatePack) boolean
        #degradation() void
        +quitter(Personnage p) boolean
        +transferer(Personnage p, Batiment destination) boolean
        +afficherCaracteristiques() String
    }
    class MaisonPereNoel {
        -double SUPERFICIE$
        -MaisonPereNoel INSTANCE$
        -MaisonPereNoel()
        +getInstance()$ MaisonPereNoel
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
    class TourHorloge {
        -TourHorloge INSTANCE$
        -double SUPERFICIE$
        -TourHorloge()
        +getInstance()$ TourHorloge
        +afficherMagieTotale(int magieTotale) void
        +donnerHeure() void
    }
    class Bruyance {
        <<enumeration>>
    }
    class BruyanceTest {
        ~enumExposeCalmeEtBruyant() void
        ~personnageEstCalmeParDefaut() void
        ~etreBruyantRendBruyantHorsReposEtRejetteReposOuDeces() void
        ~emettreSonRendBruyantSeulementSiPersonnageNestPasEnRepos() void
        ~seMettreEnActiviteRendBruyantEtSeDeplacerRemetCalme() void
        ~bonhommeDeNeigeGereSaBruyanceEntreActiviteEtRepos() void
        ~mourirEtSetBruyanceMettentAJourBruyance() void
    }
    class Creature {
        <<abstract>>
        +Creature(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +devorer(Humanoide h) void
    }
    class CreatureDevorerTest {
        ~devorerReussitALExterieurEtTueLaVictime() void
        ~devorerReussitDansUnMemeBatimentEtEvinceLaVictime() void
        ~devorerPeutMangerUnHumanoideEnReposAuMemeEndroit() void
        ~devorerLeveExceptionSiCreatureEnReposOuDecedee() void
        ~devorerLeveExceptionSiHumanoideNullOuDejaDecede() void
        ~devorerLeveExceptionSiLesPersonnagesNeSontPasAuMemeEndroit() void
    }
    class Humanoide {
        <<abstract>>
        +Humanoide(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
    }
    class LutinFarceurTest {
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
    class PersonnageTest {
        -creerPersonnage(int age, int faim, int fatigue, int magie, boolean enRepos)$ Personnage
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
    class RencontreFunebre {
        -double PROBA_BASE$
        -double BONUS_REPOS$
        -double BONUS_BRUIT$
        -double BONUS_LYCANTHROPE$
        -int PEUR$
        -Random random
        +RencontreFunebre()
        +RencontreFunebre(Random random)
        -calculerProbabilite(Humanoide h, Creature c)$ double
        +seDerouler(Humanoide h, Creature c) void
    }
    class RencontreFunebreTest {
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
    class Sexe {
        <<enumeration>>
    }
    class SousClassesPersonnageTest {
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
    class BonhommeDeNeige {
        -int fraicheur
        +BonhommeDeNeige(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +getFraicheur() int
        +augmenterFraicheur() void
        +baisserFraicheur() void
        -mettreAJourFraicheur() void
        +estEnInterieur() boolean
        #produireSon() String
        +agirEnEtreFantastique() void
        +seReposer() void
        +seMettreEnActivite() void
    }
    class EspritDuNord {
        +EspritDuNord(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        #produireSon() String
        +agirEnEtreFantastique() void
    }
    class Renne {
        +Renne(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        #produireSon() String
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
        +AlphaCouple(Lycanthrope male, Lycanthrope female)
        -AlphaCouple(Lycanthrope male, Lycanthrope female, boolean validateStrengthOrder)
        +form(Pack pack)$ AlphaCouple
        +form(Lycanthrope male)$ AlphaCouple
        +reconstituteAfterDominance(Lycanthrope newAlpha) AlphaCouple
        +reformAfterMaleLeft() AlphaCouple
        +reformAfterFemaleLeft() AlphaCouple
        +getMale() Lycanthrope
        +getFemale() Lycanthrope
        -resolvePack() Pack
        -strongestAdultByStrength(Pack pack, Sexe sexe)$ Lycanthrope
        -strongestAdultFemaleExcluding(Pack pack, Lycanthrope excluded)$ Lycanthrope
        -strongestAdultByLevel(Pack pack, Sexe sexe)$ Lycanthrope
        -isAdultAndAlive(Lycanthrope lycanthrope)$ boolean
        +reproduce() List~Lycanthrope~
    }
    class AlphaCoupleTest {
        -createLycanthrope(String name, Sexe sexe, int age, int strength) Lycanthrope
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
        -Lycanthrope firstLycanthrope
        -Lycanthrope secondLycanthrope
        +Couple(Lycanthrope firstLycanthrope, Lycanthrope secondLycanthrope)
        +getFirstLycanthrope() Lycanthrope
        +getSecondLycanthrope() Lycanthrope
        +toString() String
    }
    class Howl {
        -HowlType type
        -Lycanthrope sender
        -boolean response
        +Howl(HowlType type, Lycanthrope sender, boolean response)
        +Howl(HowlType type, Lycanthrope sender)
        +getType() HowlType
        +getSender() Lycanthrope
        +isResponse() boolean
    }
    class HowlTest {
        -createLycanthrope() Lycanthrope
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
    class Lycanthrope {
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
        +Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        +Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos, int strength, double impetuosityFactor)
        -validateSexe(Sexe sexe)$ Sexe
        +setSexe(Sexe sexe) void
        #produireSon() String
        +agirEnEtreFantastique() void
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
    class LycanthropeTest {
        -createLycanthrope(String name) Lycanthrope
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
    class Pack {
        +int DOMINATION_LOSS_THRESHOLD$
        +double OMEGA_STRENGTH_RATIO$
        -String name
        -List~Lycanthrope~ members
        -AlphaCouple alphaCouple
        -boolean dissolved
        +Pack(String name)
        +getName() String
        +getMembers() List~Lycanthrope~
        +getAlphaCouple() AlphaCouple
        ~setAlphaCouple(AlphaCouple alphaCouple) void
        +isDissolved() boolean
        +hasBothSexesAlive() boolean
        +dissolve() void
        +add(Lycanthrope lycanthrope) boolean
        +assignRank(Lycanthrope lycanthrope, Rank rank) void
        +isInAlphaCouple(Lycanthrope lycanthrope) boolean
        +clearAlphaCouple() void
        +remove(Lycanthrope lycanthrope) boolean
        +afficherCaracteristiques() String
        +afficher() void
        ~broadcast(Howl howl) void
        +createHierarchy(Collection~Lycanthrope~ lycanthropes) void
        +formAlphaCouple(Lycanthrope alphaMale) AlphaCouple
        +attemptDomination(Lycanthrope aggressor, Lycanthrope target) boolean
        +decreaseRanks() void
        +declareOmegas() void
        -findStrongestAdult(Sexe sexe) Lycanthrope
        -countBySexAndRank(Sexe sexe, Rank rank) int
    }
    class PackHierarchyTest {
        -wolf(String name, Sexe sexe, int age, int strength, double impetuosity) Lycanthrope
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
        -createLycanthrope(String name) Lycanthrope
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
    class ElfePostier {
        +ElfePostier(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        #produireSon() String
        +travailler() void
    }
    class EnfantVisiteur {
        +EnfantVisiteur(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        #produireSon() String
        +seDivertir() void
    }
    class Farce {
        <<enumeration>>
        LAIT_MAGIQUE
        SOUPE_AU_BAS
        PAPIER_TOILETTE_ROULE
        YEUX_REMUANTS
        TYROLIENNE
        -int niveau
        ~Farce(int niveau)
        +getNiveau() int
    }
    class FeeDeNoel {
        +FeeDeNoel(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        #produireSon() String
        +agirEnEtreFantastique() void
        +travailler() void
    }
    class Human {
        +Human(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        #produireSon() String
    }
    class Lutin {
        -boolean farceur
        +Lutin(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos)
        #produireSon() String
        +isFarceur() boolean
        +devenirFarceur() void
        +redevenirNormal() void
        +faireUneFarce(Farce farce) void
        +seDivertir() void
        +agirEnEtreFantastique() void
        +travailler() void
    }
    class Divertissable {
        <<interface>>
        +seDivertir()* void
    }
    class EtreFantastique {
        <<interface>>
        +agirEnEtreFantastique()* void
    }
    class Travailleur {
        <<interface>>
        +travailler()* void
    }
    class AutoPlayStrategy {
        <<interface>>
        +chooseNextAction(Village village, PereNoel santa)* SantaCommand
        +getName()* String
    }
    class BalancedAutoStrategy {
        +getName() String
        +chooseNextAction(Village village, PereNoel santa) SantaCommand
        -findBuilding(Village village, Class~? extends Batiment~ type) Batiment
        -findRestBuilding(Village village, Personnage p, Batiment origin) Batiment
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
    class LycanthropeColonyTest {
        ~foundPackIfReadyRequiresAdultMaleAndFemaleSolitairesAndNoExistingPack() void
        ~updateLycanthropeColonyRunsFullLifecycleAcrossMultipleTurns() void
        ~displayAllPacksHandlesEmptyAndPopulatedVillage() void
        ~simulationStopsEarlyWhenAllLycanthropesDisappearDuringTurn() void
        -captureOutput(Runnable action) String
    }
    class MenuPereNoel {
        -Scanner scanner
        -int maxActionsPerTurn
        +MenuPereNoel(Scanner scanner, int maxActionsPerTurn)
        +getMaxActionsPerTurn() int
        +playTurn(Village village) void
        -chooseBuilding(Village village, String message) Batiment
        -chooseCharacter(Village village, Batiment building) Personnage
        -readInt() int
    }
    class MenuPereNoelTest {
        ~playTurnSupportsExamineMaintainTransferDisplayAndInvalidInput() void
    }
    class PereNoel {
        -PereNoel INSTANCE$
        -PereNoel()
        +getInstance()$ PereNoel
        +examineBuilding(Batiment building) void
        +requestMaintenance(Batiment building) boolean
        +transferCharacter(Personnage character, Batiment origin, Batiment destination) boolean
    }
    class PereNoelTest {
        ~pereNoelIsSingleton() void
        ~requestMaintenanceOnlyWorksWhenDirtyAndEmpty() void
        ~transferCharacterMovesCharacter() void
        ~refusedTransferKeepsCharacterInOrigin() void
        ~nullBuildingThrowsException() void
        ~nullTransferArgumentsThrowException() void
    }
    class SantaCommand {
        <<interface>>
        +execute()* boolean
        +undo()* void
        +getDescription()* String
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
    class SpeedrunAutoStrategy {
        +getName() String
        +chooseNextAction(Village village, PereNoel santa) SantaCommand
        -findOpenBuilding(Village village, Class~? extends Batiment~ type) Batiment
    }
    class TransferCommand {
        -PereNoel santa
        -Village village
        -Personnage character
        -Batiment origin
        -Batiment destination
        -boolean executed
        +TransferCommand(PereNoel santa, Village village, Personnage character, Batiment origin, Batiment destination)
        +execute() boolean
        +undo() void
        +getDescription() String
    }
    class Village {
        -int DEFAULT_MAX_TURNS$
        -String name
        -PereNoel pereNoel
        -double maxArea
        -int maxCapacity
        -List~Batiment~ buildings
        -Map~Batiment, String~ buildingNames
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
        +getPereNoel() PereNoel
        +getMaxArea() double
        +getMaxCapacity() int
        +getVictoryThreshold() int
        +getDefeatThreshold() int
        +getMaxTurns() int
        +getBuildings() List~Batiment~
        +addObserver(VillageObserver observer) void
        +removeObserver(VillageObserver observer) void
        +notifyObservers() void
        +addBuilding(Batiment building) boolean
        +addBuilding(Batiment building, String displayName) boolean
        +getBuildingName(Batiment building) String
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
        -reproduceWithRoom(Pack pack, AlphaCouple alphaCouple, Batiment host) List~Lycanthrope~
        -compareByRankThenStrength(Lycanthrope first, Lycanthrope second)$ int
        +runRandomEvents() void
        -grimEncounter(Batiment building) void
        -displayAlerts() void
        +startSimulation(MenuPereNoel menu) void
        +hasLivingLycanthropes() boolean
        +foundPackIfReady(Enclos enclos) Pack
        +updateLycanthropeColony(int turn) void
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
        -PereNoel santa
        -int maxActionsPerTurn
        -Deque~SantaCommand~ undoStack
        -AutoPlayStrategy autoStrategy
        -int currentTurn
        -int remainingActions
        -JLabel turnLabel
        -JLabel actionsLabel
        -JProgressBar magicBar
        -JLabel advisorLabel
        -JPanel buildingsGrid
        -JTextArea logArea
        -JButton undoButton
        -JButton autoActionButton
        -JButton nextTurnButton
        +VillageFrame(Village village, int maxActionsPerTurn)
        -createHeaderPanel() JPanel
        -createAdvisorBanner() JPanel
        -createCenterPanel() JScrollPane
        -createLogPanel() JPanel
        -refreshUI() void
        +onVillageUpdated(Village updatedVillage) void
        -computeAdvice() String
        -createBuildingCard(Batiment building) JPanel
        -formatCharacterLine(Personnage p, Batiment building) String
        -getBuildingRole(Batiment building) String
        -getCardHighlightColor(Batiment building) Color
        -colorForCleanliness(Proprete proprete) Color
        -showHelpDialog() void
        -handleExamine(Batiment building) void
        -handleClean(Batiment building) void
        -handleTransfer(Batiment origin) void
        -handleUndo() void
        -handleAutoAction() void
        -advanceTurn() void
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

    AutoPlayStrategy <|.. BalancedAutoStrategy
    AutoPlayStrategy <|.. SpeedrunAutoStrategy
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
    Batiment o-- RegleAdmission
    Couple --> Lycanthrope
    Couple <|-- AlphaCouple
    Creature <|-- BonhommeDeNeige
    Creature <|-- EspritDuNord
    Creature <|-- Lycanthrope
    Creature <|-- Renne
    Divertissable <|.. EnfantVisiteur
    Divertissable <|.. Lutin
    Enclos --> Pack
    Enclos o-- Pack
    EtreFantastique <|.. BonhommeDeNeige
    EtreFantastique <|.. EspritDuNord
    EtreFantastique <|.. FeeDeNoel
    EtreFantastique <|.. Lutin
    EtreFantastique <|.. Lycanthrope
    Howl --> HowlType
    Howl --> Lycanthrope
    Humanoide <|-- ElfePostier
    Humanoide <|-- EnfantVisiteur
    Humanoide <|-- FeeDeNoel
    Humanoide <|-- Human
    Humanoide <|-- Lutin
    Lycanthrope --> Howl
    Lycanthrope --> Pack
    Lycanthrope --> Rank
    Pack --> AlphaCouple
    Pack o-- Lycanthrope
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
    SantaCommand <|.. TransferCommand
    TransferCommand --> Batiment
    TransferCommand --> PereNoel
    TransferCommand --> Village
    Travailleur <|.. ElfePostier
    Travailleur <|.. FeeDeNoel
    Travailleur <|.. Lutin
    Village --> PereNoel
    Village o-- Batiment
    Village o-- VillageObserver
    VillageFrame --> AutoPlayStrategy
    VillageFrame --> PereNoel
    VillageFrame --> SantaCommand
    VillageFrame --> Village
    VillageObserver <|.. VillageFrame
```

## Évolutions possibles selon le cahier des charges

- **personnages** (15/16) — reste à implémenter : `Personnage`
- **batiments** (5/13) — reste à implémenter : `DegreProprete`, `MaisonDuPereNoel`, `TourDeLHorloge`, `ChaletDortoir`, `AtelierFabrication`, `BureauDePoste`, `EcoleDeMagie`, `BoutiqueDeJouets`
- **village** (3/3) — complet

### Diagramme des prochains ajouts recommandés

```mermaid
classDiagram
    class Personnage {
        <<abstract>>
        -final String nom
        -final Sexe sexe
        -boolean enRepos
        +estEnRepos() boolean
        +getMagieEffective() int
    }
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
```
