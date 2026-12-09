package batiments;
import batiments.regles.RegleAdmission;
import personnages.humanoides.EnfantVisiteur;
import personnages.Nourriture;
import personnages.Personnage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Batiment {
	
	private final double superficie;
	private final int capaciteAccueil;
	private Proprete proprete = Proprete.BON;
	private final List<Personnage> personnages = new ArrayList<>();
	private final List<RegleAdmission> regles;
	private final List<Activite> activites;
	private int visites = 0;
	private boolean ouvert;

	protected Batiment(double superficie, int capaciteAccueil, List<Activite> activites, List<RegleAdmission> regles, boolean ouvert) {
		if (superficie <= 0) {
			throw new IllegalArgumentException("Superficie invalide");
		}
		if (capaciteAccueil < 0) {
			throw new IllegalArgumentException("Capacité invalide");
			}
		if (activites == null || regles == null) {
			throw new IllegalArgumentException("Activité ou règles null");
		}
		this.superficie = superficie;
        this.capaciteAccueil = capaciteAccueil;
        this.regles = List.copyOf(regles);
        this.activites = List.copyOf(activites);
        this.ouvert = ouvert;
    }
	
	protected Batiment(double superficie, int capaciteAccueil, List<Activite> activites,
						List<RegleAdmission> regles) {
		this(superficie, capaciteAccueil, activites, regles, false);
	}
	
	private boolean estAdmis(Personnage p) {
	    for (RegleAdmission r : regles) {
	        if (r.autorise(this, p)) return true;
	    }
	    return false;
	}
	
	private void executerActivites(Personnage p) {
		if (p instanceof EnfantVisiteur && !activites.contains(Activite.SE_DIVERTIR)) {
			Activite.SE_DIVERTIR.executer(p);
		}
		for (Activite a : activites) {
			if (!p.isEnVie()) {
				return;
			}
			a.executer(p);
		}
	}
	
    public final boolean accueillir(Personnage p) {
        if (!ouvert || p == null || !p.isEnVie() || personnages.size() >= capaciteAccueil || personnages.contains(p)|| !estAdmis(p)) {
            return false;
        }
        personnages.add(p);
        executerActivites(p);
        if (p.isEnVie()) {
            p.setLocalisation(this);
        } else {
            personnages.remove(p);
        }
        degradation();
        return true;
    }
    
    public boolean transferer(Personnage p, Batiment destination) {
		if (p == null || destination == null || destination == this || !personnages.contains(p)) {
			return false;
		}
		personnages.remove(p);
		if (destination.accueillir(p)) {
			return true;
		}
		personnages.add(p);
		return false;
	}
    
    public void tourDeSimulation() {
		for (Personnage p : new ArrayList<>(personnages)) {
			executerActivites(p);
		}
	}

	public boolean quitter(Personnage p) {
		if (p != null && personnages.remove(p)) {
			p.setLocalisation(null);
			return true;
		}
		return false;
	}

    public boolean retirer(Personnage p) {
    	return quitter(p);
    }

    public void degraderProprete() {
    	salir();
    }

    public boolean estReserve() {
        return false;
    }

    public boolean reapprovisionner(Nourriture nourriture, int quantite) {
        return false;
    }
    
    protected void degradation() {
        visites++;
        if (visites % 3 == 0) {
        	salir();
        }
    }
    
    public void salir() {
        if (proprete == Proprete.BON) {
        	proprete = Proprete.CORRECT;
        }
        else if (proprete == Proprete.CORRECT){
        	proprete = Proprete.MAUVAIS;
        }
    }
    
    public boolean peutEtreEntretenu() {
    	return proprete == Proprete.MAUVAIS && personnages.isEmpty();
    }

    public boolean entretenir() {
    	if (!peutEtreEntretenu()) {
    		return false;
    	}
    	proprete = Proprete.BON;
    	return true;
	}
	
    public int getNbPersonnages() {
    	return personnages.size();
    }
    
    public List<Personnage> getPersonnages() {
    	return Collections.unmodifiableList(personnages);
    }
    
    public double getSuperficie() {
    	return superficie;
    }
    
    public int getCapaciteAccueil() {
    	return capaciteAccueil;
    }

    public String getNom() {
    	return getClass().getSimpleName();
    }
    
    public Proprete getProprete() {
    	return proprete;
    }
    
    public boolean estOuvert() {
    	return ouvert;
    }

    public void ouvrir() {
    	ouvert = true;
    }

    public void fermer() {
    	ouvert = false;
    }
    
    public String afficherCaracteristiques() {
		StringBuilder caracteristiques = new StringBuilder()
				.append(getNom()).append('\n')
				.append("  Superficie : ").append(superficie).append('\n')
				.append("  Capacité : ").append(capaciteAccueil).append('\n')
				.append("  Propreté : ").append(proprete).append('\n')
				.append("  Ouvert : ").append(ouvert ? "oui" : "non").append('\n')
				.append("  Présents : ").append(personnages.size()).append('\n');
		if (personnages.isEmpty()) {
			caracteristiques.append("  (aucun personnage)\n");
		}
		for (Personnage p : personnages) {
			caracteristiques.append(" - ").append(p).append('\n');
		}
		return caracteristiques.toString();
    }

    public void afficher() {
		System.out.print(afficherCaracteristiques());
	}
    

}
