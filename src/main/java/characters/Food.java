package characters;

public enum Food {
    COOKIES("Biscuits", 25 ),
    HOT_CHOCOLATE("Chocolat chaud", 15),
    MARSHMALLOWS("Guimauves", 10),
    OATMEAL("Gruau d'avoine", 50),
    CANDIES("Bonbons", 20),
    CANDY_CANE("Sucre d'orge", 35);


    private final String name;
    private final int nutritionalValue;

    Food(String name, int nutritionalValue) {
        this.name = name;
        this.nutritionalValue = nutritionalValue;
    }

    public int getNutritionalValue() {
        return nutritionalValue;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "personnages.Nourriture{" +
                "nom='" + name + '\'' +
                ", valeurNutritive=" + nutritionalValue +
                '}';
    }
}
