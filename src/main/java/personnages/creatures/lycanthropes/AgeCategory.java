package personnages.creatures.lycanthropes;

public enum AgeCategory {
    YOUNG("Jeune", 0),
    ADULT("Adulte", 18),
    OLD("Vieux", 60);

    private final String label;
    private final int ageMinimum;

    AgeCategory(String label, int ageMinimum) {
        this.label = label;
        this.ageMinimum = ageMinimum;
    }
    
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
    public String toString() {
        return label;
    }
}
