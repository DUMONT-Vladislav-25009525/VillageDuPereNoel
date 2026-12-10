package village;

import buildings.Building;

/**
 * Command pattern implementation for maintaining (cleaning) an empty dirty building.
 */
public class MaintainCommand implements SantaCommand {
    private final Santa santa;
    private final Village village;
    private final Building building;
    private boolean executed;

    /** Creates a new MaintainCommand instance. */
    public MaintainCommand(Santa santa, Village village, Building building) {
        if (santa == null || village == null || building == null) {
            throw new IllegalArgumentException("MaintainCommand arguments cannot be null");
        }
        this.santa = santa;
        this.village = village;
        this.building = building;
    }

    @Override
    /** Executes execute. */
    public boolean execute() {
        executed = santa.requestMaintenance(building);
        if (executed) {
            village.notifyObservers();
        }
        return executed;
    }

    @Override
    /** Executes undo. */
    public void undo() {
        if (executed) {
            building.dirty();
            building.dirty();
            executed = false;
            village.notifyObservers();
        }
    }

    @Override
    /** Executes getDescription. */
    public String getDescription() {
        return "Entretien de " + village.getBuildingName(building);
    }
}
