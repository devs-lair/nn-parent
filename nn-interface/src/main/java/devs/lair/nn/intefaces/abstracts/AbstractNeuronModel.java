package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public abstract class AbstractNeuronModel extends BaseNeuronParameters implements NeuronModel {
    private final NeuronType type;

    private LayerModel layer;
    private boolean enabled = true;

    protected AbstractNeuronModel(@NotNull NeuronType type) {
        this.type = type;
    }

    protected AbstractNeuronModel(@NotNull AbstractNeuronModel other) {
        super(other);

        this.type = other.getType();
        this.enabled = other.isEnabled();
        this.layer = null;
    }

    @Override
    public @NotNull NeuronType getType() {
        return type;
    }

    @Override
    public @NotNull NeuronModel setEnabled(boolean value) {
        if (!Objects.equals(this.enabled, value)) {
            this.enabled = value;
        }

        return this;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public @Nullable LayerModel getParent() {
        return layer;
    }

    @Override
    public void setParent(@Nullable LayerModel newParent) {
        if (!Objects.equals(this.layer, newParent)) {
            LayerModel oldParent = layer;
            this.layer = newParent;

            //Not added to parent yet
            if (newParent != null && newParent.indexOf(this) < 0) {
                newParent.addNeuron(this);
            }

            if (oldParent != null) {
                oldParent.removeNeuron(this);
            }
        }
    }

    @Override
    public String toString() {
        return layer == null
                ? UNPARENT_NEURON
                : "Neuron number " + layer.indexOf(this) + " of " + layer;
    }
}
