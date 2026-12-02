package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.intefaces.abstracts.AbstractNeuronModel;
import devs.lair.nn.intefaces.enums.NeuronType;

public class HistoricNeuron extends AbstractNeuronModel {
    private boolean holdHistory = true;

    public HistoricNeuron() {
        super(NeuronType.HISTORIC);
    }

    public boolean isHoldHistory() {
        return holdHistory;
    }

    public void setHoldHistory(boolean holdHistory) {
        this.holdHistory = holdHistory;
    }
}
