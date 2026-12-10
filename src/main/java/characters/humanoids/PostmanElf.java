package characters.humanoids;

import characters.Humanoid;
import characters.Gender;
import characters.interfaces.Worker;

public class PostmanElf extends Humanoid implements Worker {
    public PostmanElf(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    protected String produceSound(){
        return "Je suis le postier. Mon courrier est précieux";
    }

    @Override
    public void work() {
        checkNotResting();
        increaseMagic(5);
        increaseFatigue(15);
        if (!isAlive()) return;
        increaseHunger(5);
    }
}
