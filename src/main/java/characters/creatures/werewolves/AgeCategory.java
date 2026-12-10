package characters.creatures.werewolves;

/** Represents AgeCategory in the Santa's Village simulation. */
public enum AgeCategory {
    /** Enum constant YOUNG. */
    YOUNG("Jeune", 0),
    /** Enum constant ADULT. */
    ADULT("Adulte", 18),
    /** Enum constant OLD. */
    OLD("Vieux", 60);

    private final String label;
    private final int ageMinimum;

    AgeCategory(String label, int ageMinimum) {
        this.label = label;
        this.ageMinimum = ageMinimum;
    }
    
    /** Executes fromAge. */
    public static AgeCategory fromAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("L'âge ne peut pas être négatif");
        }
        if (age >= OLD.ageMinimum) {
            return OLD;
        }
        if (age >= ADULT.ageMinimum) {
            return ADULT;
        }
        return YOUNG;
    }

    @Override
    /** Executes toString. */
    public String toString() {
        return label;
    }
}
