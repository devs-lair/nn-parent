package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.componets.bind.BindConversionException;
import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.idenn.ui.componets.bind.Setter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;

public class BindIntTextField extends BindTextField<Integer> {

    public BindIntTextField(@Nullable Getter<Integer> getter,
                            @Nullable Setter<Integer> setter) {
        super(getter, setter);
        setColumns(10);
    }

    public BindIntTextField(@Nullable Method getter,
                            @Nullable Method setter,
                            @NotNull Object object) {
        super(getter, setter, object);
        setColumns(10);
    }

    @Override
    public @Nullable Integer convertFromString(@Nullable String text) throws BindConversionException {
        throwIfNullNotAllowed(text);

        if (text == null) {
            return null;
        }

        if (text.isBlank()) {
            return null;
        }

        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            throw new BindConversionException("Can not parse integer from '%s'".formatted(text));
        }
    }

    @Override
    public boolean validateText(@Nullable String text) {
        if (text == null) {
            return false;
        }

        try {
            Integer.parseInt(text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
