package devs.lair.idenn.ui.componets.validate;

import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface ValueValidator<T> {
    @Nullable String validate(T e);
}