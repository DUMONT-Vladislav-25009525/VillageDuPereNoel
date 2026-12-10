package buildings.types;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

import buildings.Building;
import characters.Food;

/** Represents Storage in the Santa's Village simulation. */
public class Storage extends Building {
	
	private static final double SUPERFICIE = 500.0;
	private static final int CAPACITE = 0;
	private static final int CAPACITE_STOCK = 100;
	private final Map<Food, Integer> stockNourriture = new HashMap<>();

	/** Creates a new Storage instance. */
	public Storage() {
		super(SUPERFICIE, CAPACITE, List.of(), List.of());
	}
	
	@Override
	/** Executes degrade. */
	protected void degrade() {
    }

    @Override
    /** Executes dirty. */
    public void dirty() {
    }
	
    /** Executes restock. */
    public boolean restock(Food nourriture, int quantite) {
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
    /** Executes isStorage. */
    public boolean isStorage() {
    	return true;
    }

    /** Executes consumeFood. */
    public boolean consumeFood(Food nourriture, int quantite) {
	    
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
	
	/** Executes displayStock. */
	public void displayStock() {
		
	    stockNourriture.forEach((nourriture, quantite) ->
	        System.out.println(nourriture.getName() + " : " + quantite)
	    );
	}

}
