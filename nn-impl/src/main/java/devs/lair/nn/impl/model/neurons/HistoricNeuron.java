package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import org.jetbrains.annotations.NotNull;

@UiBinds({
        @UiBind(getterName = "isHoldHistory")
})

public class HistoricNeuron extends BasicNeuron implements Copyable<HistoricNeuron> {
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

    public HistoricNeuron setHoldHistory(boolean holdHistory) {
        this.holdHistory = holdHistory;
        return this;
    }

    @Override
    public @NotNull HistoricNeuron copy() {
        return new HistoricNeuron(this);
    }
}
