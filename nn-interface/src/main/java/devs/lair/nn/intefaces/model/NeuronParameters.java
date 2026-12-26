package devs.lair.nn.intefaces.model;

import devs.lair.nn.intefaces.abstracts.BaseNeuronParameters;
import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface NeuronParameters extends NeuronParametersHolder {
    @NotNull NeuronParameters setWeightInitStrategy(@Nullable WeightInitStrategy weightInitStrategy);

    @NotNull NeuronParameters setActivationFunction(@Nullable ActivationFunction activationFunction);

    @Nullable WeightInitStrategy getWeightInitStrategy();

    @Nullable ActivationFunction getActivationFunction();

    @NotNull BaseNeuronParameters merge(@NotNull NeuronParameters other);

    @Override
    default @NotNull NeuronParameters getNeuronParameters() {
        return this;
    }

    interface Defaults {
        WeightInitStrategy DEFAULT_WEIGHT_INIT_STRATEGY = WeightInitStrategy.XAVIER;
        ActivationFunction DEFAULT_ACTIVATION_FUNCTION = ActivationFunction.SIGMOID;
    }

    interface FieldNames {
        String ACTIVATION_FUNCTION = "activationFunction";
        String WEIGHT_INIT_STRATEGY = "weightInitStrategy";
    }
}
