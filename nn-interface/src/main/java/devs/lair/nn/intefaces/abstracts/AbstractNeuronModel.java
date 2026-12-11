package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import devs.lair.nn.intefaces.model.NeuronParameters;
import devs.lair.nn.intefaces.model.NeuronParametersHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public abstract class AbstractNeuronModel implements NeuronParametersHolder, NeuronModel {
    protected final NeuronType type;
    protected final NeuronParameters neuronParameters;
    protected LayerModel layer;

    private boolean enabled = true;

    protected AbstractNeuronModel(@NotNull NeuronType type) {
        this.neuronParameters = new BaseNeuronParameters();
        this.type = type;
    }

    protected AbstractNeuronModel(@NotNull NeuronModel other) {
        this.type = other.getType();
        this.enabled = other.isEnabled();
        this.layer = null;
        this.neuronParameters = other instanceof NeuronParametersHolder holder
                ? new BaseNeuronParameters(holder.getNeuronParameters())
                : new BaseNeuronParameters();
    }

    @Override
    public @NotNull NeuronType getType() {
        return type;
    }

    @Override
    public @NotNull NeuronParameters getNeuronParameters() {
        return neuronParameters;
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
