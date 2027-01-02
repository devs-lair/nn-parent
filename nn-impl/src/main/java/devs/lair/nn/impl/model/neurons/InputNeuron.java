package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

@UiBinds({
        @UiBind(getterName = "isEnabled"),
        @UiBind(getterName = "isHoldHistory")
})

public class InputNeuron implements NeuronModel, Copyable<InputNeuron> {
    protected LayerModel layer;
    protected boolean holdHistory = false;
    protected boolean enabled = true;

    public InputNeuron() {
    }

    public InputNeuron(@NotNull InputNeuron other) {
        this.holdHistory = other.isHoldHistory();
        this.layer = null;
        this.enabled = other.isEnabled();
    }

    public boolean isHoldHistory() {
        return holdHistory;
    }

    public void setHoldHistory(boolean value) {
        if (!Objects.equals(holdHistory, value)) {
            this.holdHistory = value;
        }
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public @NotNull InputNeuron setEnabled(boolean value) {
        if (!Objects.equals(enabled, value)) {
            this.enabled = value;
        }
        return this;
    }

    @Override
    public @NotNull NeuronType getType() {
        return NeuronType.INPUT;
    }

    @Override
    public @Nullable LayerModel getParent() {
        return layer;
    }

    @Override
    public void setParent(@Nullable LayerModel newParent) {
        if (newParent != null && !(newParent instanceof InputLayer)) {
            throw new IllegalArgumentException("Input neurons can be added only in input layer");
        }

        if (!Objects.equals(this.layer, newParent)) {
            LayerModel oldParent = layer;
            this.layer = newParent;

            if (newParent != null && newParent.indexOf(this) < 0) {
                newParent.addNeuron(this);
            }

            if (oldParent != null) {
                oldParent.removeNeuron(this);
            }
        }
    }

    @Override
    public @NotNull InputNeuron copy() {
        return new InputNeuron(this);
    }
}
