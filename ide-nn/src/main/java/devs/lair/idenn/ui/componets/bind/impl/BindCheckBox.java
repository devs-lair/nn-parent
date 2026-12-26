package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.componets.bind.BindComponent;
import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.idenn.ui.componets.bind.Setter;
import devs.lair.idenn.utils.ReflectionHelper;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.lang.reflect.Method;

public class BindCheckBox extends JCheckBox implements BindComponent {

    private final Getter<Boolean> getter;
    private final Setter<Boolean> setter;
    private Object bean;

    public BindCheckBox(@Nullable Method getter, @Nullable Method setter, @NotNull Object bean) {
        this(getter == null ? null : () -> ReflectionHelper.wrapToSilent(bean, getter),
                setter == null ? null : (e) -> ReflectionHelper.wrapToSilent(bean, setter, e));

        this.bean = bean;
    }

    public BindCheckBox(@Nullable Getter<Boolean> getter, @Nullable Setter<Boolean> setter) {
        this.getter = getter;
        this.setter = setter;

        if (this.getter != null) {
            setSelected(Boolean.TRUE.equals(this.getter.get()));
        }

        if (setter != null) {
            addActionListener((e) -> setter.set(isSelected()));
        }
    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        if (getter != null && event.getSyncFields().contains(getName())) {
            setSelected(Boolean.TRUE.equals(getter.get()));
        }
    }
}
