package characters.creatures;

import characters.Creature;
import characters.Gender;

/** Represents Reindeer in the Santa's Village simulation. */
public class Reindeer extends Creature {
    /** Creates a new Reindeer instance. */
    public Reindeer(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    /** Executes produceSound. */
    protected String produceSound() {
        return "Je suis un renne, ça pousse fort ici.";
    }


}
