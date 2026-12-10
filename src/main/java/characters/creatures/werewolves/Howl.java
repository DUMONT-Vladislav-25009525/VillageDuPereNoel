package characters.creatures.werewolves;

import java.util.Objects;

/** Represents Howl in the Santa's Village simulation. */
public class Howl {
    private final HowlType type;
    private final Werewolf sender;
    private final boolean response;

    /** Creates a new Howl instance. */
    public Howl(HowlType type, Werewolf sender, boolean response) {
        this.type = Objects.requireNonNull(type, "Le hurlement ne peut pas être nul");
        this.sender = Objects.requireNonNull(sender, "L'expéditeur du hurlement ne peut pas être nul");
        if (!this.sender.isAlive()) {
            throw new IllegalArgumentException("L'expéditeur du hurlement ne peut pas être mort");
        }
        this.response = response;
    }

    /** Creates a new Howl instance. */
    public Howl(HowlType type, Werewolf sender) {
        this(type, sender, false);
    }

    /** Executes getType. */
    public HowlType getType() {
        return type;
    }

    /** Executes getSender. */
    public Werewolf getSender() {
        return sender;
    }

    /** Executes isResponse. */
    public boolean isResponse() {
        return response;
    }
}
