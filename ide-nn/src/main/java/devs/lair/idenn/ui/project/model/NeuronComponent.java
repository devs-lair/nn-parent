package devs.lair.idenn.ui.project.model;

import devs.lair.idenn.actions.IdeSimpleAction;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.bind.impl.BindExpandPanel;
import devs.lair.idenn.ui.componets.bind.impl.BindLabel;
import devs.lair.idenn.ui.componets.toolbar.IdeComponentToolBar;
import devs.lair.idenn.utils.IdeStringUtils;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import devs.lair.nn.impl.beans.StructureChangedEvent;
import devs.lair.nn.impl.model.neurons.TransparentNeuron;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NetworkModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.kordamp.ikonli.coreui.CoreUiFree;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.util.Objects;

public class NeuronComponent extends BindExpandPanel {
    private final NetworkModel network;
    private final LayerModel layer;
    private final NeuronModel neuron;
    private final NeuronToolbar neuronToolbar;

    public NeuronComponent(@NotNull LayerModel layer, @NotNull NeuronModel neuron) {
        super(createLabel(neuron), BeanUI.createFormForBean(neuron, false));
        toggleExpansion();

        this.neuron = neuron;
        this.layer = layer;
        this.network = Objects.requireNonNull(layer.getParent(), "Layer without parent");
        this.neuronToolbar = new NeuronToolbar(this);

        getHeaderPanel().add(neuronToolbar);
        getContentPanel().setBorder(BorderFactory.createEmptyBorder(IdeSizes.SMALL_IDENT,
                IdeSizes.SMALL_IDENT, 0, 0));
    }

    private static @NotNull BindLabel createLabel(@NotNull NeuronModel neuron) {
        BindLabel bindLabel = new BindLabel(() -> fetchNeuronName(neuron));
        bindLabel.setName(LayerModel.FieldsName.NEURONS_ORDER);
        return bindLabel;
    }

    private static String fetchNeuronName(@NotNull NeuronModel neuron) {
        String typeLabel = neuron.getType().toString().toLowerCase();
        String capitalize = IdeStringUtils.capitalize(typeLabel);

        if (neuron instanceof TransparentNeuron) {
            return capitalize + " neuron";
        } else {
            return capitalize + " neuron #" + fetchNeuronIndex(neuron);
        }
    }

    private static int fetchNeuronIndex(@NotNull NeuronModel neuron) {
        LayerModel parent = Objects.requireNonNull(neuron.getParent(), "Neuron without parent");
        return parent.indexOf(neuron) + 1;
    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        super.sync(event);

        if (event instanceof StructureChangedEvent) {
            neuronToolbar.update();
        }
    }

    private class NeuronToolbar extends IdeComponentToolBar {

        public NeuronToolbar(@Nullable JComponent ownerComponent) {
            super(ownerComponent);

            setOrientation(SwingConstants.HORIZONTAL);
            setFloatable(false);

            add(new IdeSimpleAction("Add neuron(s)", IdeIcons.getIcon(CoreUiFree.PLUS)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    CreateNewLayerDialog createNewLayerDialog = new CreateNewLayerDialog();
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
        }

        public void update() {
//            getComponent(0).setVisible(canAddLayer());
//            getComponent(1).setVisible(canRemoveLayer());
//            getComponent(2).setVisible(canMoveUp());
//            getComponent(3).setVisible(canMoveDown());
        }
    }
}