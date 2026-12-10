package personnages;

import personnages.creatures.lycanthropes.Lycanthrope;
import java.util.List;
import java.util.Random;

public class RencontreFunebre {
    private static final double PROBA_BASE = 0.15;
    private static final double BONUS_REPOS = 0.35;
    private static final double BONUS_BRUIT = 0.10;
    private static final double BONUS_LYCANTHROPE = 0.20;
    private static final int PEUR = 80;

    private final Random random;

    public RencontreFunebre() {
        this(new Random());
    }

    public RencontreFunebre(Random random) {
        this.random = random;
    }

    private static double calculerProbabilite(Humanoide h, Creature c) {
        double proba = PROBA_BASE;

        if (h.isEnRepos()) {
            proba += BONUS_REPOS;
        } else if (h.isBruyant()) {
            proba += BONUS_BRUIT;
        }

        if (c instanceof Lycanthrope) {
            proba += BONUS_LYCANTHROPE;
        }

        return Math.min(0.95, Math.max(0.0, proba));
    }

    public void seDerouler(Humanoide h, Creature c) {
        if (h == null || c == null) throw new IllegalArgumentException("Un des personnages n'existe pas.");
        c.verifMemeEndroitQue(h);
        c.verifierNonRepos();
        h.verifierEnVie();

        double proba = calculerProbabilite(h, c);
        boolean devore = random.nextDouble() < proba;

        if (devore) {
            c.devorer(h);

            if (c.getLocalisation() != null) {
                List<Personnage> personnagesAProximite = c.getLocalisation().getPersonnages();
                for (Personnage p : personnagesAProximite) {
                    if (p != h && p instanceof Humanoide) {
                        p.baisserMagie(PEUR);
                    }
                }
            }
        }
    }
}