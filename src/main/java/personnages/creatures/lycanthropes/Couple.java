package personnages.creatures.lycanthropes;

public class Couple {
    private final Lycanthrope firstLycanthrope;
    private final Lycanthrope secondLycanthrope;

    public Couple(Lycanthrope firstLycanthrope, Lycanthrope secondLycanthrope) {
        if (firstLycanthrope == null || secondLycanthrope == null) {
            throw new IllegalArgumentException("Both lycanthropes must be non-null");
        }
        if (firstLycanthrope == secondLycanthrope) {
            throw new IllegalArgumentException("Both lycanthropes must be different");
        }
        this.firstLycanthrope = firstLycanthrope;
        this.secondLycanthrope = secondLycanthrope;
    }

    public Lycanthrope getFirstLycanthrope() {
        return firstLycanthrope;
    }

    public Lycanthrope getSecondLycanthrope() {
        return secondLycanthrope;
    }

    @Override
    public String toString() {
        return "Couple{" +
                "firstLycanthrope=" + firstLycanthrope +
                ", secondLycanthrope=" + secondLycanthrope +
                '}';
    }
}