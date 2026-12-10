package personnages.humanoides;

import batiments.types.Atelier;
import batiments.types.BureauPoste;
import personnages.Bruyance;
import personnages.Creature;
import personnages.Humanoide;
import personnages.Personnage;
import personnages.Sexe;
import personnages.interfaces.Divertissable;
import personnages.interfaces.EtreFantastique;
import personnages.interfaces.Travailleur;

import java.util.List;

public class Lutin extends Humanoide implements Divertissable, Travailleur, EtreFantastique {
    private boolean farceur;

    public Lutin(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
        this.farceur = false;
    }

    @Override
    protected String produireSon(){
        if (isFarceur()) return "Niark niark niark, je suis malicieux...";
        return "J'adore travailler pour le Pere Noël !";
    }

    public boolean isFarceur() {
        return farceur;
    }

    public void devenirFarceur() {
        this.farceur = true;
    }

    public void redevenirNormal() {
        this.farceur = false;
    }

    public void faireUneFarce(Farce farce) {
        if (farce == null) throw new IllegalArgumentException("La farce ne peut pas être nulle");
        if (!this.farceur) {
            throw new IllegalStateException("Ce lutin doit d'abord se transformer en lutin farceur !");
        }
        verifierNonRepos();
        setBruyance(Bruyance.BRUYANT);
        if (getLocalisation() != null){
           List<Personnage> personnagesAProximite = getLocalisation().getPersonnages();

            boolean enLieuDeTravail = getLocalisation() instanceof Atelier || getLocalisation() instanceof BureauPoste;

           for (Personnage p : personnagesAProximite){
               if (p == this) continue;
               if (p instanceof Creature) p.baisserMagie(farce.getNiveau());
               if (enLieuDeTravail) continue;
               if (p instanceof Humanoide) p.augmenterMagie(farce.getNiveau());
           }
        }
    }

    @Override
    public void seDivertir() {
        verifierNonRepos();
        augmenterMagie(5);
        augmenterFaim(15);
        if (!isEnVie()) return;
        augmenterFatigue(5);
    }

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(15);
        augmenterFaim(10);
        if (!isEnVie()) return;
        augmenterFatigue(10);
    }

    @Override
    public void travailler() {
        verifierNonRepos();
        augmenterMagie(8);
        augmenterFaim(6);
        if (!isEnVie()) return;
        augmenterFatigue(16);
    }
}
