package characters.creatures.werewolves;

import java.util.Objects;

public class Howl {
    private final HowlType type;
    private final Werewolf sender;
    private final boolean response;

    public Howl(HowlType type, Werewolf sender, boolean response) {
        this.type = Objects.requireNonNull(type, "Le hurlement ne peut pas être nul");
        this.sender = Objects.requireNonNull(sender, "L'expéditeur du hurlement ne peut pas être nul");
        if (!this.sender.isAlive()) {
            throw new IllegalArgumentException("L'expéditeur du hurlement ne peut pas être mort");
        }
        this.response = response;
    }

    public Howl(HowlType type, Werewolf sender) {
        this(type, sender, false);
    }

    public HowlType getType() {
        return type;
    }

    public Werewolf getSender() {
        return sender;
    }

    public boolean isResponse() {
        return response;
    }
}
