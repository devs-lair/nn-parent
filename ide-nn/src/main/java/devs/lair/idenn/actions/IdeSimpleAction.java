package devs.lair.idenn.actions;

import devs.lair.idenn.bus.ActionPerformedEvent;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.event.ActionEvent;

public abstract class IdeSimpleAction extends AbstractAction {

    protected IdeSimpleAction(@NotNull String name) {
        super(name);
    }

    protected IdeSimpleAction(@NotNull String name, @NotNull Icon icon) {
        super(name, icon);
        putValue(Action.SHORT_DESCRIPTION, name);
    }

    public @NotNull String getName() {
        return getValue(Action.NAME).toString();
    }

    public void setName(@NotNull String name) {
        putValue(Action.NAME, name);
    }

    protected void postEvent(@NotNull ActionEvent e, @Nullable String performedDescription) {
        EventBus.getDefault().post(new ActionPerformedEvent(this, e, performedDescription));
    }
}

