package village;

import batiments.Batiment;
import personnages.Personnage;

/**
 * Command moving a character between two buildings with undo support.
 */
public class TransferCommand implements SantaCommand {
    private final PereNoel santa;
    private final Village village;
    private final Personnage character;
    private final Batiment origin;
    private final Batiment destination;
    private boolean executed;

    public TransferCommand(PereNoel santa, Village village, Personnage character, Batiment origin, Batiment destination) {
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
        if (destination.getPersonnages().contains(character)) {
            santa.transferCharacter(character, destination, origin);
        }
        executed = false;
    }

    @Override
    public String getDescription() {
        return character.getNom() + " -> " + village.getBuildingName(destination);
    }
}
