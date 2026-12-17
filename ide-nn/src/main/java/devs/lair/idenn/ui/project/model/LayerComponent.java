package devs.lair.idenn.ui.project.model;

import devs.lair.idenn.actions.IdeSimpleAction;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.bind.impl.BindExpandPanel;
import devs.lair.idenn.ui.componets.bind.impl.BindLabel;
import devs.lair.idenn.ui.componets.toolbar.IdeComponentToolBar;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import devs.lair.nn.impl.beans.StructureChangedEvent;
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
    private final LayerToolbar toolbar;

    public LayerComponent(@NotNull NetworkComponent networkComponent, @NotNull LayerModel layer) {
        super(createLabel(layer), BeanUI.createFormForBean(layer, true));

        this.layer = layer;
        this.networkComponent = networkComponent;
        this.toolbar = new LayerToolbar(this);
        getHeaderPanel().add(toolbar);
        getContentPanel().setBorder(BorderFactory.createEmptyBorder(0, IdeSizes.SMALL_IDENT, 0, 0));
    }

    private static @NotNull BindLabel createLabel(@NotNull LayerModel layer) {
        BindLabel bindLabel = new BindLabel(() -> "%s (Neuron count = %d)"
                .formatted(fetchLayerName(layer), layer.getNeuronsCount()));
        bindLabel.setName(LayerModel.NEURON_COUNT_FIELD);
        bindLabel.addSyncProperty(NetworkModel.LAYERS_COUNT_FIELD);
        return bindLabel;
    }

    private static String fetchLayerName(@NotNull LayerModel layer) {
        return switch (layer.getType()) {
            case INPUT -> "Input Layer";
            case OUTPUT -> "Output Layer";
            case DENSE -> "Dense Layer #" + fetchLayerIndex(layer);
        };
    }

    private static int fetchLayerIndex(@NotNull LayerModel layer) {
        NetworkModel parent = layer.getParent();
        if (parent == null) {
            return -1;
        }

        return parent.indexOf(layer);
    }

    public LayerModel getLayer() {
        return layer;
    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        super.sync(event);

        if (event instanceof StructureChangedEvent) {
            toolbar.update();
        }
    }

    private class LayerToolbar extends IdeComponentToolBar {
        public LayerToolbar(@NotNull JComponent ownerComponent) {
            super(ownerComponent);

            setOrientation(SwingConstants.HORIZONTAL);
            setFloatable(false);


            add(new IdeSimpleAction("Add layer", IdeIcons.getIcon(CoreUiFree.PLUS)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    NetworkModel parent = layer.getParent();

                    if (parent == null) {
                        return;
                    }

                    int currentLayerIndex = layer.getParent().indexOf(layer);
                    DenseLayer newLayer = new DenseLayer(5);
                    parent.addLayerAt(currentLayerIndex + 1, newLayer);

                    networkComponent.onLayerAdded(newLayer, currentLayerIndex + 1);

                    postEvent(e, "Layer %s was added".formatted(newLayer.toString()));
                }
            });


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


            add(new IdeSimpleAction("Move Up", IdeIcons.getIcon(CoreUiFree.DATA_TRANSFER_UP)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    NetworkModel parent = layer.getParent();
                    if (parent == null) {
                        return;
                    }
                }
            });

            add(new IdeSimpleAction("Move Down", IdeIcons.getIcon(CoreUiFree.DATA_TRANSFER_DOWN)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    NetworkModel parent = layer.getParent();
                    if (parent == null) {
                        return;
                    }
                }
            });

            update();
        }

        public void update() {
            getComponent(0).setVisible(canAddLayer());
            getComponent(1).setVisible(canRemoveLayer());
            getComponent(2).setVisible(canMoveUp());
            getComponent(3).setVisible(canMoveDown());
        }

        private boolean canMoveUp() {
            if (!canMove()) {
                return false;
            }

            if (layer.getParent() == null) {
                return false;
            }

            return layer.getParent().indexOf(layer) > 1 && !(layer instanceof OutputLayer);
        }

        private boolean canMoveDown() {
            if (!canMove()) {
                return false;
            }

            NetworkModel parent = layer.getParent();
            if (parent == null) {
                return false;
            }

            int indexOf = parent.indexOf(layer);
            int layersCount = parent.getLayersCount();
            return layersCount - indexOf > 2;
        }

        private boolean canMove() {
            return canRemoveLayer();
        }

        private boolean canAddLayer() {
            return !(layer instanceof OutputLayer);
        }

        private boolean canRemoveLayer() {
            return (!(layer instanceof InputLayer) && !(layer instanceof OutputLayer));
        }
    }
}