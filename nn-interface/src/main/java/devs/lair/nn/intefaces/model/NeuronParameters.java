package devs.lair.nn.intefaces.model;

import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public interface NeuronParameters extends NeuronParametersHolder {
    @NotNull NeuronParameters setWeightInitStrategy(@Nullable WeightInitStrategy weightInitStrategy);

    @NotNull NeuronParameters setActivationFunction(@Nullable ActivationFunction activationFunction);

    @NotNull NeuronParameters setCustomParameter(@NotNull String key, @Nullable Object value);

    @NotNull NeuronParameters merge(@NotNull NeuronParameters other);

    @Nullable WeightInitStrategy getWeightInitStrategy();

    @Nullable ActivationFunction getActivationFunction();

    @Nullable Object getCustomParameter(@NotNull String key);

    @NotNull Map<String, Object> getCustomParameters();

    @Override
    default @NotNull NeuronParameters getNeuronParameters() {
        return this;
    }

    interface Keys {
        String CUSTOM_WEIGHT_INIT_STRATEGY = "CUSTOM_WEIGHT_INIT";
        String CUSTOM_ACTIVATION_FUNCTION = "CUSTOM_ACTIVATION_FUNCTION";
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
