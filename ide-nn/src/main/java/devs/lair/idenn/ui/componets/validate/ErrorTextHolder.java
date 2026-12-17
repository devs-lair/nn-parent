package devs.lair.idenn.ui.componets.validate;

import org.jetbrains.annotations.Nullable;

public interface ErrorTextHolder {
    String ERROR_TEXT = "errorText";

    @Nullable String getErrorText();
}