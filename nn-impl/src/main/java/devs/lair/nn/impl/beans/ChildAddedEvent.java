package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;

public final class ChildAddedEvent extends StructureChangedEvent {
    public ChildAddedEvent(@NotNull Object source, int index) {
        super(source, index);
    }
}