package devs.lair.idenn.model.project;

import devs.lair.idenn.bus.RenameProjectItemEvent;
import devs.lair.idenn.model.common.NamedEntity;
import devs.lair.idenn.model.common.UuidIdentity;
import devs.lair.idenn.ui.maincontent.HasTabComponent;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.util.UUID;

public class ProjectItem<T> implements NamedEntity, UuidIdentity, HasTabComponent {
    private final UUID id;
    private final ProjectItemType type;
    private final T content;

    //TEMPORY
    private final JLabel label = new JLabel();

    private String name;
    private boolean hasChanges = false;

    public ProjectItem(@NotNull String name,
                       @NotNull ProjectItemType type,
                       @NotNull T content) {

        this.id = UUID.randomUUID();
        this.name = name;
        this.type = type;
        this.content = content;
    }

    public T getContent() {
        return content;
    }

    @Override
    public @NotNull UUID getId() {
        return id;
    }

    public ProjectItemType getType() {
        return type;
    }

    @Override
    public @NotNull String getName() {
        return name;
    }

    @Override
    public void setName(@NotNull String name) {
        if (!this.name.equals(name)) {
            this.name = name;
            hasChanges = true;

            EventBus.getDefault().post(new RenameProjectItemEvent(this));
        }
    }

    //remove implements
    @Override
    public @NotNull JComponent getComponent() {
        label.setText(name);
        return label;
    }

    @Override
    public @NotNull String getTabTitle() {
        return name;
    }
}
