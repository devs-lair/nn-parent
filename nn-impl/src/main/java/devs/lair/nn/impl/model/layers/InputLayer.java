package devs.lair.nn.impl.model.layers;

import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import org.jetbrains.annotations.NotNull;

public class InputLayer extends BasicLayer implements Copyable<InputLayer> {

    public InputLayer() {
        super(LayerType.INPUT);
    }

    public InputLayer(@NotNull InputLayer other) {
        super(other);
    }

    public InputLayer(int neuronCount) {
        this();
        addNeurons(neuronCount, NeuronType.TRANSPARENT);
    }

    public InputLayer(int neuronCount, @NotNull NeuronType type) {
        this();
        addNeurons(neuronCount, type);
    }

    @Override
    public @NotNull InputLayer copy() {
        return new InputLayer(this);
    }
}
