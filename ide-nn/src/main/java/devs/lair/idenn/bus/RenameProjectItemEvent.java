package devs.lair.idenn.bus;

import devs.lair.idenn.ui.project.items.ProjectItem;
import org.jetbrains.annotations.NotNull;

public class RenameProjectItemEvent extends ProjectItemEvent {

    public RenameProjectItemEvent(@NotNull ProjectItem<?> projectItem) {
        super("Project item was renamed", projectItem);
    }
}