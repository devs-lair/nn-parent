package devs.lair.nn.impl.model.network;

import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.intefaces.abstracts.AbstractNetworkModel;
import devs.lair.nn.intefaces.abstracts.BaseNeuronParameters;
import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.NetworkType;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NeuronParameters;
import devs.lair.nn.intefaces.model.NeuronParametersHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class MultiLayerNetwork extends AbstractNetworkModel
        implements NeuronParametersHolder, NetworkParametersHolder {

    private final NeuronParameters neuronParameters;
    private final NetworkParameters networkParameters;

    public MultiLayerNetwork() {
        super(NetworkType.MULTILAYER);

        this.neuronParameters = new BaseNeuronParameters();
        this.networkParameters = new NetworkParameters();
    }

    @Override
    public @NotNull MultiLayerNetwork addLayer(@NotNull LayerModel newLayer) {
        if (hasOutputLayer()) {
            throw new IllegalStateException("Can not add new layer after Output layer");
        }

        super.addLayer(newLayer);
        return this;
    }

    public MultiLayerNetwork addLayers(@NotNull List<@NotNull LayerModel> newLayers) {
        newLayers.forEach(this::addLayer);
        return this;
    }

    @Override
    public void setLayerAt(int index, @NotNull LayerModel layer) {
        if (layer instanceof OutputLayer && index != getLayers().size() - 1) {
            throw new IllegalArgumentException("Output layer can be set only on last position");
        }

        super.setLayerAt(index, layer);
    }

    //Or check getType() and return LayerModel
    public @Nullable OutputLayer getOutputLayer() {
        return !getLayers().isEmpty() && getLayers().getLast() instanceof OutputLayer outputLayer
                ? outputLayer
                : null;
    }

    public boolean hasOutputLayer() {
        return getOutputLayer() != null;
    }

    @Override
    public @NotNull NeuronParameters getNeuronParameters() {
        return neuronParameters;
    }

    @Override
    public @NotNull NetworkParameters getNetworkParameters() {
        return networkParameters;
    }

    public MultiLayerNetwork setWeightInitStrategy(@NotNull WeightInitStrategy weightInitStrategy) {
        neuronParameters.setWeightInitStrategy(weightInitStrategy);
        return this;
    }

    public MultiLayerNetwork setActivationFunction(@Nullable ActivationFunction activationFunction) {
        neuronParameters.setActivationFunction(activationFunction);
        return this;
    }

    public MultiLayerNetwork setSeed(@NotNull Integer value) {
        networkParameters.setSeed(value);
        return this;
    }

    public @Nullable Integer getSeed() {
        return networkParameters.getSeed();
    }
}
