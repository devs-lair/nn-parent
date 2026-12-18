package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ChildMovedChangeEvent extends StructureChangedEvent{
    public static final String CHILD_MOVED = "childMoved";

    public ChildMovedChangeEvent(@NotNull Object source, @Nullable Object newValue) {
        super(source, CHILD_MOVED, null, newValue);
    }
}