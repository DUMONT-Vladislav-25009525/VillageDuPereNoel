package personnages.creatures.lycanthropes;

public enum HowlType {
    BELONGING("Appartenance"),
    DOMINATION("Domination"),
    SUBMISSION("Soumission"),
    AGGRESSION("Agressivité");

    private final String label;

    HowlType(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
