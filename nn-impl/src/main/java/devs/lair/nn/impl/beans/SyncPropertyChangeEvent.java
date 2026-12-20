package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;

//For full sync, not used yet
public class SyncPropertyChangeEvent extends BindPropertyChangeEvent {
    public SyncPropertyChangeEvent(@NotNull Object source) {
        super(source, "", null, null);
    }
}
