package characters.creatures.werewolves;

public class Couple {
    private final Werewolf firstWerewolf;
    private final Werewolf secondWerewolf;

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

    public Werewolf getFirstWerewolf() {
        return firstWerewolf;
    }

    public Werewolf getSecondWerewolf() {
        return secondWerewolf;
    }

    @Override
    public String toString() {
        return "Couple{" +
                "firstLycanthrope=" + firstWerewolf +
                ", secondLycanthrope=" + secondWerewolf +
                '}';
    }
}