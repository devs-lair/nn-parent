package devs.lair.nn.impl.model.layers;

import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.beans.*;
import devs.lair.nn.impl.factory.NeuronFactory;
import devs.lair.nn.intefaces.abstracts.AbstractLayerModel;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.item.Copyable;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.jetbrains.annotations.NotNull;

import java.beans.PropertyChangeListener;

@UiBinds({
        @UiBind(getterName = "getNeuronsCount", readonly = true)
})

public class InputLayer extends AbstractLayerModel implements ObservableBean, Copyable<InputLayer> {
    protected final MutePropertyChangeSupport changeSupport;

    public InputLayer() {
        super(LayerType.INPUT);
        changeSupport = new MutePropertyChangeSupport(this);
    }

    public InputLayer(@NotNull InputLayer other) {
        super(other);
        changeSupport = new MutePropertyChangeSupport(this);
    }

    public InputLayer(int neuronCount) {
        this();

        for (int i = 0; i < neuronCount; i++) {
            addNeuron(NeuronFactory.createNeuron(NeuronType.INPUT));
        }
    }

    @Override
    public @NotNull InputLayer addNeuron(@NotNull NeuronModel neuron) {
        if (neuron.getType() != NeuronType.INPUT) {
            throw new IllegalArgumentException("Input Layer can hold only inputs neurons");
        }

        super.addNeuron(neuron);
        changeSupport.firePropertyChange(
                new ChildAddedEvent(this, getNeuronsCount() - 1));

        return this;
    }

    public @NotNull InputLayer addNeuronsAt(int index, int neuronCount) {
        for (int i = 0; i < neuronCount; i++) {
            super.addNeuronAt(index + i, NeuronFactory.createNeuron(NeuronType.INPUT));
        }

        changeSupport.firePropertyChange(
                new ChildListAddedEvent(this, index, getNeurons().subList(index, index + neuronCount))
                        .addDependField(LayerModel.FieldsName.NEURONS_COUNT));
        return this;
    }

    @Override
    public @NotNull NeuronModel removeNeuronAt(int index) {
        NeuronModel neuronModel = super.removeNeuronAt(index);
        changeSupport.firePropertyChange(new ChildRemovedEvent(this, index)
                .addDependField(LayerModel.FieldsName.NEURONS_ORDER));
        return neuronModel;
    }

    @Override
    public @NotNull InputLayer copy() {
        return new InputLayer(this);
    }

    @Override
    public void addPropertyChangeListener(@NotNull PropertyChangeListener listener) {
        changeSupport.addPropertyChangeListener(listener);
    }

    @Override
    public void removePropertyChangeListener(@NotNull PropertyChangeListener listener) {
        changeSupport.addPropertyChangeListener(listener);
    }
}
