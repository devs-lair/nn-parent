package devs.lair.nn.intefaces.abstracts.proto;

import devs.lair.nn.intefaces.abstracts.AbstractNeuronModel;
import devs.lair.nn.intefaces.enums.NeuronType;

public class TestNeuron extends AbstractNeuronModel {

    public TestNeuron() {
        super(NeuronType.BASIC);
    }
}
