package devs.lair.idenn.ui.project.model;

import devs.lair.idenn.actions.IdeSimpleAction;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.bind.impl.BindExpandPanel;
import devs.lair.idenn.ui.componets.bind.impl.BindLabel;
import devs.lair.idenn.ui.componets.toolbar.IdeComponentToolBar;
import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NetworkModel;
import org.jetbrains.annotations.NotNull;
import org.kordamp.ikonli.coreui.CoreUiFree;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class LayerComponent extends BindExpandPanel {
    private final LayerModel layer;
    private final NetworkComponent networkComponent;

    public LayerComponent(@NotNull NetworkComponent networkComponent, @NotNull LayerModel layer, int index) {
        super(createLabel(layer, index), BeanUI.createFormForBean(layer, true));

        this.layer = layer;
        this.networkComponent = networkComponent;
        getHeaderPanel().add(new LayerToolbar(this));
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

    public LayerModel getLayer() {
        return layer;
    }

    private class LayerToolbar extends IdeComponentToolBar {

        public LayerToolbar(@NotNull JComponent ownerComponent) {
            super(ownerComponent);

            setOrientation(SwingConstants.HORIZONTAL);
            setFloatable(false);

            if (canAddLayer()) {
                add(new IdeSimpleAction("Add layer", IdeIcons.getIcon(CoreUiFree.PLUS)) {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        NetworkModel parent = layer.getParent();

                        if (parent == null) {
                            return;
                        }

                        int currentLayerIndex = layer.getParent().indexOf(layer);
                        DenseLayer newLayer = new DenseLayer();
                        parent.addLayerAt(currentLayerIndex + 1, newLayer);

                        networkComponent.onLayerAdded(newLayer, currentLayerIndex + 1);

                        postEvent(e, "Layer %s was added".formatted(newLayer.toString()));
                    }
                });
            }

            if (canRemoveLayer()) {
                add(new IdeSimpleAction("Remove layer", IdeIcons.getIcon(CoreUiFree.MINUS)) {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        NetworkModel parent = layer.getParent();
                        if (parent == null) {
                            return;
                        }

                        parent.removeLayer(layer);
                        networkComponent.onLayerRemoved(layer);

                        postEvent(e, "Layer %s was removed".formatted(layer.toString()));
                    }
                });
            }
        }

        private boolean canAddLayer() {
            return !(layer instanceof OutputLayer);
        }

        private boolean canRemoveLayer() {
            return (!(layer instanceof InputLayer) && !(layer instanceof OutputLayer));
        }
    }
}