package personnages.creatures.lycanthropes;

import java.util.Objects;

public class Howl {
    private final HowlType type;
    private final Lycanthrope sender;
    private boolean response;

    public Howl(HowlType type, Lycanthrope sender, boolean response) {
        this.type = Objects.requireNonNull(type, "Le hurlement ne peut pas être nul");
        this.sender = Objects.requireNonNull(sender, "L'expéditeur de le hurlement ne peut pas être nul");
        if (!this.sender.isEnVie()) {
            throw new IllegalArgumentException("L'expéditeur de le hurlement ne peut pas être mort");
        }
        this.response = response;
    }

    public Howl(HowlType type, Lycanthrope sender) {
        this.type = Objects.requireNonNull(type, "Le hurlement ne peut pas être nul");
        this.sender = Objects.requireNonNull(sender, "L'expéditeur de le hurlement ne peut pas être nul");
        if (!this.sender.isEnVie()) {
            throw new IllegalArgumentException("L'expéditeur de le hurlement ne peut pas être mort");
        }
        response = false;
    }

    public HowlType getType() {
        return type;
    }

    public Lycanthrope getSender() {
        return sender;
    }

    public boolean isResponse() {
        return response;
    }

    public void setResponse(boolean response) {
        this.response = response;
    }
}
