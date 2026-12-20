package devs.lair.nn.intefaces.abstracts.proto;

import devs.lair.nn.intefaces.abstracts.AbstractNeuronModel;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import org.jetbrains.annotations.NotNull;

public class TestNeuron extends AbstractNeuronModel implements Copyable<TestNeuron> {

    public TestNeuron() {
        super(NeuronType.SIMPLE);
    }

    public TestNeuron(@NotNull TestNeuron other) {
        super(other);
    }

    @Override
    public @NotNull TestNeuron copy() {
        return new TestNeuron(this);
    }
}
