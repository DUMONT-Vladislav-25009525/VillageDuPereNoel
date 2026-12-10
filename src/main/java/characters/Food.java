package characters;

/** Represents Food in the Santa's Village simulation. */
public enum Food {
    /** Enum constant COOKIES. */
    COOKIES("Biscuits", 25 ),
    /** Enum constant HOT_CHOCOLATE. */
    HOT_CHOCOLATE("Chocolat chaud", 15),
    /** Enum constant MARSHMALLOWS. */
    MARSHMALLOWS("Guimauves", 10),
    /** Enum constant OATMEAL. */
    OATMEAL("Gruau d'avoine", 50),
    /** Enum constant CANDIES. */
    CANDIES("Bonbons", 20),
    /** Enum constant CANDY_CANE. */
    CANDY_CANE("Sucre d'orge", 35);


    private final String name;
    private final int nutritionalValue;

    Food(String name, int nutritionalValue) {
        this.name = name;
        this.nutritionalValue = nutritionalValue;
    }

    /** Executes getNutritionalValue. */
    public int getNutritionalValue() {
        return nutritionalValue;
    }

    /** Executes getName. */
    public String getName() {
        return name;
    }

    @Override
    /** Executes toString. */
    public String toString() {
        return "personnages.Nourriture{" +
                "nom='" + name + '\'' +
                ", valeurNutritive=" + nutritionalValue +
                '}';
    }
}
