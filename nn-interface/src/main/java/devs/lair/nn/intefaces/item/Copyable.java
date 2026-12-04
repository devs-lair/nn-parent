package devs.lair.nn.intefaces.item;

import org.jetbrains.annotations.NotNull;

public interface Copyable<C extends Copyable<C>> {
    @NotNull C copy();
}
