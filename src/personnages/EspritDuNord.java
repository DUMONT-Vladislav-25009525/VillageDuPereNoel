package personnages;

public class EspritDuNord extends Creature implements EtreFantastique{
    public EspritDuNord(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie);
    }

    @Override
    public String emettreSon() {
        return "C'est le noooooooooooooooord.";
    }
}
