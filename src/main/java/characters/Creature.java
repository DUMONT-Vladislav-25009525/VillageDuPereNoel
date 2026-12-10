package characters;

/** Represents Creature in the Santa's Village simulation. */
public non-sealed abstract class Creature extends Npc{
    /** Creates a new Creature instance. */
    public Creature(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    /** Executes devour. */
    public void devour(Humanoid h){
        checkNotResting();
        if (h == null) throw new IllegalArgumentException("Il n'y a rien à manger");
        h.checkAlive();
        checkSameLocationAs(h);
        h.die();
    }
}
