package devs.lair.idenn.ui.project.model;

import devs.lair.idenn.actions.IdeSimpleAction;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.bind.impl.BindExpandPanel;
import devs.lair.idenn.ui.componets.bind.impl.BindLabel;
import devs.lair.idenn.ui.componets.bind.impl.BindPanel;
import devs.lair.idenn.ui.componets.toolbar.IdeComponentToolBar;
import devs.lair.idenn.ui.dialogs.DtoDialog;
import devs.lair.idenn.ui.project.model.dto.AddLayerDto;
import devs.lair.idenn.utils.GridBagHelper;
import devs.lair.nn.impl.beans.*;
import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.impl.model.network.MultiLayerNetwork;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NetworkModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.jetbrains.annotations.NotNull;
import org.kordamp.ikonli.coreui.CoreUiFree;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.Objects;

public class LayerComponent extends BindExpandPanel {
    private final NetworkModel network;
    private final LayerModel layer;
    private final LayerToolbar layerToolbar;
    private final BindPanel neuronPanel;

    public LayerComponent(@NotNull LayerModel layer) {
        super(createLabel(layer), BeanUI.createFormForBean(layer, false));
        toggleExpansion();

        this.network = Objects.requireNonNull(layer.getParent(),
                "Layer without parent");
        this.layer = layer;
        this.layerToolbar = new LayerToolbar(this);
        this.neuronPanel = new BindPanel(new GridBagLayout());

        if (layer instanceof ObservableBean observableBean) {
            addBean(observableBean);
        }

        getHeaderPanel().add(layerToolbar);
        getContentPanel().setBorder(BorderFactory.createEmptyBorder(IdeSizes.SMALL_IDENT,
                IdeSizes.SMALL_IDENT, 0, 0));
        getContentPanel().add(neuronPanel);
        addNeurons();
    }

    private void addNeurons() {
        GridBagConstraints formConstrains = GridBagHelper.createFormConstrains();
        for (NeuronModel neuron : layer.getNeurons()) {
            NeuronComponent neuronComponent = new NeuronComponent(layer, neuron);
            neuronPanel.add(neuronComponent, formConstrains);
            
            //after add need toggle update toolbar, because transparent neurons
            //do not have index in parent
            neuronComponent.updateToolbar();

            formConstrains.gridy++;
        }
    }

    private static @NotNull BindLabel createLabel(@NotNull LayerModel layer) {
        BindLabel bindLabel = new BindLabel(() -> "%s (Neuron count = %d)"
                .formatted(fetchLayerName(layer), layer.getNeuronsCount()));
        bindLabel.setName(LayerModel.FieldsName.NEURONS_COUNT);
        bindLabel.addSyncFields(NetworkModel.FieldNames.LAYERS_COUNT);
        bindLabel.addSyncFields(NetworkModel.FieldNames.LAYERS_ORDER);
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
        NetworkModel parent = Objects.requireNonNull(layer.getParent(),
                "Layer without parent");
        return parent.indexOf(layer);
    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        super.sync(event);

        if (event instanceof StructureChangedEvent) {
            layerToolbar.update();
        }
    }

    @Override
    public void onChildListAdded(@NotNull ChildListAddedEvent event) {
        int index = event.getIndex();
        List<?> addedChildren = event.getAddedChildren();

        GridBagConstraints bagConstrains = GridBagHelper.createFormConstrains();
        bagConstrains.gridy = index;
        int added = 0;
        for (Object addedChild : addedChildren) {
            if (addedChild instanceof NeuronModel neuron) {
                NeuronComponent neuronComponent = new NeuronComponent(layer, neuron);
                neuronPanel.add(neuronComponent, bagConstrains, index);
                added++;
                index++;
                bagConstrains.gridy++;
            }
        }

        GridBagLayout layout = (GridBagLayout) neuronPanel.getLayout();
        for (int i = index; i < neuronPanel.getComponentCount(); i++) {
            Component componentAt = neuronPanel.getComponent(i);
            GridBagConstraints constraints = layout.getConstraints(componentAt);
            constraints.gridy = constraints.gridy + added;
            layout.setConstraints(componentAt, constraints);
        }
    }

    @Override
    public void onChildRemoved(@NotNull ChildRemovedEvent childRemovedEvent) {
        int index = childRemovedEvent.getIndex();
        neuronPanel.remove(index);
        GridBagLayout layout = (GridBagLayout) neuronPanel.getLayout();

        for (int i = index; i < neuronPanel.getComponentCount() - 1; i++) {
            Component componentAt = neuronPanel.getComponent(i);
            GridBagConstraints constraints = layout.getConstraints(componentAt);
            constraints.gridy--;
            layout.setConstraints(componentAt, constraints);
        }
    }

    @Override
    public void onChildMoved(@NotNull ChildMovedEvent childMovedEvent) {
        int fromIndex = childMovedEvent.getFromIndex();
        int toIndex = childMovedEvent.getToIndex();

        if (fromIndex < toIndex) {
            moveLayerDown(fromIndex, toIndex);
        } else {
            moveLayerUp(fromIndex, toIndex);
        }
    }

    //TODO : can be combine to one method and move more then 1 position (DnD implements)
    public void moveLayerUp(int fromIndex, int toIndex) {
        GridBagLayout layout = (GridBagLayout) neuronPanel.getLayout();

        Component component = neuronPanel.getComponent(fromIndex);
        GridBagConstraints targetConstrains = layout.getConstraints(component);
        targetConstrains.gridy--;

        Component before = neuronPanel.getComponent(fromIndex - 1);
        GridBagConstraints beforeConstrains = layout.getConstraints(before);
        beforeConstrains.gridy++;

        neuronPanel.remove(component);
        neuronPanel.remove(before);

        neuronPanel.add(component, targetConstrains, fromIndex - 1);
        neuronPanel.add(before, beforeConstrains, fromIndex);
    }

    public void moveLayerDown(int fromIndex, int toIndex) {
        GridBagLayout layout = (GridBagLayout) neuronPanel.getLayout();

        Component component = neuronPanel.getComponent(fromIndex);
        GridBagConstraints targetConstrains = layout.getConstraints(component);
        targetConstrains.gridy++;

        Component after = neuronPanel.getComponent(fromIndex + 1);
        GridBagConstraints afterConstrains = layout.getConstraints(after);
        afterConstrains.gridy--;

        neuronPanel.remove(component);
        neuronPanel.remove(after);

        neuronPanel.add(after, afterConstrains, fromIndex);
        neuronPanel.add(component, targetConstrains, fromIndex + 1);
    }

    private class LayerToolbar extends IdeComponentToolBar {
        public LayerToolbar(@NotNull JComponent ownerComponent) {
            super(ownerComponent);

            setOrientation(SwingConstants.HORIZONTAL);
            setFloatable(false);

            add(new IdeSimpleAction("Add layer", IdeIcons.getIcon(CoreUiFree.PLUS)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    DtoDialog<AddLayerDto> createNewLayerDialog =
                            new DtoDialog<>("Create New Layer", new AddLayerDto());
                    createNewLayerDialog.setVisible(true);

                    if (createNewLayerDialog.isCanceled()) {
                        return;
                    }

                    int currentLayerIndex = network.indexOf(layer);
                    LayerModel newLayer = createNewLayerDialog.getResult().createLayer();
                    network.addLayerAt(currentLayerIndex + 1, newLayer);

                    postEvent(e, "Layer %s was added".formatted(newLayer.toString()));
                }
            });

            add(new IdeSimpleAction("Remove layer", IdeIcons.getIcon(CoreUiFree.MINUS)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    network.removeLayer(layer);
                    postEvent(e, "Layer %s was removed".formatted(layer.toString()));
                }
            });

            add(new IdeSimpleAction("Move Up", IdeIcons.getIcon(CoreUiFree.DATA_TRANSFER_UP)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (network instanceof MultiLayerNetwork multiLayerNetwork) {
                        multiLayerNetwork.moveLayerUp(layer);
                    }

                    postEvent(e, "Layer %s was moved".formatted(layer.toString()));
                }
            });

            add(new IdeSimpleAction("Move Down", IdeIcons.getIcon(CoreUiFree.DATA_TRANSFER_DOWN)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (network instanceof MultiLayerNetwork multiLayerNetwork) {
                        multiLayerNetwork.moveLayerDown(layer);
                    }

                    postEvent(e, "Layer %s was moved".formatted(layer.toString()));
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
            return network instanceof MultiLayerNetwork && canRemoveLayer();
        }

        private boolean canAddLayer() {
            return !(layer instanceof OutputLayer);
        }

        private boolean canRemoveLayer() {
            //return (!(layer instanceof InputLayer) && !(layer instanceof OutputLayer));
            return (!(layer instanceof InputLayer));
        }
    }
}