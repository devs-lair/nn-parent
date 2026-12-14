package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.idenn.ui.componets.bind.Setter;
import devs.lair.idenn.utils.ReflectionHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;

public class BindEnumComboBox<T extends Enum<T>> extends BindComboBox<T> {

    //TODO : can save enumHolder and observe?

    @SuppressWarnings("unchecked")
    public BindEnumComboBox(@Nullable Method getter, @Nullable Method setter, @NotNull Object enumHodler) {
        super(getter == null ? null : () -> ReflectionHelper.wrapToSilent(enumHodler, getter),
                setter == null ? null : e -> ReflectionHelper.wrapToSilent(enumHodler, setter, e),
                () -> getter == null ? null : ((Class<T>) getter.getReturnType()).getEnumConstants());
    }

    public BindEnumComboBox(@Nullable Getter<T> getter,
                            @Nullable Setter<T> setter,
                            @NotNull Class<T> enumClass) {

        super(getter, setter, enumClass::getEnumConstants);
    }
}
