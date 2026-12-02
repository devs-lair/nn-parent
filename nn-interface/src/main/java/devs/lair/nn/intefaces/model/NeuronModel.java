package devs.lair.nn.intefaces.model;

import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.ChildOf;
import devs.lair.nn.intefaces.item.ModelItem;
import org.jetbrains.annotations.NotNull;

public interface NeuronModel extends ChildOf<LayerModel>, ModelItem {
    String UNPARENT_NEURON = "Unparent neuron";

    boolean isEnabled();
    @NotNull NeuronModel setEnabled(boolean value);
    @NotNull NeuronType getType();
}
