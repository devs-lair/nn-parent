package devs.lair.idenn.ui.project.model;

import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.bind.impl.BindExpandPanel;
import devs.lair.idenn.ui.componets.bind.impl.BindLabel;
import devs.lair.nn.intefaces.model.LayerModel;
import org.jetbrains.annotations.NotNull;

public class LayerComponent extends BindExpandPanel {

    public LayerComponent(@NotNull LayerModel layer, int index) {
        super(createLabel(layer, index), BeanUI.createFormForBean(layer, true));
    }

    private static @NotNull BindLabel createLabel(@NotNull LayerModel layer, int index) {
        return new BindLabel(() -> "%s (Neuron count = %d)"
                .formatted(fetchLayerName(layer, index), layer.getNeuronsCount()));
    }

    private static String fetchLayerName(@NotNull LayerModel layer, int index) {
        return switch (layer.getType()) {
            case INPUT -> "Input Layer";
            case OUTPUT -> "Output Layer";
            case DENSE -> "Dense Layer #" + index;
        };
    }
}