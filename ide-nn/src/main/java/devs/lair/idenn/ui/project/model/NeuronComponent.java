package devs.lair.idenn.ui.project.model;

import devs.lair.idenn.actions.IdeSimpleAction;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.bind.impl.BindExpandPanel;
import devs.lair.idenn.ui.componets.bind.impl.BindLabel;
import devs.lair.idenn.ui.componets.toolbar.IdeComponentToolBar;
import devs.lair.idenn.ui.dialogs.DtoDialog;
import devs.lair.idenn.ui.project.model.dto.AddInputNeuronsDto;
import devs.lair.idenn.ui.project.model.dto.AddNeuronsDto;
import devs.lair.idenn.utils.IdeStringUtils;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import devs.lair.nn.impl.beans.StructureChangedEvent;
import devs.lair.nn.impl.factory.NeuronFactory;
import devs.lair.nn.impl.model.layers.BasicLayer;
import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.impl.model.neurons.TransparentNeuron;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NetworkModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import devs.lair.nn.intefaces.model.NeuronParametersHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.kordamp.ikonli.coreui.CoreUiFree;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NeuronComponent extends BindExpandPanel {
    private final NetworkModel network;
    private final LayerModel layer;
    private final NeuronModel neuron;
    private final NeuronToolbar neuronToolbar;

    public NeuronComponent(@NotNull LayerModel layer, @NotNull NeuronModel neuron) {
        super(createLabel(layer, neuron), BeanUI.createFormForBean(neuron, false));
        toggleExpansion();

        this.neuron = neuron;
        this.layer = layer;
        this.network = Objects.requireNonNull(layer.getParent(), "Layer without parent");
        this.neuronToolbar = new NeuronToolbar(this);

        getHeaderPanel().add(neuronToolbar);
        getContentPanel().setBorder(BorderFactory.createEmptyBorder(IdeSizes.SMALL_IDENT,
                IdeSizes.SMALL_IDENT, 0, 0));
    }

    private static @NotNull BindLabel createLabel(@NotNull LayerModel layer, @NotNull NeuronModel neuron) {
        BindLabel bindLabel = new BindLabel(() -> fetchNeuronName(layer, neuron));
        bindLabel.setName(LayerModel.FieldsName.NEURONS_COUNT);
        bindLabel.setName(LayerModel.FieldsName.NEURONS_ORDER);
        return bindLabel;
    }

    private static String fetchNeuronName(@NotNull LayerModel layer, @NotNull NeuronModel neuron) {
        String typeLabel = neuron.getType().toString().toLowerCase();
        String capitalize = IdeStringUtils.capitalize(typeLabel);
        if (neuron instanceof TransparentNeuron) {
            return capitalize + " neuron #";
        } else {
            return capitalize + " neuron #" + (layer.indexOf(neuron) + 1);
        }

    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        super.sync(event);

        if (event instanceof StructureChangedEvent) {
            neuronToolbar.update();
        }
    }

    public void updateToolbar() {
        neuronToolbar.update();
    }

    private class NeuronToolbar extends IdeComponentToolBar {

        public NeuronToolbar(@Nullable JComponent ownerComponent) {
            super(ownerComponent);

            setOrientation(SwingConstants.HORIZONTAL);
            setFloatable(false);

            add(new IdeSimpleAction("Add neuron(s)", IdeIcons.getIcon(CoreUiFree.PLUS)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (layer instanceof InputLayer inputLayer) {
                        DtoDialog<AddInputNeuronsDto> dtoDialog =
                                new DtoDialog<>("Add New Neurons", new AddInputNeuronsDto());
                        dtoDialog.setVisible(true);

                        if (dtoDialog.isCanceled()) {
                            return;
                        }

                        int currentNeuronIndex = layer.indexOf(neuron);
                        AddInputNeuronsDto dto = dtoDialog.getResult();
                        inputLayer.addNeuronsAt(currentNeuronIndex, dto.getNeuronCount());

                        postEvent(e, "%d neurons was added".formatted(dto.getNeuronCount()));
                    }

                    if (layer instanceof BasicLayer basicLayer) {
                        DtoDialog<AddNeuronsDto> dtoDialog = new DtoDialog<>("Add New Neurons", new AddNeuronsDto());
                        dtoDialog.setVisible(true);

                        if (dtoDialog.isCanceled()) {
                            return;
                        }

                        int currentNeuronIndex = neuron instanceof TransparentNeuron ?
                                getIndexByComponent() : layer.indexOf(neuron);

                        AddNeuronsDto dto = dtoDialog.getResult();
                        List<NeuronModel> neuronList = new ArrayList<>();
                        for (int i = 0; i < dto.getNeuronCount(); i++) {
                            NeuronModel newNeuron = NeuronFactory.createNeuron(dto.getNeuronType());
                            if (newNeuron instanceof NeuronParametersHolder holder) {
                                holder.getNeuronParameters().merge(dto.getNeuronParameters());
                            }

                            neuronList.add(newNeuron);
                        }

                        basicLayer.addNeuronsAt(currentNeuronIndex + 1, neuronList);
                        postEvent(e, "%d neurons was added".formatted(dto.getNeuronCount()));
                    }
                }
            });

            add(new IdeSimpleAction("Remove neuron", IdeIcons.getIcon(CoreUiFree.MINUS)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int indexByComponent = getIndexByComponent();
                    layer.removeNeuronAt(indexByComponent);
                    postEvent(e, "Neuron with index %d of '%s' was removed"
                            .formatted(indexByComponent, layer.toString()));
                }
            });

            add(new IdeSimpleAction("Move Up", IdeIcons.getIcon(CoreUiFree.DATA_TRANSFER_UP)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (layer instanceof BasicLayer basicLayer) {
                        basicLayer.moveNeuronUp(getIndexByComponent());
                    }

                    postEvent(e, "Neuron %s was moved".formatted(neuron.toString()));
                }
            });

            add(new IdeSimpleAction("Move Down", IdeIcons.getIcon(CoreUiFree.DATA_TRANSFER_DOWN)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (layer instanceof BasicLayer basicLayer) {
                        basicLayer.moveNeuronDown(getIndexByComponent());
                    }

                    postEvent(e, "Neuron %s was moved".formatted(neuron.toString()));
                }
            });
        }

        private int getIndexByComponent() {
            Container parent = NeuronComponent.this.getParent();

            for (int i = 0; i < parent.getComponentCount(); i++) {
                Component component = parent.getComponent(i);
                if (component == NeuronComponent.this) {
                    return i;
                }
            }
            return -1;
        }

        public void update() {
            getComponent(1).setVisible(canRemoveLayer());
            getComponent(2).setVisible(canMoveUp());
            getComponent(3).setVisible(canMoveDown());
        }

        private boolean canMoveUp() {
            return layer instanceof BasicLayer && getIndexByComponent() > 0;
        }

        private boolean canRemoveLayer() {
            return layer.getNeuronsCount() > 1;
        }

        private boolean canMoveDown() {
            return layer instanceof BasicLayer && getIndexByComponent() < layer.getNeuronsCount() - 1;
        }
    }
}