package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;

public final class ChildRemovedEvent extends StructureChangedEvent {

    public ChildRemovedEvent(@NotNull Object source, int index) {
        super(source, index);
    }
}
