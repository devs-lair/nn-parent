package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class ChildListAddedEvent extends StructureChangedEvent {
    @NotNull
    private final List<?> added;

    public ChildListAddedEvent(@NotNull Object source,
                               int index,
                               @NotNull List<?> addedChildren) {
        super(source, index);
        this.added = addedChildren;
    }

    public @NotNull List<?> getAddedChildren() {
        return added;
    }
}