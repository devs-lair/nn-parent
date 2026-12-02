package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.intefaces.abstracts.AbstractNeuronModel;
import devs.lair.nn.intefaces.enums.NeuronType;

public class BasicNeuron extends AbstractNeuronModel {

    public BasicNeuron() {
        super(NeuronType.BASIC);
    }
}
