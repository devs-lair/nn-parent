package devs.lair.idenn.ui.componets.bind;

import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface Getter<T> {
    @Nullable T get();
}