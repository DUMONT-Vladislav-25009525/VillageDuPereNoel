package buildings;

import characters.interfaces.Entertainable;
import characters.interfaces.FantasticBeing;
import characters.Food;
import characters.Npc;
import characters.interfaces.Worker;

/** Represents Activity in the Santa's Village simulation. */
public enum Activity {
    /** Enum constant REST. */
    REST,
    /** Enum constant EAT. */
    EAT,
    /** Enum constant WORK. */
    WORK,
    /** Enum constant ENTERTAIN. */
    ENTERTAIN,
    /** Enum constant FANTASTIC_BEHAVIOR. */
    FANTASTIC_BEHAVIOR;

    /** Executes execute. */
    public void execute(Npc p) {
    	if (p == null) return;

        switch (this) {
            case REST:
                p.rest();
                System.out.println(p + " se repose");
                break;

            case EAT:
                if (p.isResting()) {
                    p.startActivity();
                }
                p.eat(Food.COOKIES);
                System.out.println(p + " se restaure");
                break;

            case WORK:
                if (p instanceof Worker) {
                    p.startActivity();
                    ((Worker) p).work();
                    System.out.println(p + " travaille");
                }
                break;

            case ENTERTAIN:
                if (p instanceof Entertainable) {
                    p.startActivity();
                    ((Entertainable) p).entertain();
                    System.out.println(p + " se divertit");
                }
                break;

            case FANTASTIC_BEHAVIOR:
                if (p instanceof FantasticBeing) {
                    p.startActivity();
                    ((FantasticBeing) p).actAsFantasticBeing();
                    System.out.println(p + " adopte un comportement fantastique");
                }
                break;
                
            default:
                System.out.println("Activité inconnue");
                break;
        }
    }
}
