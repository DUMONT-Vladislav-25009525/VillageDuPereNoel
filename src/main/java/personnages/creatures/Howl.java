package personnages.creatures;

import java.util.Objects;

public class Howl {
    private final HowlType type;
    private final Lycanthrope sender;

    public Howl(HowlType type, Lycanthrope sender) {
        this.type = Objects.requireNonNull(type, "L'hurlement ne peut pas être null");
        this.sender = Objects.requireNonNull(sender, "L'expéditeur de l'hurlement ne peut pas être null");
    }

    public HowlType getType() {
        return type;
    }

    public Lycanthrope getSender() {
        return sender;
    }
}
