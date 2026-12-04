package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.intefaces.abstracts.AbstractNeuronModel;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import org.jetbrains.annotations.NotNull;

public class BasicNeuron extends AbstractNeuronModel implements Copyable<BasicNeuron> {

    public BasicNeuron() {
        super(NeuronType.BASIC);
    }

    public BasicNeuron(@NotNull BasicNeuron other) {
        super(other);
    }

    @Override
    public @NotNull BasicNeuron copy() {
        return new BasicNeuron(this);
    }
}
