package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;

public class ChildAddedEvent extends StructureChangedEvent {

    public ChildAddedEvent(@NotNull Object source,
                           @NotNull String propertyName,
                           @NotNull Object addedElement) {
        super(source, propertyName, null, addedElement);
    }
}