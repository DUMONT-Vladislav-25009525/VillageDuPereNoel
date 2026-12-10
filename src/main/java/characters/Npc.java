package characters;

import buildings.Building;

/** Represents Npc in the Santa's Village simulation. */
public sealed abstract class Npc permits Humanoid, Creature {
    private String name;
    private Gender gender;
    private int age;
    private int hunger = 0;
    private int fatigue = 0;
    private int magic = 0;
    private boolean resting;
    private Building location = null; // null = exterieur
    private boolean alive = true;
    private NoiseLevel noiseLevel = NoiseLevel.QUIET;

    /** Creates a new Npc instance. */
    public Npc(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        this.name = name;
        this.gender = gender;
        setAge(age);
        setHunger(hunger);
        setFatigue(fatigue);
        setMagic(magic);
        this.resting = resting;
    }

    /** Executes getName. */
    public String getName() {
        return name;
    }

    /** Executes setName. */
    public void setName(String name) {
        this.name = name;
    }

    /** Executes getGender. */
    public Gender getGender() {
        return gender;
    }

    /** Executes setGender. */
    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /** Executes getAge. */
    public int getAge() {
        return age;
    }

    /** Executes setAge. */
    public void setAge(int age) {
        this.age = Math.max(0,age);
    }

    /** Executes getHunger. */
    public int getHunger() {
        return hunger;
    }

    /** Executes setHunger. */
    public void setHunger(int hunger) {
        this.hunger = Math.clamp(hunger, 0, 100);
        if (this.hunger == 100) {
            die();
        }
    }

    /** Executes getFatigue. */
    public int getFatigue() {
        return fatigue;
    }

    /** Executes setFatigue. */
    public void setFatigue(int fatigue) {
        this.fatigue =  Math.clamp(fatigue, 0, 100);
        if (this.fatigue == 100) {
            die();
        }
    }

    /** Executes getMagic. */
    public int getMagic() {
        return magic;
    }

    /** Executes setMagic. */
    public void setMagic(int magic) {
        this.magic =  Math.clamp(magic, 0, 100);
    }

    /** Executes getLocation. */
    public Building getLocation() {
        return location;
    }

    /** Executes setLocation. */
    public void setLocation(Building location) {
        this.location = location;
    }

    /** Executes isResting. */
    public boolean isResting() {
        return resting;
    }

    /** Executes setResting. */
    public void setResting(boolean resting) {
        this.resting = resting;
    }

    /** Executes isAlive. */
    public boolean isAlive() {
        return alive;
    }

    /** Executes checkAlive. */
    public void checkAlive() {
        if (!isAlive()) {
            throw new IllegalStateException("Est décédé.");
        }
    }

    /** Executes die. */
    public void die() {
        setNoiseLevel(NoiseLevel.QUIET);
        alive = false;
        if (location != null) {
            location.leave(this);
        }
    }

    /** Executes emitSound. */
    public final String emitSound() {
        checkAlive();
        if (!isResting()) {
            setNoiseLevel(NoiseLevel.NOISY);
        }
        return produceSound();
    }

    /** Executes produceSound. */
    protected abstract String produceSound();

    /** Executes getNoiseLevel. */
    public NoiseLevel getNoiseLevel() {
        return noiseLevel;
    }

    /** Executes setNoiseLevel. */
    public void setNoiseLevel(NoiseLevel noiseLevel) {
        this.noiseLevel = noiseLevel;
    }

    /** Executes beNoisy. */
    public void beNoisy(){
        checkNotResting();
        setNoiseLevel(NoiseLevel.NOISY);
    }

    /** Executes isNoisy. */
    public boolean isNoisy(){
        if (noiseLevel == NoiseLevel.NOISY) return true;
        return false;
    }

    /** Executes moveTo. */
    public void moveTo(Building batiment) {
        checkAlive();
        setNoiseLevel(NoiseLevel.QUIET);
        if (location != null) {
            if (batiment == null) {
                location.leave(this);
                return;
            }
            location.transfer(this, batiment);
        } else if (batiment != null) {
            batiment.welcome(this);
        }
    }

    /** Executes isAtSameLocationAs. */
    public boolean isAtSameLocationAs(Npc p){
        if (p == null) return false;
        return p.getLocation() == getLocation();
    }

    /** Executes checkSameLocationAs. */
    public void checkSameLocationAs(Npc p){
        if (!isAtSameLocationAs(p)) throw new IllegalStateException("Ne sont pas au même endroit");
    }

    /** Executes increaseHunger. */
    public void increaseHunger(int i){
        checkAlive();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        setHunger(hunger + i);
    }

    /** Executes eat. */
    public void eat(Food nourriture){
        checkNotResting();
        if (nourriture == null) throw new IllegalArgumentException("Nourriture ne peut pas être nul");
        hunger = Math.max(0, hunger - nourriture.getNutritionalValue());
    }

    /** Executes rest. */
    public void rest(){
        checkAlive();
        setNoiseLevel(NoiseLevel.QUIET);
        setResting(true);
        decreaseFatigue(10);
        decreaseMagic(4);
    }

    /** Executes checkNotResting. */
    public void checkNotResting(){
        checkAlive();
        if (isResting()) throw new IllegalStateException("Est actuellement dans un sommeil profond...");
    }

    /** Executes startActivity. */
    public void startActivity(){
        checkAlive();
        setResting(false);
        beNoisy();
    }

    /** Executes increaseFatigue. */
    public void increaseFatigue(int i){
        checkAlive();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        setFatigue(fatigue + i);
    }

    /** Executes decreaseFatigue. */
    public void decreaseFatigue(int i){
        checkAlive();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        fatigue = Math.max(0, fatigue - i);
    }

    /** Executes increaseMagic. */
    public void increaseMagic(int i){
        checkAlive();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        magic = Math.min(magic + i, 100);
    }

    /** Executes decreaseMagic. */
    public void decreaseMagic(int i){
        checkAlive();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        magic = Math.max(0, magic - i);
    }

    @Override
    /** Executes toString. */
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "nom='" + name + '\'' +
                ", sexe=" + gender +
                ", age=" + age +
                ", indicateurFaim=" + hunger +
                ", indicateurFatigue=" + fatigue +
                ", indicateurMagie=" + magic +
                ", enRepos=" + resting +
                ", localisation=" + location +
                ", enVie=" + alive +
                ", bruyance=" + noiseLevel +
                '}';
    }
}
