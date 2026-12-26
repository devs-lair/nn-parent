package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.model.layers.BasicLayer;
import devs.lair.nn.intefaces.abstracts.AbstractNeuronModel;
import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@UiBinds({
        @UiBind(getterName = "isEnabled"),
        @UiBind(getterName = "getWeightInitStrategy"),
        @UiBind(getterName = "getActivationFunction"),
})

public class BasicNeuron extends AbstractNeuronModel {

    protected BasicNeuron(@NotNull NeuronType type) {
        super(type);
    }

    protected BasicNeuron(@NotNull NeuronModel other) {
        super(other);
    }

    public BasicNeuron setWeightInitStrategy(@Nullable WeightInitStrategy weightInitStrategy) {
        neuronParameters.setWeightInitStrategy(weightInitStrategy);
        return this;
    }

    public @Nullable WeightInitStrategy getWeightInitStrategy() {
        WeightInitStrategy selfWeightInitStrategy = neuronParameters.getWeightInitStrategy();
        if (selfWeightInitStrategy == null && getParent() instanceof BasicLayer basicLayer) {
            return basicLayer.getWeightInitStrategy();
        } else {
            return selfWeightInitStrategy;
        }
    }

    public BasicNeuron setActivationFunction(@Nullable ActivationFunction activationFunction) {
        neuronParameters.setActivationFunction(activationFunction);
        return this;
    }

    public @Nullable ActivationFunction getActivationFunction() {
        ActivationFunction selfActivationFunction = neuronParameters.getActivationFunction();
        if (selfActivationFunction == null && getParent() instanceof BasicLayer basicLayer) {
            return basicLayer.getActivationFunction();
        } else {
            return selfActivationFunction;
        }
    }
}
