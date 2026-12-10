package characters.humanoids;

import characters.Humanoid;
import characters.Gender;

public class Human extends Humanoid {
    public Human(String name, Gender gender, int age, int hunger, int fatigue,
                 int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    protected String produceSound() {
        return "Je suis un humain!";
    }
}
