package characters.creatures.werewolves;

import characters.Creature;
import characters.Gender;
import characters.interfaces.FantasticBeing;
import characters.humanoids.Human;

import java.util.Optional;
import java.util.Random;

public class Werewolf extends Creature implements FantasticBeing {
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


    public Werewolf(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, validateGender(gender), age, hunger, fatigue, magic, resting);
    }

    public Werewolf(String name, Gender gender, int age, int hunger, int fatigue,
                       int magic, boolean resting, int strength, double impetuosityFactor) {
        this(name, gender, age, hunger, fatigue, magic, resting);
        setStrength(strength);
        setImpetuosityFactor(impetuosityFactor);
    }

    private static Gender validateGender(Gender gender) {
        if (gender == null || gender == Gender.OTHER) {
            throw new IllegalArgumentException("Un lycanthrope doit avoir un sexe HOMME ou FEMME");
        }
        return gender;
    }

    @Override
    public void setGender(Gender gender) {
        super.setGender(validateGender(gender));
    }

    @Override
    protected String produceSound() {
        return "Awooo! Je fais le loup très méchant.";
    }

    @Override
    public void actAsFantasticBeing() {
        checkNotResting();
        increaseMagic(20);
        increaseHunger(30);
        if (!isAlive()) return;
        increaseFatigue(8);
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
        return "Nom : " + getName() + '\n'
                + "Sexe : " + getGender() + '\n'
                + "Age : " + getAge() + '\n'
                + "Indicateur de faim : " + getHunger() + '\n'
                + "Indicateur de fatigue : " + getFatigue() + '\n'
                + "Indicateur de magie : " + getMagic() + '\n'
                + "En repos : " + isResting() + '\n'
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
        if (!isAlive()) return;
        lastHeardHowl = howl;
        if (howl.getSender() == this) return;
        System.out.println(getName() + " hears a " + howl.getType()
                + " howl from " + howl.getSender().getName());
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
        if (isAlive()) {
            if (rng.nextDouble() < getTransformationProbability()) {
                return Optional.of(transformIntoHuman());
            }
        }
        return Optional.empty();
    }

    public Human transformIntoHuman() {
        checkAlive();
        leavePack();
        die();
        return new Human(getName(), getGender(), getAge(), getHunger(),
                getFatigue(), getMagic(), isResting());
    }
}
