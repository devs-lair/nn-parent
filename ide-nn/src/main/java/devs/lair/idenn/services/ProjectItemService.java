package devs.lair.idenn.services;

import devs.lair.idenn.ui.project.items.ProjectItem;
import devs.lair.idenn.ui.project.items.ProjectItemType;
import devs.lair.idenn.ui.project.model.ProjectModelItem;
import devs.lair.nn.intefaces.item.NameHolder;
import devs.lair.nn.intefaces.item.UuidHolder;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class ProjectItemService implements IProjectItemsService {
    private static ProjectItemService INSTANCE;

    private ProjectItemService() {
    }

    public static ProjectItemService getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ProjectItemService();
        }
        return INSTANCE;
    }

    @Override
    public @NotNull ProjectItem<?> createProjectItem(@NotNull String name, @NotNull ProjectItemType type) {
        if (type == ProjectItemType.MODEL) {
            return new ProjectModelItem(name, null);
        }

        return new ProjectItem<>(type, new ProjectItemContent(name));
    }

    //Temporary class, before implements other
    private static final class ProjectItemContent implements UuidHolder, NameHolder {
        private final UUID uuid;
        private String name;

        public ProjectItemContent(@NotNull String name) {
            this.name = name;
            this.uuid = UUID.randomUUID();
        }

        @Override
        public @NotNull String getName() {
            return name;
        }

        @Override
        public @NotNull NameHolder setName(@NotNull String s) {
            this.name = s;
            return this;
        }

        @Override
        public @NotNull UUID getUuid() {
            return uuid;
        }
    }
}