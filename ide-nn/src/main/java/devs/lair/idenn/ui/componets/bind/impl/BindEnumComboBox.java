package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.idenn.ui.componets.bind.Setter;
import devs.lair.idenn.utils.ReflectionHelper;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;

public class BindEnumComboBox<T extends Enum<T>> extends BindComboBox<T> {
    private final Object bean;

    @SuppressWarnings("unchecked")
    public BindEnumComboBox(@Nullable Method getter, @Nullable Method setter, @NotNull Object bean) {
        super(getter == null ? null : () -> ReflectionHelper.wrapToSilent(bean, getter),
                setter == null ? null : e -> ReflectionHelper.wrapToSilent(bean, setter, e),
                () -> getter == null ? null : ((Class<T>) getter.getReturnType()).getEnumConstants());

        this.bean = bean;
    }

    public BindEnumComboBox(@Nullable Getter<T> getter,
                            @Nullable Setter<T> setter,
                            @NotNull Class<T> enumClass) {

        super(getter, setter, enumClass::getEnumConstants);

        this.bean = null;
    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        //protect of self update???
        if (event.getSource() == bean) {
            return;
        }

        super.sync(event);
    }
}

