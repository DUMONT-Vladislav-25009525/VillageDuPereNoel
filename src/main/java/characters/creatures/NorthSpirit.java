package characters.creatures;

import characters.Creature;
import characters.Gender;
import characters.interfaces.FantasticBeing;

/** Represents NorthSpirit in the Santa's Village simulation. */
public class NorthSpirit extends Creature implements FantasticBeing {
    /** Creates a new NorthSpirit instance. */
    public NorthSpirit(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    /** Executes produceSound. */
    protected String produceSound() {
        return "C'est le noooooooooooooooord.";
    }

    @Override
    /** Executes actAsFantasticBeing. */
    public void actAsFantasticBeing() {
        checkNotResting();
        increaseMagic(40);
        increaseHunger(15);
        if (!isAlive()) return;
        increaseFatigue(3);
    }
}
