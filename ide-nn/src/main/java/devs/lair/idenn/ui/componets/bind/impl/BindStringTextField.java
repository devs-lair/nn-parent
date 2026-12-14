package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.componets.bind.BindConversionException;
import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.idenn.ui.componets.bind.Setter;
import org.jetbrains.annotations.Nullable;

//TODO : check all
public class BindStringTextField extends BindTextField<String> {
    private boolean acceptEmpty = true;

    public BindStringTextField(@Nullable Getter<String> getter,
                               @Nullable Setter<String> setter) {
        super(getter, setter);
    }

    public boolean isAcceptEmpty() {
        return acceptEmpty;
    }

    public void setAcceptEmpty(boolean acceptEmpty) {
        this.acceptEmpty = acceptEmpty;
    }

    @Override
    public @Nullable String convertFromString(@Nullable String text) throws BindConversionException {
        throwIfNullNotAllowed(text);
        throwIfEmptyNotAllowed(text);

        return text;
    }

    @Override
    public boolean validateText(@Nullable String text) {
        return true;
    }

    private void throwIfEmptyNotAllowed(@Nullable String text) throws BindConversionException {
        if (!acceptEmpty && (text != null && text.isBlank())) {
            throw new BindConversionException("Can not set empty string");
        }
    }
}
