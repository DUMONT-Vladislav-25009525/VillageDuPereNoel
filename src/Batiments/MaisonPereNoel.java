package Batiments;

import java.util.List;

public class MaisonPereNoel extends Batiment {
	
	private static final double SUPERFICIE = 2500.0;

    private static MaisonPereNoel instance;

    private MaisonPereNoel() {
        super(SUPERFICIE, 0, List.of(), List.of());
    }

    public static synchronized MaisonPereNoel getInstance() {
        if (instance == null) {
            instance = new MaisonPereNoel();
        }
        return instance;
    }
    
}