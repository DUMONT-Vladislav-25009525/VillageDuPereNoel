package characters;

/** Represents Humanoid in the Santa's Village simulation. */
public non-sealed abstract class Humanoid extends Npc{
    /** Creates a new Humanoid instance. */
    public Humanoid(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }
}
