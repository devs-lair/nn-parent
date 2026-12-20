package devs.lair.idenn.ui.componets.bind;

import devs.lair.nn.impl.beans.*;
import org.jetbrains.annotations.NotNull;

public interface BindStructureChangeListener {
    default void onChildListAdded(@NotNull ChildListAddedEvent event) {
        //for implements in extend
    }

    default void onChildSet(@NotNull ChildSetEvent event) {
        //for implements in extend
    }

    default void onChildMoved(@NotNull ChildMovedEvent event) {
        //for implements in extend
    }

    default void onChildRemoved(@NotNull ChildRemovedEvent event) {
        //for implements in extend
    }

    default void onChildAdded(@NotNull ChildAddedEvent event) {
        //for implements in extend
    }
}
