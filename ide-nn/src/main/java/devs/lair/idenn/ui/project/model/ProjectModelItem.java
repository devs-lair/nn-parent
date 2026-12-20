package devs.lair.idenn.ui.project.model;

import devs.lair.idenn.ui.project.items.ProjectItem;
import devs.lair.idenn.ui.project.items.ProjectItemType;
import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.impl.model.network.MultiLayerNetwork;
import devs.lair.nn.intefaces.item.Copyable;
import devs.lair.nn.intefaces.model.NetworkModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.List;

public class ProjectModelItem extends ProjectItem<NetworkModel> implements Copyable<ProjectModelItem> {
    private JComponent contentComponent;

    public ProjectModelItem(@NotNull String name, @Nullable NetworkModel content) {
        super(ProjectItemType.MODEL, createContentIfNull(name, content));
    }

    private static @NotNull NetworkModel createContentIfNull(@NotNull String name, @Nullable NetworkModel content) {
        if (content == null) {
            content = new MultiLayerNetwork()
                    .setName(name)
                    .addLayers(
                            List.of(new InputLayer(3),
                                    new DenseLayer(3),
                                    new OutputLayer(3)));
        }

        return content;
    }

    @Override
    public @NotNull JComponent getComponent() {
        if (contentComponent == null) {
            contentComponent = new NetworkComponent(this, getContent()).getScrollPane();
        }
        return contentComponent;
    }

    @Override
    public @NotNull ProjectModelItem copy() throws IllegalStateException {
        if (getContent() instanceof Copyable<?> copyable) {
            Copyable<?> contentCopy = copyable.copy();
            if (contentCopy instanceof NetworkModel copyModel) {
                return new ProjectModelItem(this.getName(), copyModel);
            }
        }

        throw new IllegalStateException("Can not copy content");
    }
}
