package devs.lair.nn.impl.model.intefaces;

import org.jetbrains.annotations.NotNull;

import java.beans.PropertyChangeListener;

public interface ObservableBean {
    void addPropertyChangeListener(@NotNull PropertyChangeListener listener);
    void removePropertyChangeListener(@NotNull PropertyChangeListener listener);
}
