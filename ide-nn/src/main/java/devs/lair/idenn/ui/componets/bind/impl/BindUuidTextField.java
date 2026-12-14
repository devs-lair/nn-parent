package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.componets.bind.BindConversionException;
import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.idenn.ui.componets.bind.Setter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;
import java.util.UUID;

public class BindUuidTextField extends BindTextField<UUID> {

    public BindUuidTextField(@Nullable Method getter,
                             @Nullable Method setter,
                             @NotNull Object object) {
        super(getter, setter, object);
        setColumns(25);
    }

    public BindUuidTextField(@Nullable Getter<UUID> getter,
                             @Nullable Setter<UUID> setter) {
        super(getter, setter);
        setColumns(25);
    }

    @Override
    public @Nullable UUID convertFromString(@Nullable String text) throws BindConversionException {
        throwIfNullNotAllowed(text);

        if (text == null) {
            return null;
        }

        if (text.isBlank()) {
            return null;
        }

        try {
            return UUID.fromString(text);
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
           UUID.fromString(text);
           return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
