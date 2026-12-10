package characters.humanoids;

import characters.Humanoid;
import characters.Gender;
import characters.interfaces.FantasticBeing;
import characters.interfaces.Worker;

/** Represents ChristmasFairy in the Santa's Village simulation. */
public class ChristmasFairy extends Humanoid implements Worker, FantasticBeing {
    /** Creates a new ChristmasFairy instance. */
    public ChristmasFairy(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    /** Executes produceSound. */
    protected String produceSound(){
        return "Noël c'est vraiment magique !";
    }

    @Override
    /** Executes actAsFantasticBeing. */
    public void actAsFantasticBeing() {
        checkNotResting();
        increaseMagic(20);
        increaseHunger(10);
        if (!isAlive()) return;
        increaseFatigue(10);
    }

    @Override
    /** Executes work. */
    public void work() {
        checkNotResting();
        increaseMagic(5);
        increaseHunger(2);
        if (!isAlive()) return;
        increaseFatigue(4);
    }
}
