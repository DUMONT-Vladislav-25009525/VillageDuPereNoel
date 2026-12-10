package characters.creatures;

import characters.Creature;
import characters.Gender;
import characters.interfaces.FantasticBeing;

public class NorthSpirit extends Creature implements FantasticBeing {
    public NorthSpirit(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    protected String produceSound() {
        return "C'est le noooooooooooooooord.";
    }

    @Override
    public void actAsFantasticBeing() {
        checkNotResting();
        increaseMagic(40);
        increaseHunger(15);
        if (!isAlive()) return;
        increaseFatigue(3);
    }
}
