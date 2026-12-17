package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ChildRemovedEvent extends StructureChangedEvent {

    private final int removedAtIndex;

    public ChildRemovedEvent(@NotNull Object source,
                             @NotNull String propertyName,
                             @Nullable Object removed,
                             int index) {
        super(source, propertyName, null, removed);
        this.removedAtIndex = index;
    }

    public int getRemovedAtIndex() {
        return removedAtIndex;
    }
}
