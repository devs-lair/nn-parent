package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.componets.bind.BindComponent;
import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

public class BindLabel extends JLabel implements BindComponent {

    private final Getter<String> getter;

    public BindLabel(@Nullable Getter<String> getter) {
        this.getter = getter;

        if (getter != null) {
            setText(getter.get());
        }
    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        if (getter == null) {
            return;
        }

        if (!event.getPropertyName().equals(getName())) {
            return;
        }

        setText(getter.get());
    }
}