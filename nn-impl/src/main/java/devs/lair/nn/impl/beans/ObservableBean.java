package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;

import java.beans.PropertyChangeListener;

public interface ObservableBean {
    void addPropertyChangeListener(@NotNull PropertyChangeListener listener);
    void removePropertyChangeListener(@NotNull PropertyChangeListener listener);
}
