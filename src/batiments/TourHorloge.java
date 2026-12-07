package batiments;

import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.util.List;
import village.Village;

public class TourHorloge extends Batiment{
	
	private static final TourHorloge INSTANCE = new TourHorloge();
	private Village village;
	
	private static final double SUPERFICIE = 150.0;

	 private TourHorloge() {
		 super(SUPERFICIE, 0, List.of(), List.of());
	 }
    
	public static TourHorloge getInstance(Village village) {
		if (village == null) {
			throw new IllegalArgumentException("Le village ne peut pas être nul.");
		}
		synchronized (INSTANCE) {
			if (INSTANCE.village == null) {
				INSTANCE.village = village;
			} else if (INSTANCE.village != village) {
				throw new IllegalStateException("La tour est déjà associée à un autre village.");
			}
			return INSTANCE;
		}
	}

	public void afficherMagieTotale() {
		System.out.println("Magie totale du village : " + village.calculerMagieTotale());
	}
	
	public void donnerHeure() {
        ZonedDateTime heure = ZonedDateTime.now(ZoneId.of("UTC"));
        System.out.println("Heure au village du Père Noël : " + heure);
    }
	

}
