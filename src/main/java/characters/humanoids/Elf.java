package characters.humanoids;

import buildings.types.Workshop;
import buildings.types.PostOffice;
import characters.NoiseLevel;
import characters.Creature;
import characters.Humanoid;
import characters.Npc;
import characters.Gender;
import characters.interfaces.Entertainable;
import characters.interfaces.FantasticBeing;
import characters.interfaces.Worker;

import java.util.List;

/** Represents Elf in the Santa's Village simulation. */
public class Elf extends Humanoid implements Entertainable, Worker, FantasticBeing {
    private boolean prankster;

    /** Creates a new Elf instance. */
    public Elf(String name, Gender gender, int age, int hunger, int fatigue, int magic, boolean resting) {
        super(name, gender, age, hunger, fatigue, magic, resting);
        this.prankster = false;
    }

    @Override
    /** Executes produceSound. */
    protected String produceSound(){
        if (isPrankster()) return "Niark niark niark, je suis malicieux...";
        return "J'adore travailler pour le Pere Noël !";
    }

    /** Executes isPrankster. */
    public boolean isPrankster() {
        return prankster;
    }

    /** Executes becomePrankster. */
    public void becomePrankster() {
        this.prankster = true;
    }

    /** Executes becomeNormal. */
    public void becomeNormal() {
        this.prankster = false;
    }

    /** Executes playPrank. */
    public void playPrank(Prank farce) {
        if (farce == null) throw new IllegalArgumentException("La farce ne peut pas être nulle");
        if (!this.prankster) {
            throw new IllegalStateException("Ce lutin doit d'abord se transformer en lutin farceur !");
        }
        checkNotResting();
        setNoiseLevel(NoiseLevel.NOISY);
        if (getLocation() != null){
           List<Npc> personnagesAProximite = getLocation().getCharacters();

            boolean enLieuDeTravail = getLocation() instanceof Workshop || getLocation() instanceof PostOffice;

           for (Npc p : personnagesAProximite){
               if (p == this) continue;
               if (p instanceof Creature) p.decreaseMagic(farce.getLevel());
               if (enLieuDeTravail) continue;
               if (p instanceof Humanoid) p.increaseMagic(farce.getLevel());
           }
        }
    }

    @Override
    /** Executes entertain. */
    public void entertain() {
        checkNotResting();
        increaseMagic(5);
        increaseHunger(15);
        if (!isAlive()) return;
        increaseFatigue(5);
    }

    @Override
    /** Executes actAsFantasticBeing. */
    public void actAsFantasticBeing() {
        checkNotResting();
        increaseMagic(15);
        increaseHunger(10);
        if (!isAlive()) return;
        increaseFatigue(10);
    }

    @Override
    /** Executes work. */
    public void work() {
        checkNotResting();
        increaseMagic(8);
        increaseHunger(6);
        if (!isAlive()) return;
        increaseFatigue(16);
    }
}
