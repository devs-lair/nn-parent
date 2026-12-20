package devs.lair.nn.intefaces.item;

import org.jetbrains.annotations.NotNull;

public interface NameHolder extends ModelItem {

    @NotNull String getName();
    @NotNull NameHolder setName(@NotNull String name);

    interface FieldNames {
        String NAME = "name";
    }
}
