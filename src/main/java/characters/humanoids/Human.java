package characters.humanoids;

import characters.Humanoid;
import characters.Gender;

/** Represents Human in the Santa's Village simulation. */
public class Human extends Humanoid {
    /** Creates a new Human instance. */
    public Human(String name, Gender gender, int age, int hunger, int fatigue,
                 int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    /** Executes produceSound. */
    protected String produceSound() {
        return "Je suis un humain!";
    }
}
