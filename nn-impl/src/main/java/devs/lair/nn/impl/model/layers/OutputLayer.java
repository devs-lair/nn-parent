package devs.lair.nn.impl.model.layers;

import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.LossFunction;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import devs.lair.nn.intefaces.model.LayerParameters;
import org.jetbrains.annotations.NotNull;

@UiBinds(@UiBind(getterName = "getLossFunction", nullable = false))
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
        addNeurons(neuronCount, NeuronType.SIMPLE);
    }

    public OutputLayer(int neuronCount,
                       @NotNull LossFunction lossFunction) {
        this(lossFunction);
        addNeurons(neuronCount, NeuronType.SIMPLE);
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

    public OutputLayer setLossFunction(@NotNull LossFunction lossFunction) {
        this.lossFunction = lossFunction;
        return this;
    }

    @Override
    public @NotNull OutputLayer copy() {
        return new OutputLayer(this);
    }
}
