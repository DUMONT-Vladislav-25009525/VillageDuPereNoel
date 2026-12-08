package batiments.types;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

import batiments.Batiment;
import personnages.Nourriture;

public class Reserve extends Batiment {
	
	private static final double SUPERFICIE = 500.0;
	private static final int CAPACITE = 0;
	private static final int CAPACITE_STOCK = 100;
	private final Map<Nourriture, Integer> stockNourriture = new HashMap<>();

	public Reserve() {
		super(SUPERFICIE, CAPACITE, List.of(), List.of());
	}
	
	@Override
	protected void degradation() {
    }

    @Override
    public void salir() {
    }
	
    public boolean reapprovisionner(Nourriture nourriture, int quantite) {
    	if (nourriture == null || quantite <= 0) {
    		return false;
    	}

    	int stockTotal = stockNourriture.values().stream().mapToInt(Integer::intValue).sum();
    	if (quantite > CAPACITE_STOCK - stockTotal) {
    		return false;
    	}

    	stockNourriture.merge(nourriture, quantite, Integer::sum);
    	return true;
    }

    @Override
    public boolean estReserve() {
    	return true;
    }

    public boolean retirerNourriture(Nourriture nourriture, int quantite) {
	    
		if (nourriture == null || quantite <= 0) {
	        return false;
	    }

	    int stock = stockNourriture.getOrDefault(nourriture, 0);

	    if (stock < quantite) {
	        return false;
	    }

	    if (stock == quantite) {
	    	stockNourriture.remove(nourriture);
	    }
		else {
	    	stockNourriture.put(nourriture, stock - quantite);
	    }
	    return true;
	}
	
	public void afficherStock() {
		
	    stockNourriture.forEach((nourriture, quantite) ->
	        System.out.println(nourriture.getNom() + " : " + quantite)
	    );
	}

}
