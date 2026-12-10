package characters.creatures;

import characters.NoiseLevel;
import characters.Creature;
import characters.Gender;
import characters.interfaces.FantasticBeing;

/** Represents Snowman in the Santa's Village simulation. */
public class Snowman extends Creature implements FantasticBeing {
    private int freshness = 10;
    /** Creates a new Snowman instance. */
    public Snowman(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);

    }

    /** Executes getFreshness. */
    public int getFreshness() {
        return freshness;
    }

    /** Executes increaseFreshness. */
    public void increaseFreshness(){
        checkAlive();
        freshness = Math.min(10, freshness + 1);
    }

    /** Executes decreaseFreshness. */
    public void decreaseFreshness() {
        checkAlive();
        freshness = Math.max(0, freshness - 1);
        if (freshness == 0) {
            die();
        }
    }

    private void updateFreshness() {
        if (isIndoors()) {
            decreaseFreshness();
        } else {
            increaseFreshness();
        }
    }

    /** Executes isIndoors. */
    public boolean isIndoors(){
        return (getLocation() != null);
    }

    @Override
    /** Executes produceSound. */
    protected String produceSound(){return "Est-ce qu'il fait vraiment froid?";}

    @Override
    /** Executes actAsFantasticBeing. */
    public void actAsFantasticBeing() {
        checkNotResting();
        updateFreshness();
        if (!isAlive()) return;
        increaseMagic(20);
        increaseFatigue(1);
        if (!isAlive()) return;
        increaseHunger(1);
    }

    @Override
    /** Executes rest. */
    public void rest() {
        checkAlive();
        setNoiseLevel(NoiseLevel.QUIET);
        updateFreshness();
        if (!isAlive()) return;
        setResting(true);
        decreaseFatigue(10);
        decreaseMagic(4);
    }

    @Override
    /** Executes startActivity. */
    public void startActivity(){
        checkAlive();
        setNoiseLevel(NoiseLevel.NOISY);
        setResting(false);
    }
}
