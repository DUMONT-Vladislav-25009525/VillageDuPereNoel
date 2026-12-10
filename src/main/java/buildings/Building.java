package buildings;
import buildings.rules.AdmissionRule;
import characters.humanoids.VisitingChild;
import characters.Food;
import characters.Npc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Represents Building in the Santa's Village simulation. */
public abstract class Building {
	
	private final double area;
	private final int capacity;
	private Cleanliness cleanliness = Cleanliness.GOOD;
	private final List<Npc> characters = new ArrayList<>();
	private final List<AdmissionRule> rules;
	private final List<Activity> activities;
	private int visites = 0;
	private boolean open;

	/** Creates a new Building instance. */
	protected Building(double area, int capacity, List<Activity> activities, List<AdmissionRule> rules, boolean open) {
		if (area <= 0) {
			throw new IllegalArgumentException("Superficie invalide");
		}
		if (capacity < 0) {
			throw new IllegalArgumentException("Capacité invalide");
			}
		if (activities == null || rules == null) {
			throw new IllegalArgumentException("Activité ou règles null");
		}
		this.area = area;
        this.capacity = capacity;
        this.rules = List.copyOf(rules);
        this.activities = List.copyOf(activities);
        this.open = open;
    }
	
	/** Creates a new Building instance. */
	protected Building(double area, int capacity, List<Activity> activities,
						List<AdmissionRule> rules) {
		this(area, capacity, activities, rules, false);
	}
	
	private boolean isAdmitted(Npc p) {
	    for (AdmissionRule r : rules) {
	        if (r.allows(this, p)) return true;
	    }
	    return false;
	}
	
	private void executeActivities(Npc p) {
		if (p instanceof VisitingChild && !activities.contains(Activity.ENTERTAIN)) {
			Activity.ENTERTAIN.execute(p);
		}
		for (Activity a : activities) {
			if (!p.isAlive()) {
				return;
			}
			a.execute(p);
		}
	}
	
    /** Executes canWelcome. */
    public boolean canWelcome(Npc p) {
        return open && p != null && p.isAlive() && characters.size() < capacity
                && !characters.contains(p) && isAdmitted(p);
    }

    /** Executes welcome. */
    public final boolean welcome(Npc p) {
        if (!canWelcome(p)) {
            return false;
        }
        characters.add(p);
        executeActivities(p);
        if (p.isAlive()) {
            p.setLocation(this);
        } else {
            characters.remove(p);
        }
        degrade();
        return true;
    }
    
    /** Executes transfer. */
    public boolean transfer(Npc p, Building destination) {
		if (p == null || destination == null || destination == this || !characters.contains(p)) {
			return false;
		}
		characters.remove(p);
		if (destination.welcome(p)) {
			return true;
		}
		characters.add(p);
		return false;
	}
    
    /** Executes simulationTurn. */
    public void simulationTurn() {
		for (Npc p : new ArrayList<>(characters)) {
			executeActivities(p);
		}
	}

	/** Executes leave. */
	public boolean leave(Npc p) {
		if (p != null && characters.remove(p)) {
			p.setLocation(null);
			return true;
		}
		return false;
	}

    /** Executes removeCharacter. */
    public boolean removeCharacter(Npc p) {
    	return leave(p);
    }

    /** Executes degradeCleanliness. */
    public void degradeCleanliness() {
    	dirty();
    }

    /** Executes isStorage. */
    public boolean isStorage() {
        return false;
    }

    /** Executes restock. */
    public boolean restock(Food nourriture, int quantite) {
        return false;
    }
    
    /** Executes degrade. */
    protected void degrade() {
        visites++;
        if (visites % 3 == 0) {
        	dirty();
        }
    }
    
    /** Executes dirty. */
    public void dirty() {
        if (cleanliness == Cleanliness.GOOD) {
        	cleanliness = Cleanliness.FAIR;
        }
        else if (cleanliness == Cleanliness.FAIR){
        	cleanliness = Cleanliness.BAD;
        }
    }
    
    /** Executes canBeMaintained. */
    public boolean canBeMaintained() {
    	return cleanliness == Cleanliness.BAD && characters.isEmpty();
    }

    /** Executes maintain. */
    public boolean maintain() {
    	if (!canBeMaintained()) {
    		return false;
    	}
    	cleanliness = Cleanliness.GOOD;
    	return true;
	}
	
    /** Executes getCharacterCount. */
    public int getCharacterCount() {
    	return characters.size();
    }
    
    /** Executes getCharacters. */
    public List<Npc> getCharacters() {
    	return Collections.unmodifiableList(characters);
    }
    
    /** Executes getArea. */
    public double getArea() {
    	return area;
    }
    
    /** Executes getCapacity. */
    public int getCapacity() {
    	return capacity;
    }

    /** Executes getName. */
    public String getName() {
    	return getClass().getSimpleName();
    }
    
    /** Executes getCleanliness. */
    public Cleanliness getCleanliness() {
    	return cleanliness;
    }
    
    /** Executes isOpen. */
    public boolean isOpen() {
    	return open;
    }

    /** Executes open. */
    public void open() {
    	open = true;
    }

    /** Executes close. */
    public void close() {
    	open = false;
    }
    
    /** Executes displayCharacteristics. */
    public String displayCharacteristics() {
		StringBuilder caracteristiques = new StringBuilder()
				.append(getName()).append('\n')
				.append("  Superficie : ").append(area).append('\n')
				.append("  Capacité : ").append(capacity).append('\n')
				.append("  Propreté : ").append(cleanliness).append('\n')
				.append("  Ouvert : ").append(open ? "oui" : "non").append('\n')
				.append("  Présents : ").append(characters.size()).append('\n');
		if (characters.isEmpty()) {
			caracteristiques.append("  (aucun personnage)\n");
		}
		for (Npc p : characters) {
			caracteristiques.append(" - ").append(p).append('\n');
		}
		return caracteristiques.toString();
    }

    /** Executes display. */
    public void display() {
		System.out.print(displayCharacteristics());
	}
    

}
