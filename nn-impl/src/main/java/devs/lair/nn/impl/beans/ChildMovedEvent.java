package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;

public final class ChildMovedEvent extends StructureChangedEvent{

    private final int fromIndex;
    private final int toIndex;

    public ChildMovedEvent(@NotNull Object source, int fromIndex, int toIndex) {
        super(source);

        this.fromIndex = fromIndex;
        this.toIndex = toIndex;
    }

    public int getFromIndex() {
        return fromIndex;
    }

    public int getToIndex() {
        return toIndex;
    }
}