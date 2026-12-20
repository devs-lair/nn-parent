package devs.lair.idenn.ui.componets.bind;

import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import org.jetbrains.annotations.NotNull;

import java.beans.PropertyChangeListener;

public interface BindContainer extends PropertyChangeListener, BindStructureChangeListener {
    void sync(@NotNull BindPropertyChangeEvent event);
}