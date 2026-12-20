package devs.lair.nn.impl.model.layers;

import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import org.jetbrains.annotations.NotNull;

public class DenseLayer extends BasicLayer implements Copyable<DenseLayer> {

    public DenseLayer() {
        super(LayerType.DENSE);
    }

    public DenseLayer(@NotNull DenseLayer other) {
        super(other);
    }

    public DenseLayer(int neuronCount) {
        this();
        addNeurons(neuronCount, NeuronType.SIMPLE);
    }

    public DenseLayer(int neuronCount, @NotNull NeuronType type) {
        this();
        addNeurons(neuronCount, type);
    }

    @Override
    public @NotNull DenseLayer copy() {
        return new DenseLayer(this);
    }
}