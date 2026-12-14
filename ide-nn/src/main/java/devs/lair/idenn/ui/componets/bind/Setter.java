package devs.lair.idenn.ui.componets.bind;

import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface Setter<T> {
    void set(@Nullable T t);
}
