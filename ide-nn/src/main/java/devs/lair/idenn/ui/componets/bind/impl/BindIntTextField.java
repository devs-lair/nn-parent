package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.componets.bind.BindConversionException;
import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.idenn.ui.componets.bind.Setter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;

public class BindIntTextField extends BindTextField<Integer> {
    private boolean acceptNegative = true;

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

    public boolean isAcceptNegative() {
        return acceptNegative;
    }

    public void setAcceptNegative(boolean acceptNegative) {
        this.acceptNegative = acceptNegative;
    }

    //@Nls
    @Override
    public @Nullable Integer convertFromString(@Nullable String text) throws BindConversionException {
        throwIfNullNotAllowed(text);

        //TODO : can happened?
        if (text == null) {
            if (acceptNull) {
                return null;
            } else {
                throw new BindConversionException("Can not set 'null', no allowed");
            }
        }

        //TODO : or acceptBlank?
        if (text.isBlank()) {
            if (acceptNull) {
                return null;
            } else {
                throw new BindConversionException("Value can be empty");
            }
        }

        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            throw new BindConversionException("Can not parse integer from '%s'".formatted(text));
        }
    }

    @Override
    public boolean validateText(@Nullable String text) {
        if (acceptNegative && "-".equals(text)) {
            if (getText().isEmpty()) {
                return true;
            }

            return canParse(text + getText());
        }

        if (text == null) {
            return false;
        }

        return canParse(text);
    }

    private boolean canParse(@NotNull String text) {
        try {
            Integer.parseInt(text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
