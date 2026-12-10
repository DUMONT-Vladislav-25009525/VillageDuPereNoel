package buildings.types;

import buildings.Building;

import java.util.List;

public class SantaHouse extends Building {
	
	private static final double SUPERFICIE = 250.0;
    private static final SantaHouse INSTANCE = new SantaHouse();

    private SantaHouse() {
        super(SUPERFICIE, 0, List.of(), List.of());
    }

    public static SantaHouse getInstance() {
        return INSTANCE;
    }
    
}