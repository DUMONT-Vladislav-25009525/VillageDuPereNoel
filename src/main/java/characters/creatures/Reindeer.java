package characters.creatures;

import characters.Creature;
import characters.Gender;

public class Reindeer extends Creature {
    public Reindeer(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    protected String produceSound() {
        return "Je suis un renne, ça pousse fort ici.";
    }


}
