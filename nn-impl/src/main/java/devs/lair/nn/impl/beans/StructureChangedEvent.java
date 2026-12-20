package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;

public sealed class StructureChangedEvent extends BindPropertyChangeEvent permits
        ChildAddedEvent, ChildListAddedEvent, ChildMovedEvent, ChildRemovedEvent, ChildSetEvent {

    private final int index;

    public StructureChangedEvent(@NotNull Object source, int index) {
        super(source, null, null, null);
        this.index = index;
    }

    public StructureChangedEvent(@NotNull Object source) {
        super(source, null, null, null);
        this.index = -1;
    }

    public int getIndex() {
        return index;
    }
}