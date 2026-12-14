package devs.lair.idenn.ui.componets.bind;

import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface ElementsArrayHolder<T> {
    @NotNull T[] getElements();
}