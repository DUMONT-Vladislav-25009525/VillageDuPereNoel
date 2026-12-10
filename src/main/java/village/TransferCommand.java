package village;

import buildings.Building;
import characters.Npc;

/**
 * Command moving a character between two buildings with undo support.
 */
public class TransferCommand implements SantaCommand {
    private final Santa santa;
    private final Village village;
    private final Npc character;
    private final Building origin;
    private final Building destination;
    private boolean executed;

    public TransferCommand(Santa santa, Village village, Npc character, Building origin, Building destination) {
        this.santa = santa;
        this.village = village;
        this.character = character;
        this.origin = origin;
        this.destination = destination;
    }

    @Override
    public boolean execute() {
        if (santa.transferCharacter(character, origin, destination)) {
            executed = true;
            return true;
        }
        return false;
    }

    @Override
    public void undo() {
        if (!executed) {
            return;
        }
        if (destination.getCharacters().contains(character)) {
            santa.transferCharacter(character, destination, origin);
        }
        executed = false;
    }

    @Override
    public String getDescription() {
        return character.getName() + " -> " + village.getBuildingName(destination);
    }
}
