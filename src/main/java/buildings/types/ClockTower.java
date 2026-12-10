package buildings.types;

import buildings.Building;

import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.util.List;

/** Represents ClockTower in the Santa's Village simulation. */
public class ClockTower extends Building {
	
	private static final ClockTower INSTANCE = new ClockTower();
	
	private static final double SUPERFICIE = 150.0;

	 private ClockTower() {
		 super(SUPERFICIE, 0, List.of(), List.of());
	 }
    
	/** Executes getInstance. */
	public static ClockTower getInstance() {
		return INSTANCE;
	}

	/** Executes displayTotalMagic. */
	public void displayTotalMagic(int magieTotale) {
		System.out.println("Magie totale du village : " + magieTotale);
	} // à adapter avec le niveau total de magie du village, à calculer dans la classe Village
	
	/** Executes tellTime. */
	public void tellTime() {
        System.out.println("Heure au village du Père Noël : "
				+ ZonedDateTime.now(ZoneId.of("UTC")));
    }
	

}
