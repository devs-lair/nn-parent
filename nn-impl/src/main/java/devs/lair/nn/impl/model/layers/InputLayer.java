package devs.lair.nn.impl.model.layers;

import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.factory.NeuronFactory;
import devs.lair.nn.intefaces.abstracts.AbstractLayerModel;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.jetbrains.annotations.NotNull;

@UiBinds({
        @UiBind(getterName = "getNeuronsCount", readonly = true)
})

public class InputLayer extends AbstractLayerModel implements Copyable<InputLayer> {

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
    public @NotNull InputLayer addNeuron(@NotNull NeuronModel neuron) {
        super.addNeuron(neuron);
        return this;
    }

    public @NotNull InputLayer addNeurons(int neuronCount, @NotNull NeuronType type) {
        for (int i = 0; i < neuronCount; i++) {
            addNeuron(NeuronFactory.createNeuron(type));
        }
        return this;
    }

    @Override
    public @NotNull InputLayer copy() {
        return new InputLayer(this);
    }
}
