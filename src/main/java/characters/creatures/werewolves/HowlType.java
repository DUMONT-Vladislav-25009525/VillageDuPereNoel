package characters.creatures.werewolves;

/** Represents HowlType in the Santa's Village simulation. */
public enum HowlType {
    /** Enum constant BELONGING. */
    BELONGING("Appartenance"),
    /** Enum constant DOMINATION. */
    DOMINATION("Domination"),
    /** Enum constant SUBMISSION. */
    SUBMISSION("Soumission"),
    /** Enum constant AGGRESSION. */
    AGGRESSION("Agressivité");

    private final String label;

    HowlType(String label) {
        this.label = label;
    }

    @Override
    /** Executes toString. */
    public String toString() {
        return label;
    }
}
