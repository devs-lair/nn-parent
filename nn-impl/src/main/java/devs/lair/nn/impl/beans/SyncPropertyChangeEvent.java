package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SyncPropertyChangeEvent extends BindPropertyChangeEvent {
    public SyncPropertyChangeEvent(@NotNull Object source, @NotNull String propertyName,
                                   @Nullable Object oldValue, @Nullable Object newValue) {
        super(source, propertyName, oldValue, newValue);
    }
}
