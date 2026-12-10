package characters;

import characters.creatures.werewolves.Werewolf;
import java.util.List;
import java.util.Random;

/** Represents DeadlyEncounter in the Santa's Village simulation. */
public class DeadlyEncounter {
    private static final double PROBA_BASE = 0.15;
    private static final double BONUS_REPOS = 0.35;
    private static final double BONUS_BRUIT = 0.10;
    private static final double BONUS_LYCANTHROPE = 0.20;
    private static final int PEUR = 80;

    private final Random random;

    /** Creates a new DeadlyEncounter instance. */
    public DeadlyEncounter() {
        this(new Random());
    }

    /** Creates a new DeadlyEncounter instance. */
    public DeadlyEncounter(Random random) {
        this.random = random;
    }

    private static double computeProbability(Humanoid h, Creature c) {
        double proba = PROBA_BASE;

        if (h.isResting()) {
            proba += BONUS_REPOS;
        } else if (h.isNoisy()) {
            proba += BONUS_BRUIT;
        }

        if (c instanceof Werewolf) {
            proba += BONUS_LYCANTHROPE;
        }

        return Math.min(0.95, Math.max(0.0, proba));
    }

    /** Executes occur. */
    public void occur(Humanoid h, Creature c) {
        if (h == null || c == null) throw new IllegalArgumentException("Un des personnages n'existe pas.");
        c.checkSameLocationAs(h);
        c.checkNotResting();
        h.checkAlive();

        double proba = computeProbability(h, c);
        boolean devore = random.nextDouble() < proba;

        if (devore) {
            c.devour(h);

            if (c.getLocation() != null) {
                List<Npc> personnagesAProximite = c.getLocation().getCharacters();
                for (Npc p : personnagesAProximite) {
                    if (p != h && p instanceof Humanoid) {
                        p.decreaseMagic(PEUR);
                    }
                }
            }
        }
    }
}
