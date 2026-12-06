package Batiments;

import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.util.List;

public class TourHorloge extends Batiment{
	
	private static TourHorloge instance;
	private int magieTotale = 0;
	
	private static final double SUPERFICIE = 150.0;

	 private TourHorloge() {
		 super(SUPERFICIE, 0, List.of(), List.of());
	 }
    
	 public void ajouterMagie(int quantite) {
		 if (quantite > 0) {
            magieTotale += quantite;
        }
    }
	 
	public static synchronized TourHorloge getInstance() {
		if (instance == null) {
			 instance = new TourHorloge();
		 }
		 return instance;
	}
	
	public void donnerHeure() {
        ZonedDateTime heure = ZonedDateTime.now(ZoneId.of("UTC"));
        System.out.println("Heure au village du Père Noël : " + heure);
    }
	

}
