package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ListChildAddedEvent extends StructureChangedEvent {

    public ListChildAddedEvent(@NotNull Object source,
                               @NotNull String propertyName,
                               @NotNull List<?> listOfElements) {
        super(source, propertyName, null, listOfElements);
    }
}