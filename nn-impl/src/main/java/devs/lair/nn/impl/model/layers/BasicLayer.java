package devs.lair.nn.impl.model.layers;

import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.beans.*;
import devs.lair.nn.impl.factory.NeuronFactory;
import devs.lair.nn.intefaces.abstracts.AbstractLayerModel;
import devs.lair.nn.intefaces.abstracts.BaseNeuronParameters;
import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import devs.lair.nn.intefaces.model.NeuronParameters;
import devs.lair.nn.intefaces.model.NeuronParametersHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.beans.PropertyChangeListener;
import java.util.List;

@UiBinds({
        @UiBind(getterName = "getNeuronsCount", readonly = true),
        @UiBind(getterName = "getWeightInitStrategy"),
        @UiBind(getterName = "getActivationFunction")
})

public class BasicLayer extends AbstractLayerModel implements NeuronParametersHolder, ObservableBean {
    protected final NeuronParameters neuronParameters;
    protected final MutePropertyChangeSupport changeSupport;

    public BasicLayer(@NotNull LayerType type) {
        super(type);
        this.neuronParameters = new BaseNeuronParameters();
        this.changeSupport = new MutePropertyChangeSupport(this);
    }

    public BasicLayer(@NotNull BasicLayer other) {
        super(other);
        this.neuronParameters = new BaseNeuronParameters(other.getNeuronParameters());
        this.changeSupport = new MutePropertyChangeSupport(this);
    }

    @Override
    public @NotNull BasicLayer addNeuron(@NotNull NeuronModel neuron) {
        super.addNeuron(neuron);
        changeSupport.firePropertyChange(
                new ChildAddedEvent(this, getNeuronsCount() - 1));
        return this;
    }

    @Override
    public void addNeuronAt(int index, @NotNull NeuronModel neuron) {
        super.addNeuronAt(index, neuron);
        changeSupport.firePropertyChange(new ChildAddedEvent(this, index)
                .addDependField(FieldsName.NEURONS_COUNT));
    }

    public void addNeuronsAt(int index, @NotNull List<@NotNull NeuronModel> neurons) {
        for (int i = 0; i < neurons.size(); i++) {
            super.addNeuronAt(index + i, neurons.get(i));
        }

        changeSupport.firePropertyChange(
                new ChildListAddedEvent(this, index, neurons)
                        .addDependField(FieldsName.NEURONS_COUNT));
    }

    public @NotNull BasicLayer addNeurons(@NotNull List<@NotNull NeuronModel> neurons) {
        int lastIndex = getNeuronsCount() - 1;
        neurons.forEach(super::addNeuron);
        changeSupport.firePropertyChange(
                new ChildListAddedEvent(this, lastIndex, neurons)
                        .addDependField(FieldsName.NEURONS_COUNT));
        return this;
    }

    public @NotNull BasicLayer addNeurons(int neuronCount, @NotNull NeuronType type) {
        int lastIndex = getNeuronsCount() - 1;

        for (int i = 0; i < neuronCount; i++) {
            super.addNeuron(NeuronFactory.createNeuron(type));
        }

        changeSupport.firePropertyChange(new ChildListAddedEvent(
                this, lastIndex, getNeurons().subList(lastIndex + 1, getNeuronsCount()))
                .addDependField(FieldsName.NEURONS_COUNT));

        return this;
    }

    @Override
    public void setNeuronAt(int index, @NotNull NeuronModel neuron) {
        NeuronModel replaced = getNeuronAt(index);
        super.setNeuronAt(index, neuron);

        changeSupport.firePropertyChange(new ChildSetEvent(this, index, replaced));
    }

    @Override
    public boolean removeNeuron(@NotNull NeuronModel neuron) {
        int removedIndex = indexOf(neuron);
        if (removedIndex < 0) {
            return false;
        }

        boolean removed = super.removeNeuron(neuron);
        if (removed) {
            changeSupport.firePropertyChange(new ChildRemovedEvent(this, removedIndex));
        }
        return removed;
    }

    @Override
    public @NotNull NeuronModel removeNeuronAt(int index) {
        NeuronModel neuronModel = super.removeNeuronAt(index);
        changeSupport.firePropertyChange(new ChildRemovedEvent(this, index)
                .addDependField(LayerModel.FieldsName.NEURONS_ORDER));
        return neuronModel;
    }

    public void moveNeuronUp(int indexOf) {
        if (indexOf > getNeuronsCount() - 1) {
            throw new IndexOutOfBoundsException("Index is big, max index = " + (getNeuronsCount() - 1));
        }

        if (indexOf <= 0) {
            throw new IllegalArgumentException("Can not move this neuron up");
        }

        NeuronModel neuronAt = getNeuronAt(indexOf);
        super.removeNeuronAt(indexOf);
        super.addNeuronAt(indexOf - 1, neuronAt);

        changeSupport.firePropertyChange(
                new ChildMovedEvent(this, indexOf, indexOf - 1)
                        .addDependField(LayerModel.FieldsName.NEURONS_ORDER));
    }

    public void moveNeuronDown(int indexOf) {
        if (indexOf < 0 || (indexOf > getNeuronsCount() - 1)) {
            throw new IllegalArgumentException("Wrong component index");
        }

        NeuronModel neuronAt = getNeuronAt(indexOf);
        super.removeNeuronAt(indexOf);
        super.addNeuronAt(indexOf + 1, neuronAt);
        changeSupport.firePropertyChange(
                new ChildMovedEvent(this, indexOf, indexOf + 1)
                        .addDependField(LayerModel.FieldsName.NEURONS_ORDER));
    }


    @Override
    public @NotNull NeuronParameters getNeuronParameters() {
        return neuronParameters;
    }

    public BasicLayer setWeightInitStrategy(@Nullable WeightInitStrategy weightInitStrategy) {
        WeightInitStrategy oldValue = neuronParameters.getWeightInitStrategy();
        neuronParameters.setWeightInitStrategy(weightInitStrategy);
        changeSupport.firePropertyChange(new BindPropertyChangeEvent(
                this, NeuronParameters.FieldNames.WEIGHT_INIT_STRATEGY, oldValue, weightInitStrategy));
        return this;
    }

    public @Nullable WeightInitStrategy getWeightInitStrategy() {
        WeightInitStrategy selfWeightInitStrategy = neuronParameters.getWeightInitStrategy();
        if (selfWeightInitStrategy == null && network instanceof NeuronParametersHolder holder) {
            return holder.getNeuronParameters().getWeightInitStrategy();
        } else {
            return selfWeightInitStrategy;
        }
    }

    public BasicLayer setActivationFunction(@Nullable ActivationFunction activationFunction) {
        ActivationFunction oldValue = neuronParameters.getActivationFunction();
        neuronParameters.setActivationFunction(activationFunction);
        changeSupport.firePropertyChange(new BindPropertyChangeEvent(
                this, NeuronParameters.FieldNames.ACTIVATION_FUNCTION, oldValue, activationFunction));
        return this;
    }

    public @Nullable ActivationFunction getActivationFunction() {
        ActivationFunction selfActivationFunction = neuronParameters.getActivationFunction();
        if (selfActivationFunction == null && network instanceof NeuronParametersHolder holder) {
            return holder.getNeuronParameters().getActivationFunction();
        } else {
            return selfActivationFunction;
        }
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
