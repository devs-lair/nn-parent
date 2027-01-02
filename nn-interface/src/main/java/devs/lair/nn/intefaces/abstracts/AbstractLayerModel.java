package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.item.Copyable;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NetworkModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public abstract class AbstractLayerModel implements LayerModel {
    public static final String UNPARENT_LAYER = "Unparent layer";

    protected final LayerType type;
    protected NetworkModel network;

    private final List<NeuronModel> neurons = new ArrayList<>();

    protected AbstractLayerModel(@NotNull LayerType type) {
        this.type = type;
    }

    protected AbstractLayerModel(@NotNull LayerModel other) {
        this(other.getType());
        this.network = null;

        for (NeuronModel neuron : other.getNeurons()) {
            if (neuron instanceof Copyable<?> copyable
                    && copyable.copy() instanceof NeuronModel copy) {
                neurons.add(copy);
                copy.setParent(this);
            }
        }
    }

    @Override
    public @NotNull LayerType getType() {
        return type;
    }

    public @NotNull LayerModel addNeuron(@NotNull NeuronModel neuron) {
        neurons.add(neuron);

        if (neuron.getParent() != this) {
            neuron.setParent(this);
        }

        return this;
    }

    @Override
    public void addNeuronAt(int index, @NotNull NeuronModel neuron) {
        neurons.add(index, neuron);

        if (neuron.getParent() != this) {
            neuron.setParent(this);
        }
    }

    @Override
    public boolean removeNeuron(@NotNull NeuronModel neuron) {
        boolean removed = neurons.remove(neuron);
        if (removed && neuron.getParent() != null
                && neuron.getParent().equals(this)) {
            neuron.setParent(null);
        }
        return removed;
    }

    @Override
    public @NotNull NeuronModel removeNeuronAt(int index) {
        NeuronModel removed = neurons.remove(index);

        if (removed.getParent() != null && removed.getParent().equals(this)) {
            removed.setParent(null);
        }

        return removed;
    }

    @Override
    public void setNeuronAt(int index, @NotNull NeuronModel neuron) {
        NeuronModel exist = neurons.get(index);
        neurons.set(index, neuron);

        if (neuron.getParent() != this) {
            neuron.setParent(this);
        }

        exist.setParent(null);
    }

    @Override
    public @Nullable NetworkModel getParent() {
        return network;
    }

    @Override
    public void setParent(@Nullable NetworkModel newParent) {
        if (!Objects.equals(this.network, newParent)) {
            NetworkModel oldNetwork = this.network;
            this.network = newParent;

            //Not added to parent yet
            if (newParent != null && newParent.indexOf(this) < 0) {
                newParent.addLayer(this);
            }

            if (oldNetwork != null) {
                oldNetwork.removeLayer(this);
            }
        }
    }

    @Override
    public @NotNull List<NeuronModel> getChildren() {
        return Collections.unmodifiableList(neurons);
    }

    @Override
    public String toString() {
        if (network == null) {
            return UNPARENT_LAYER;
        }

        int index = network.indexOf(this);
        return "Layer number " + index + " of " + network;
    }
}
