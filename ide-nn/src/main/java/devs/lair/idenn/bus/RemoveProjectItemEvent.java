package devs.lair.idenn.bus;

import devs.lair.idenn.ui.project.items.ProjectItem;
import org.jetbrains.annotations.NotNull;

public class RemoveProjectItemEvent extends ProjectItemEvent {

    public RemoveProjectItemEvent(@NotNull ProjectItem<?> projectItem) {
        super("Project item (%s) was removed".formatted(projectItem.getName()), projectItem);
    }
}