package characters.humanoids;

import characters.Humanoid;
import characters.Gender;
import characters.interfaces.FantasticBeing;
import characters.interfaces.Worker;

public class ChristmasFairy extends Humanoid implements Worker, FantasticBeing {
    public ChristmasFairy(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    protected String produceSound(){
        return "Noël c'est vraiment magique !";
    }

    @Override
    public void actAsFantasticBeing() {
        checkNotResting();
        increaseMagic(20);
        increaseHunger(10);
        if (!isAlive()) return;
        increaseFatigue(10);
    }

    @Override
    public void work() {
        checkNotResting();
        increaseMagic(5);
        increaseHunger(2);
        if (!isAlive()) return;
        increaseFatigue(4);
    }
}
