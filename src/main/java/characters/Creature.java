package characters;

public non-sealed abstract class Creature extends Npc{
    public Creature(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
    }

    public void devour(Humanoid h){
        checkNotResting();
        if (h == null) throw new IllegalArgumentException("Il n'y a rien à manger");
        h.checkAlive();
        checkSameLocationAs(h);
        h.die();
    }
}
