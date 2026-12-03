package personnages;

public enum Nourriture {
    BISCUITS("Biscuits", 25 ),
    CHOCOLAT_CHAUD("Chocolat chaud", 15),
    GUIMAUVES("Guimauves", 10),
    GRUAU_D_AVOINE("Gruau d'avoine", 50),
    BONBONS("Bonbons", 20),
    SUCRE_D_ORGE("Sucre d'orge", 35);


    private final String nom;
    private final int valeurNutritive;

    Nourriture(String nom, int valeurNutritive) {
        this.nom = nom;
        this.valeurNutritive = valeurNutritive;
    }

    public int getValeurNutritive() {
        return valeurNutritive;
    }

    public String getNom() {
        return nom;
    }

    @Override
    public String toString() {
        return "personnages.Nourriture{" +
                "nom='" + nom + '\'' +
                ", valeurNutritive=" + valeurNutritive +
                '}';
    }
}
