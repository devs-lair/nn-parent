package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.beans.PropertyChangeEvent;

public class BindPropertyChangeEvent extends PropertyChangeEvent {
    private boolean promoteToParent = false;
    private boolean promoteToChildren = false;

    public BindPropertyChangeEvent(@NotNull Object source, @NotNull String propertyName,
                                   @Nullable Object oldValue, @Nullable Object newValue) {
        super(source, propertyName, oldValue, newValue);
    }

    public boolean isPromoteToParent() {
        return promoteToParent;
    }

    public @NotNull BindPropertyChangeEvent setPromoteToParent(boolean promoteToParent) {
        this.promoteToParent = promoteToParent;
        return this;
    }

    public boolean isPromoteToChildren() {
        return promoteToChildren;
    }

    public @NotNull BindPropertyChangeEvent setPromoteToChildren(boolean promoteToChildren) {
        this.promoteToChildren = promoteToChildren;
        return this;
    }
}
