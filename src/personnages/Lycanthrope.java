package personnages;

public class Lycanthrope extends Creature implements EtreFantastique{
    public Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie);
    }

    @Override
    public String emettreSon() {
        return "Je fais le loup très méchant.";
    }

}
