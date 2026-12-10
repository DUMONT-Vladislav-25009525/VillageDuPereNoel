package characters.humanoids;

import characters.Humanoid;
import characters.Gender;
import characters.interfaces.Worker;

/** Represents PostmanElf in the Santa's Village simulation. */
public class PostmanElf extends Humanoid implements Worker {
    /** Creates a new PostmanElf instance. */
    public PostmanElf(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    /** Executes produceSound. */
    protected String produceSound(){
        return "Je suis le postier. Mon courrier est précieux";
    }

    @Override
    /** Executes work. */
    public void work() {
        checkNotResting();
        increaseMagic(5);
        increaseFatigue(15);
        if (!isAlive()) return;
        increaseHunger(5);
    }
}
