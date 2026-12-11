package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.beans.PropertyChangeEvent;

public class SyncPropertyChangeEvent extends PropertyChangeEvent {
    public SyncPropertyChangeEvent(@NotNull Object source, @NotNull String propertyName,
                                   @Nullable Object oldValue, @Nullable Object newValue) {
        super(source, propertyName, oldValue, newValue);
    }
}
