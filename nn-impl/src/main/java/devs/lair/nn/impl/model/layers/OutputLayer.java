package devs.lair.nn.impl.model.layers;

import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.LossFunction;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import devs.lair.nn.intefaces.model.LayerParameters;
import org.jetbrains.annotations.NotNull;

public class OutputLayer extends BasicLayer implements Copyable<OutputLayer> {
    private LossFunction lossFunction;

    public OutputLayer(@NotNull LossFunction lossFunction) {
        super(LayerType.OUTPUT);
        this.lossFunction = lossFunction;
    }

    public OutputLayer(@NotNull OutputLayer other) {
        super(other);
        this.lossFunction = other.getLossFunction();
    }

    public OutputLayer(int neuronCount) {
        this(LayerParameters.Defaults.DEFAULT_LOSS_FUNCTION);
        addNeurons(neuronCount, NeuronType.BASIC);
    }

    public OutputLayer(int neuronCount,
                       @NotNull LossFunction lossFunction) {
        this(lossFunction);
        addNeurons(neuronCount, NeuronType.BASIC);
    }

    public OutputLayer(int neuronCount,
                       @NotNull NeuronType type,
                       @NotNull LossFunction lossFunction) {

        this(lossFunction);
        addNeurons(neuronCount, type);
    }

    public @NotNull LossFunction getLossFunction() {
        return lossFunction;
    }

    public void setLossFunction(@NotNull LossFunction lossFunction) {
        this.lossFunction = lossFunction;
    }

    @Override
    public @NotNull OutputLayer copy() {
        return new OutputLayer(this);
    }
}
