package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import org.jetbrains.annotations.NotNull;

public class SimpleNeuron extends BasicNeuron implements Copyable<SimpleNeuron> {

    public SimpleNeuron() {
        super(NeuronType.SIMPLE);
    }

    public SimpleNeuron(@NotNull SimpleNeuron other) {
        super(other);
    }

    @Override
    public @NotNull SimpleNeuron copy() {
        return new SimpleNeuron(this);
    }
}