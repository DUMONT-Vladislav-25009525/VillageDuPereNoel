package characters;

public non-sealed abstract class Humanoid extends Npc{
    public Humanoid(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }
}
