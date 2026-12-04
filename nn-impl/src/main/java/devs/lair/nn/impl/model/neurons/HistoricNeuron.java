package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.intefaces.abstracts.AbstractNeuronModel;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import org.jetbrains.annotations.NotNull;

public class HistoricNeuron extends AbstractNeuronModel implements Copyable<HistoricNeuron> {
    private boolean holdHistory = true;

    public HistoricNeuron() {
        super(NeuronType.HISTORIC);
    }

    public HistoricNeuron(@NotNull HistoricNeuron other) {
        super(other);
        this.holdHistory = other.isHoldHistory();
    }

    public boolean isHoldHistory() {
        return holdHistory;
    }

    public void setHoldHistory(boolean holdHistory) {
        this.holdHistory = holdHistory;
    }

    @Override
    public @NotNull HistoricNeuron copy() {
        return new HistoricNeuron(this);
    }
}
