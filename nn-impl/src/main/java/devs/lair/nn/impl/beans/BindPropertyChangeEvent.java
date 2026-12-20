package devs.lair.nn.impl.beans;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.beans.PropertyChangeEvent;
import java.util.ArrayList;
import java.util.List;

public class BindPropertyChangeEvent extends PropertyChangeEvent {
    private boolean promoteToParent = false;
    private boolean promoteToChildren = true;
    private List<String> syncFields;

    public BindPropertyChangeEvent(@NotNull Object source, @Nullable String fieldName,
                                   @Nullable Object oldValue, @Nullable Object newValue) {
        super(source, fieldName, oldValue, newValue);

        if (fieldName != null) {
            addDependField(fieldName);
        }
    }

    public BindPropertyChangeEvent addDependField(@NotNull String fieldName) {
        if (syncFields == null) {
            syncFields = new ArrayList<>();
        }

        syncFields.add(fieldName);
        return this;
    }

    public @NotNull List<String> getSyncFields() {
        return syncFields;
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
