package batiments.types;

import batiments.Batiment;

import java.util.List;

public class MaisonPereNoel extends Batiment {
	
	private static final double SUPERFICIE = 250.0;
    private static final MaisonPereNoel INSTANCE = new MaisonPereNoel();

    private MaisonPereNoel() {
        super(SUPERFICIE, 0, List.of(), List.of());
    }

    public static MaisonPereNoel getInstance() {
        return INSTANCE;
    }
    
}