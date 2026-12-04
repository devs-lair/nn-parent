package devs.lair.idenn.model.project;

import devs.lair.idenn.bus.RenameProjectItemEvent;
import devs.lair.idenn.ui.maincontent.HasTabComponent;
import devs.lair.nn.intefaces.item.NameHolder;
import devs.lair.nn.intefaces.item.UuidHolder;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.UUID;

public class ProjectItem<T extends UuidHolder & NameHolder> implements HasTabComponent {
    private final ProjectItemType type;
    private final T content;

    //TEMPORY
    private final JLabel label = new JLabel();

    private boolean hasChanges = false;

    //TODO : name and type from content, project item just ui wrapper
    public ProjectItem(@NotNull ProjectItemType type,
                       @NotNull T content) {
        this.type = type;
        this.content = content;
    }

    public T getContent() {
        return content;
    }

    public @NotNull UUID getId() {
        return content.getUuid();
    }

    public ProjectItemType getType() {
        return type;
    }

    public @NotNull String getName() {
        return content.getName();
    }

    public void setName(@NotNull String name) {
        if (!content.getName().equals(name)) {
            content.setName(name);
            hasChanges = true;

            EventBus.getDefault().post(new RenameProjectItemEvent(this));
        }
    }

    //remove implements
    @Override
    public @NotNull JComponent getComponent() {
        label.setText(content.getName());
        return label;
    }

    @Override
    public @NotNull String getTabTitle() {
        return content.getName();
    }

    @Override
    public @Nullable Icon getIcon() {
        return type.getIcon();
    }
}
