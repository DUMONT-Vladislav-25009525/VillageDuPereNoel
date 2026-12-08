package batiments.types;

import batiments.Batiment;

import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.util.List;

public class TourHorloge extends Batiment {
	
	private static final TourHorloge INSTANCE = new TourHorloge();
	
	private static final double SUPERFICIE = 150.0;

	 private TourHorloge() {
		 super(SUPERFICIE, 0, List.of(), List.of());
	 }
    
	public static TourHorloge getInstance() {
		return INSTANCE;
	}

	public void afficherMagieTotale(int magieTotale) {
		System.out.println("Magie totale du village : " + magieTotale);
	} // à adapter avec le niveau total de magie du village, à calculer dans la classe Village
	
	public void donnerHeure() {
        System.out.println("Heure au village du Père Noël : "
				+ ZonedDateTime.now(ZoneId.of("UTC")));
    }
	

}
