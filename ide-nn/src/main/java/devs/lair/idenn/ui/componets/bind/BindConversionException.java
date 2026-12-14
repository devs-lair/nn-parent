package devs.lair.idenn.ui.componets.bind;

import org.jetbrains.annotations.NotNull;

public class BindConversionException extends Exception {
    public BindConversionException(@NotNull String message) {
        super(message);
    }

    public BindConversionException(@NotNull String message, @NotNull Throwable cause) {
        super(message, cause);
    }
}