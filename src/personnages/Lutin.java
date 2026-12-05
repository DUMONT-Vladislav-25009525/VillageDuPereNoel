package personnages;

public class Lutin extends Humanoide implements Divertissable, Travailleur, EtreFantastique{
    public Lutin(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    public String emettreSon(){
        return "J'adore travailler pour le Pere Noël !";
    }

    @Override
    public void seDivertir() {

    }

    @Override
    public void agirEnEtreFantastique() {

    }

    @Override
    public void travailler() {

    }
}
