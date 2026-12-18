package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;

public class ChildSetEvent extends StructureChangedEvent {

    public ChildSetEvent(@NotNull Object source,
                         @NotNull String propertyName,
                         @NotNull Object newElement,
                         @NotNull Object oldElement) {
        super(source, propertyName, oldElement, newElement);
    }
}