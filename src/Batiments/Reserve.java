package Batiments;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Reserve extends Batiment{
	
	private static final double SUPERFICIE = 500.0;
	private static final int CAPACITE = 0;
	private final Map<String, Integer> stockNourriture = new HashMap<>();

	protected Reserve(double superficie, int capaciteAccueil, List<Activite> activites, List<RegleAdmission> regles) {
		super(SUPERFICIE, CAPACITE, List.of(), List.of());
	}
	
	@Override
	protected void degradation() {
        // La reserve ne se dégrade pas car elle n'a pas besoin d'entretien
    }
	
	public boolean retirerNourriture(String nourriture, int quantite) {
	    
		if (nourriture == null || quantite <= 0) {
	        return false;
	    }

	    int stock = stockNourriture.getOrDefault(nourriture, 0);

	    if (stock < quantite) {
	        return false;
	    }

	    stockNourriture.put(nourriture, stock - quantite);
	    return true;
	}
	
	public void afficherStock() {
		
	    stockNourriture.forEach((nourriture, quantite) ->
	        System.out.println(nourriture + " : " + quantite)
	    );
	}

}
