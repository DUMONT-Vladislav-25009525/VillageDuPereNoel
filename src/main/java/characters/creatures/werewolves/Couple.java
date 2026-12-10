package characters.creatures.werewolves;

/** Represents Couple in the Santa's Village simulation. */
public class Couple {
    private final Werewolf firstWerewolf;
    private final Werewolf secondWerewolf;

    /** Creates a new Couple instance. */
    public Couple(Werewolf firstWerewolf, Werewolf secondWerewolf) {
        if (firstWerewolf == null || secondWerewolf == null) {
            throw new IllegalArgumentException("Both lycanthropes must be non-null");
        }
        if (firstWerewolf == secondWerewolf) {
            throw new IllegalArgumentException("Both lycanthropes must be different");
        }
        this.firstWerewolf = firstWerewolf;
        this.secondWerewolf = secondWerewolf;
    }

    /** Executes getFirstWerewolf. */
    public Werewolf getFirstWerewolf() {
        return firstWerewolf;
    }

    /** Executes getSecondWerewolf. */
    public Werewolf getSecondWerewolf() {
        return secondWerewolf;
    }

    @Override
    /** Executes toString. */
    public String toString() {
        return "Couple{" +
                "firstLycanthrope=" + firstWerewolf +
                ", secondLycanthrope=" + secondWerewolf +
                '}';
    }
}
