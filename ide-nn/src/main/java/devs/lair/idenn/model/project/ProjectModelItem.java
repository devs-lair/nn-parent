package devs.lair.idenn.model.project;

import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.impl.model.network.MultiLayerNetwork;
import devs.lair.nn.intefaces.model.NetworkModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.List;

public class ProjectModelItem extends ProjectItem<NetworkModel> {
    private final JLabel label = new JLabel();

    public ProjectModelItem(@NotNull String name, @Nullable NetworkModel content) {
        super(name, ProjectItemType.MODEL, createContentIfNull(name, content));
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
        label.setText(getContent().toString());
        return label;
    }
}
