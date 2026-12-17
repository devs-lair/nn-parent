package devs.lair.idenn.bus;

import devs.lair.idenn.ui.project.items.ProjectItem;
import org.jetbrains.annotations.NotNull;

public class ProjectItemEvent extends AppEvent {
    private final ProjectItem<?> projectItem;

    public ProjectItemEvent(@NotNull String name, @NotNull ProjectItem<?> projectItem) {
        super(name);
        this.projectItem = projectItem;
    }

    public ProjectItem<?> getProjectItem() {
        return projectItem;
    }
}
