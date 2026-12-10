package buildings.types;

import buildings.Building;

import java.util.List;

/** Represents SantaHouse in the Santa's Village simulation. */
public class SantaHouse extends Building {
	
	private static final double SUPERFICIE = 250.0;
    private static final SantaHouse INSTANCE = new SantaHouse();

    private SantaHouse() {
        super(SUPERFICIE, 0, List.of(), List.of());
    }

    /** Executes getInstance. */
    public static SantaHouse getInstance() {
        return INSTANCE;
    }
    
}
