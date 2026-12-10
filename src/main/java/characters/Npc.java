package characters;

import buildings.Building;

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

    public Npc(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        this.name = name;
        this.gender = gender;
        setAge(age);
        setHunger(hunger);
        setFatigue(fatigue);
        setMagic(magic);
        this.resting = resting;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = Math.max(0,age);
    }

    public int getHunger() {
        return hunger;
    }

    public void setHunger(int hunger) {
        this.hunger = Math.clamp(hunger, 0, 100);
        if (this.hunger == 100) {
            die();
        }
    }

    public int getFatigue() {
        return fatigue;
    }

    public void setFatigue(int fatigue) {
        this.fatigue =  Math.clamp(fatigue, 0, 100);
        if (this.fatigue == 100) {
            die();
        }
    }

    public int getMagic() {
        return magic;
    }

    public void setMagic(int magic) {
        this.magic =  Math.clamp(magic, 0, 100);
    }

    public Building getLocation() {
        return location;
    }

    public void setLocation(Building location) {
        this.location = location;
    }

    public boolean isResting() {
        return resting;
    }

    public void setResting(boolean resting) {
        this.resting = resting;
    }

    public boolean isAlive() {
        return alive;
    }

    public void checkAlive() {
        if (!isAlive()) {
            throw new IllegalStateException("Est décédé.");
        }
    }

    public void die() {
        setNoiseLevel(NoiseLevel.QUIET);
        alive = false;
        if (location != null) {
            location.leave(this);
        }
    }

    public final String emitSound() {
        checkAlive();
        if (!isResting()) {
            setNoiseLevel(NoiseLevel.NOISY);
        }
        return produceSound();
    }

    protected abstract String produceSound();

    public NoiseLevel getNoiseLevel() {
        return noiseLevel;
    }

    public void setNoiseLevel(NoiseLevel noiseLevel) {
        this.noiseLevel = noiseLevel;
    }

    public void beNoisy(){
        checkNotResting();
        setNoiseLevel(NoiseLevel.NOISY);
    }

    public boolean isNoisy(){
        if (noiseLevel == NoiseLevel.NOISY) return true;
        return false;
    }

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

    public boolean isAtSameLocationAs(Npc p){
        if (p == null) return false;
        return p.getLocation() == getLocation();
    }

    public void checkSameLocationAs(Npc p){
        if (!isAtSameLocationAs(p)) throw new IllegalStateException("Ne sont pas au même endroit");
    }

    public void increaseHunger(int i){
        checkAlive();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        setHunger(hunger + i);
    }

    public void eat(Food nourriture){
        checkNotResting();
        if (nourriture == null) throw new IllegalArgumentException("Nourriture ne peut pas être nul");
        hunger = Math.max(0, hunger - nourriture.getNutritionalValue());
    }

    public void rest(){
        checkAlive();
        setNoiseLevel(NoiseLevel.QUIET);
        setResting(true);
        decreaseFatigue(10);
        decreaseMagic(4);
    }

    public void checkNotResting(){
        checkAlive();
        if (isResting()) throw new IllegalStateException("Est actuellement dans un sommeil profond...");
    }

    public void startActivity(){
        checkAlive();
        setResting(false);
        beNoisy();
    }

    public void increaseFatigue(int i){
        checkAlive();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        setFatigue(fatigue + i);
    }

    public void decreaseFatigue(int i){
        checkAlive();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        fatigue = Math.max(0, fatigue - i);
    }

    public void increaseMagic(int i){
        checkAlive();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        magic = Math.min(magic + i, 100);
    }

    public void decreaseMagic(int i){
        checkAlive();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        magic = Math.max(0, magic - i);
    }

    @Override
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
