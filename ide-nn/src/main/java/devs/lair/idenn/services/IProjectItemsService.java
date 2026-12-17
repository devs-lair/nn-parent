package devs.lair.idenn.services;

import devs.lair.idenn.ui.project.items.ProjectItem;
import devs.lair.idenn.ui.project.items.ProjectItemType;
import org.jetbrains.annotations.NotNull;

public interface IProjectItemsService {
    @NotNull ProjectItem<?> createProjectItem(@NotNull String name, @NotNull ProjectItemType type);
}