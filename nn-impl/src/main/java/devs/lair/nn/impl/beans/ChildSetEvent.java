package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ChildSetEvent extends StructureChangedEvent {
    private final Object replacedElement;

    public ChildSetEvent(@NotNull Object source, int index, @Nullable Object replacedElement) {
        super(source, index);
        this.replacedElement = replacedElement;
    }

    public Object getReplacedElement() {
        return replacedElement;
    }
}