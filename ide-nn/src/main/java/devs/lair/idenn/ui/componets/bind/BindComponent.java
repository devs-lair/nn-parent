package devs.lair.idenn.ui.componets.bind;

import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import org.jetbrains.annotations.NotNull;

public interface BindComponent {
    void sync(@NotNull BindPropertyChangeEvent event);
}