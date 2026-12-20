package devs.lair.nn.impl.model.network;

import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.beans.*;
import devs.lair.nn.impl.beans.ObservableBean;
import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.intefaces.abstracts.AbstractNetworkModel;
import devs.lair.nn.intefaces.abstracts.BaseNetworkParameters;
import devs.lair.nn.intefaces.abstracts.BaseNeuronParameters;
import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.NetworkType;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import devs.lair.nn.intefaces.item.Copyable;
import devs.lair.nn.intefaces.item.NameHolder;
import devs.lair.nn.intefaces.model.*;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.beans.PropertyChangeListener;
import java.util.List;
import java.util.Objects;

@UiBinds({
        @UiBind(getterName = "getUuid", readonly = true),
        @UiBind(getterName = "getType", readonly = true),
        @UiBind(getterName = "getLayersCount", readonly = true),
        @UiBind(getterName = "getSeed"),
        @UiBind(getterName = "getWeightInitStrategy", nullable = false),
        @UiBind(getterName = "getActivationFunction", nullable = false)
})

public class MultiLayerNetwork extends AbstractNetworkModel
        implements NeuronParametersHolder, NetworkParametersHolder, ObservableBean, Copyable<MultiLayerNetwork> {

    private final NeuronParameters neuronParameters;
    private final NetworkParameters networkParameters;
    private final MutePropertyChangeSupport changeSupport;

    public MultiLayerNetwork() {
        super(NetworkType.MULTILAYER);

        this.neuronParameters = new BaseNeuronParameters(true);
        this.networkParameters = new BaseNetworkParameters(true);
        this.changeSupport = new MutePropertyChangeSupport(this);
    }

    public MultiLayerNetwork(@NotNull MultiLayerNetwork other) {
        super(other);

        this.neuronParameters = new BaseNeuronParameters(other.getNeuronParameters());
        this.networkParameters = new BaseNetworkParameters(other.getNetworkParameters());
        this.changeSupport = new MutePropertyChangeSupport(this);
    }

    @Override
    public @NotNull MultiLayerNetwork setName(@NotNull String newName) {
        if (!Objects.equals(name, newName)) {
            String oldName = name;
            name = newName;
            changeSupport.firePropertyChange(
                    new BindPropertyChangeEvent(this, NameHolder.FieldNames.NAME, oldName, newName));
        }
        return this;
    }

    @Override
    public @NotNull MultiLayerNetwork addLayer(@NotNull LayerModel newLayer) {
        checkLayerForAdd(newLayer);

        super.addLayer(newLayer);
        changeSupport.firePropertyChange(
                new ChildAddedEvent(this, getLayersCount() - 1).
                        addDependField(NetworkModel.FieldNames.LAYERS_COUNT));
        return this;
    }

    @Override
    public void addLayerAt(int index, @NotNull LayerModel newLayer) {
        checkLayerToInsert(index, newLayer);

        super.addLayerAt(index, newLayer);
        changeSupport.firePropertyChange(
                new ChildAddedEvent(this, index)
                        .addDependField(NetworkModel.FieldNames.LAYERS_COUNT));
    }

    public MultiLayerNetwork addLayers(@NotNull List<@NotNull LayerModel> newLayers) {
        changeSupport.mute();
        try {
            newLayers.forEach(this::addLayer);
        } finally {
            changeSupport.unmute();
        }

        changeSupport.firePropertyChange(
                new ChildListAddedEvent(this, newLayers)
                        .addDependField(NetworkModel.FieldNames.LAYERS_COUNT));

        return this;
    }

    @Override
    public void setLayerAt(int index, @NotNull LayerModel newLayer) {
        checkLayerToInsert(index, newLayer);

        LayerModel layerAt = getLayerAt(index);
        super.setLayerAt(index, newLayer);

        changeSupport.firePropertyChange(
                new ChildSetEvent(this, index, layerAt)
                        .addDependField(NetworkModel.FieldNames.LAYERS_COUNT));
    }

    @Override
    public boolean removeLayer(@NotNull LayerModel layer) {
        int removedIndex = indexOf(layer);
        if (removedIndex < 0) {
            return false;
        }

        //unhappened false
        boolean removed = super.removeLayer(layer);
        if (removed) {
            changeSupport.firePropertyChange(
                    new ChildRemovedEvent(this, removedIndex)
                            .addDependField(NetworkModel.FieldNames.LAYERS_COUNT));
        }

        return removed;
    }

    public void moveLayerUp(@NotNull LayerModel layer) {
        checkLayerForMove(layer);

        int indexOf = indexOf(layer);
        if ((hasInputLayer() && indexOf == 1) || indexOf == 0) {
            throw new IllegalArgumentException("Can not move this layer up");
        }

        super.removeLayer(layer);
        super.addLayerAt(indexOf - 1, layer);
        changeSupport.firePropertyChange(
                new ChildMovedEvent(this, indexOf, indexOf - 1)
                        .addDependField(FieldNames.LAYERS_ORDER));
    }

    public void moveLayerDown(@NotNull LayerModel layer) {
        checkLayerForMove(layer);

        int indexOf = indexOf(layer);
        int layersCount = getLayersCount();
        if ((hasOutputLayer() && layersCount - indexOf <= 2) || indexOf == layersCount - 1) {
            throw new IllegalArgumentException("Can not move this layer down");
        }

        super.removeLayer(layer);
        super.addLayerAt(indexOf + 1, layer);
        changeSupport.firePropertyChange(
                new ChildMovedEvent(this, indexOf, indexOf + 1)
                .addDependField(FieldNames.LAYERS_ORDER));
    }

    public @Nullable OutputLayer getOutputLayer() {
        return !getLayers().isEmpty() && getLayers().getLast() instanceof OutputLayer outputLayer
                ? outputLayer
                : null;
    }

    public @Nullable InputLayer getInputLayer() {
        return !getLayers().isEmpty() && getLayers().getFirst() instanceof InputLayer inputLayer
                ? inputLayer
                : null;
    }

    public boolean hasOutputLayer() {
        return getOutputLayer() != null;
    }

    public boolean hasInputLayer() {
        return getInputLayer() != null;
    }

    @Override
    public @NotNull NeuronParameters getNeuronParameters() {
        return new BaseNeuronParameters(neuronParameters);
    }

    @Override
    public @NotNull NetworkParameters getNetworkParameters() {
        return new BaseNetworkParameters(networkParameters);
    }

    public MultiLayerNetwork setWeightInitStrategy(@NotNull WeightInitStrategy weightInitStrategy) {
        WeightInitStrategy oldValue = neuronParameters.getWeightInitStrategy();
        neuronParameters.setWeightInitStrategy(weightInitStrategy);
        changeSupport.firePropertyChange(new BindPropertyChangeEvent(
                this, NeuronParameters.FieldNames.WEIGHT_INIT_STRATEGY, oldValue, weightInitStrategy)
                .setPromoteToChildren(true));
        return this;
    }

    public @NotNull WeightInitStrategy getWeightInitStrategy() {
        return Objects.requireNonNull(neuronParameters.getWeightInitStrategy());
    }

    public MultiLayerNetwork setActivationFunction(@NotNull ActivationFunction activationFunction) {
        ActivationFunction oldValue = neuronParameters.getActivationFunction();
        neuronParameters.setActivationFunction(activationFunction);
        changeSupport.firePropertyChange(new BindPropertyChangeEvent(
                this, NeuronParameters.FieldNames.ACTIVATION_FUNCTION, oldValue, activationFunction)
                .setPromoteToChildren(true));
        return this;
    }

    public @NotNull ActivationFunction getActivationFunction() {
        return Objects.requireNonNull(neuronParameters.getActivationFunction());
    }

    public MultiLayerNetwork setSeed(@Nullable Integer value) {
        networkParameters.setSeed(value);
        return this;
    }

    public @Nullable Integer getSeed() {
        return networkParameters.getSeed();
    }

    @Override
    public @NotNull MultiLayerNetwork copy() {
        return new MultiLayerNetwork(this);
    }

    @Override
    public void addPropertyChangeListener(@NotNull PropertyChangeListener listener) {
        changeSupport.addPropertyChangeListener(listener);
    }

    @Override
    public void removePropertyChangeListener(@NotNull PropertyChangeListener listener) {
        changeSupport.removePropertyChangeListener(listener);
    }

    private void checkLayerForAdd(@NotNull LayerModel newLayer) {
        if (newLayer instanceof InputLayer && hasInputLayer()) {
            throw new IllegalStateException("Network can has only one Input Layer");
        }

        if (hasOutputLayer()) {
            throw new IllegalStateException("Can not add a new layer after Output layer");
        }
    }

    private void checkLayerToInsert(int index, @NotNull LayerModel newLayer) {
        if (newLayer instanceof OutputLayer && index != getLayers().size() - 1) {
            throw new IllegalArgumentException("Output layer can be set only on last position");
        }

        if (newLayer instanceof InputLayer && index != 0) {
            throw new IllegalArgumentException("Input layer can be set only on first position");
        }
    }

    private void checkLayerForMove(@NotNull LayerModel layer) {
        if (layer instanceof InputLayer || layer instanceof OutputLayer) {
            throw new IllegalArgumentException("Can not move input and output layer");
        }

        if (indexOf(layer) < 0) {
            throw new IllegalArgumentException("The layer does not belong to this network.");
        }
    }
}
