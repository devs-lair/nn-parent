package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class StructureChangedEvent extends BindPropertyChangeEvent {

    public StructureChangedEvent(@NotNull Object source,
                                 @NotNull String propertyName,
                                 @Nullable Object oldValue,
                                 @Nullable Object newValue) {

        super(source, propertyName, oldValue, newValue);
    }
}