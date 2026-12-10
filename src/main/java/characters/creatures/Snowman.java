package characters.creatures;

import characters.NoiseLevel;
import characters.Creature;
import characters.Gender;
import characters.interfaces.FantasticBeing;

public class Snowman extends Creature implements FantasticBeing {
    private int freshness = 10;
    public Snowman(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);

    }

    public int getFreshness() {
        return freshness;
    }

    public void increaseFreshness(){
        checkAlive();
        freshness = Math.min(10, freshness + 1);
    }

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

    public boolean isIndoors(){
        return (getLocation() != null);
    }

    @Override
    protected String produceSound(){return "Est-ce qu'il fait vraiment froid?";}

    @Override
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
    public void startActivity(){
        checkAlive();
        setNoiseLevel(NoiseLevel.NOISY);
        setResting(false);
    }
}
