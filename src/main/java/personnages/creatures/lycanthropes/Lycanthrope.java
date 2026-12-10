package personnages.creatures.lycanthropes;

import personnages.Creature;
import personnages.Sexe;
import personnages.interfaces.EtreFantastique;
import personnages.humanoides.Human;

import java.util.Optional;
import java.util.Random;

public class Lycanthrope extends Creature implements EtreFantastique {
    private static final int MIN_STRENGTH = 0;
    private static final int MAX_STRENGTH = 100;
    private static final double MIN_IMPETUOSITY_FACTOR = 0.0;
    private static final double MAX_IMPETUOSITY_FACTOR = 1.0;
    static final double MAX_TRANSFORMATION_LEVEL = 150.0;

    private int strength;
    private int dominationsExercised;
    private int dominationsSuffered;
    private Rank rank;
    private double impetuosityFactor;
    private Pack pack;
    private Howl lastHeardHowl;

    private final Random random = new Random();


    public Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, validateSexe(sexe), age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    public Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue,
                       int indicateurMagie, boolean enRepos, int strength, double impetuosityFactor) {
        this(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
        setStrength(strength);
        setImpetuosityFactor(impetuosityFactor);
    }

    private static Sexe validateSexe(Sexe sexe) {
        if (sexe == null || sexe == Sexe.AUTRE) {
            throw new IllegalArgumentException("Un lycanthrope doit avoir un sexe HOMME ou FEMME");
        }
        return sexe;
    }

    @Override
    public void setSexe(Sexe sexe) {
        super.setSexe(validateSexe(sexe));
    }

    @Override
    protected String produireSon() {
        return "Awooo! Je fais le loup très méchant.";
    }

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(20);
        augmenterFaim(30);
        if (!isEnVie()) return;
        augmenterFatigue(8);
    }

    public AgeCategory getAgeCategory() {
        return AgeCategory.fromAge(getAge());
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        if (strength < MIN_STRENGTH || strength > MAX_STRENGTH) {
            throw new IllegalArgumentException("La force doit être comprise entre 0 et 100");
        }
        this.strength = strength;
    }

    public int getDominationFactor() {
        return dominationsExercised - dominationsSuffered;
    }

    void registerDominationExercised() {
        dominationsExercised++;
    }

    void registerDominationSuffered() {
        dominationsSuffered++;
    }
    
    public Rank getRank() {
        return rank;
    }

    void setRank(Rank rank) {
        if (rank == null) {
            throw new IllegalArgumentException("Rank ne peut pas être null");
        }
        if (pack == null) {
            throw new IllegalStateException("Un lycanthrope solitaire ne peut pas avoir de rang");
        }
        this.rank = rank;
    }

    public int computeLevel() {
        int agePoints = getAge() / 10;
        int rankPoints = 0;
        if (rank != null) {
            int totalRanks = Rank.values().length;
            int position = rank.ordinal();
            rankPoints = totalRanks - position;      // ALPHA = 24 points, BETA = 23 points, ..., OMEGA = 1 point
        }
        return agePoints + strength + getDominationFactor() + rankPoints;
    }

    public double getImpetuosityFactor() {
        return impetuosityFactor;
    }

    public void setImpetuosityFactor(double impetuosityFactor) {
        if (!Double.isFinite(impetuosityFactor)
                || impetuosityFactor < MIN_IMPETUOSITY_FACTOR
                || impetuosityFactor > MAX_IMPETUOSITY_FACTOR) {
            throw new IllegalArgumentException("Le facteur d'impétuosité doit être compris entre 0.0 et 1.0");
        }
        this.impetuosityFactor = impetuosityFactor;
    }

    public Pack getPack() {
        return pack;
    }

    void setPack(Pack pack) {
        this.pack = pack;
        if (pack == null) {
            rank = null;
        }
    }

    public Howl getLastHeardHowl() {
        return lastHeardHowl;
    }

    public void display() {
        System.out.print(getCharacteristics());
    }

    public String getCharacteristics() {
        return "Nom : " + getNom() + '\n'
                + "Sexe : " + getSexe() + '\n'
                + "Age : " + getAge() + '\n'
                + "Indicateur de faim : " + getIndicateurFaim() + '\n'
                + "Indicateur de fatigue : " + getIndicateurFatigue() + '\n'
                + "Indicateur de magie : " + getIndicateurMagie() + '\n'
                + "En repos : " + isEnRepos() + '\n'
                + "Catégorie d'âge : " + getAgeCategory() + '\n'
                + "Force : " + strength + '\n'
                + "Dominations exercées : " + dominationsExercised + '\n'
                + "Dominations subies : " + dominationsSuffered + '\n'
                + "Facteur de domination : " + getDominationFactor() + '\n'
                + "Niveau : " + computeLevel() + '\n'
                + "Rang : " + (rank == null ? "Aucun" : rank) + '\n'
                + "Facteur d'impétuosité : " + impetuosityFactor + '\n'
                + "Meute : " + (pack == null ? "Aucune" : pack.getName()) + '\n';
    }

    public void howl(HowlType type) {
        Howl howl = new Howl(type, this);
        if (pack == null) {
            hear(howl);
        } else {
            pack.broadcast(howl);
        }
    }

    public void hear(Howl howl) {
        if (howl == null) {
            throw new IllegalArgumentException("Howl cannot be null");
        }
        if (!isEnVie()) return;
        lastHeardHowl = howl;
        if (howl.getSender() == this) return;
        System.out.println(getNom() + " hears a " + howl.getType()
                + " howl from " + howl.getSender().getNom());
        if (!howl.isResponse() && howl.getType() == HowlType.BELONGING){
            if (pack != null)
                pack.broadcast(new Howl(HowlType.BELONGING, this, true));
        }
    }

    public void leavePack() {
        if (pack != null) {
            pack.remove(this);
        }
    }
    private double getTransformationProbability() {
        return Math.clamp((double) computeLevel() / MAX_TRANSFORMATION_LEVEL, 0.0, 1.0);
    }

    public Optional<Human> transform() {
        return transform(this.random);
    }

    Optional<Human> transform(Random rng) {
        if (isEnVie()) {
            if (rng.nextDouble() < getTransformationProbability()) {
                return Optional.of(transformIntoHuman());
            }
        }
        return Optional.empty();
    }

    public Human transformIntoHuman() {
        verifierEnVie();
        if (rank == Rank.ALPHA){
            if (getSexe() == Sexe.HOMME){
                pack.getAlphaCouple().reformAfterMaleLeft();
            }
            else pack.getAlphaCouple().reformAfterFemaleLeft();
        }
        leavePack();
        mourir();
        return new Human(getNom(), getSexe(), getAge(), getIndicateurFaim(),
                getIndicateurFatigue(), getIndicateurMagie(), isEnRepos());
    }
}
