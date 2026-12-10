package characters.humanoids;

import characters.Humanoid;
import characters.Gender;
import characters.interfaces.Entertainable;

public class VisitingChild extends Humanoid implements Entertainable {
    public VisitingChild(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    @Override
    protected String produceSound(){
        return "J'adore Noël et les cadeaux !";
    }

    @Override
    public void entertain() {
        checkNotResting();
        increaseMagic(40);
        increaseHunger(20);
        if (!isAlive()) return;
        increaseFatigue(4);
    }
}
