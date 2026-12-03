package personnages;

public class FeeDeNoel extends Humanoide implements Travailleur, EtreFantastique{
    public FeeDeNoel(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie);
    }

    @Override
    public String emettreSon(){
        return "Noël c'est vraiment magique !";
    }
}
