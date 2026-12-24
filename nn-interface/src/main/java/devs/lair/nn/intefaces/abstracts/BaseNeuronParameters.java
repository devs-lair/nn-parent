package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import devs.lair.nn.intefaces.model.NeuronParameters;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class BaseNeuronParameters implements NeuronParameters {
    private Map<String, Object> customParameters;
    private WeightInitStrategy weightInitStrategy;
    private ActivationFunction activationFunction;

    public BaseNeuronParameters() {
    }

    public BaseNeuronParameters(boolean initByDefaults) {
        if (initByDefaults) {
            weightInitStrategy = Defaults.DEFAULT_WEIGHT_INIT_STRATEGY;
            activationFunction = Defaults.DEFAULT_ACTIVATION_FUNCTION;
        }
    }

    public BaseNeuronParameters(@NotNull NeuronParameters other) {
        this.weightInitStrategy = other.getWeightInitStrategy();
        this.activationFunction = other.getActivationFunction();
        if (other instanceof BaseNeuronParameters baseNeuronParameters) {
            this.customParameters = new HashMap<>(baseNeuronParameters.getCustomParameters());
        }
    }

    @Override
    public @Nullable WeightInitStrategy getWeightInitStrategy() {
        return weightInitStrategy;
    }

    @Override
    public @NotNull BaseNeuronParameters setWeightInitStrategy(@Nullable WeightInitStrategy weightInitStrategy) {
        if (!Objects.equals(this.weightInitStrategy, weightInitStrategy)) {
            this.weightInitStrategy = weightInitStrategy;
        }

        return this;
    }

    @Override
    public @Nullable ActivationFunction getActivationFunction() {
        return activationFunction;
    }

    @Override
    public @NotNull BaseNeuronParameters setActivationFunction(@Nullable ActivationFunction activationFunction) {
        if (!Objects.equals(this.activationFunction, activationFunction)) {
            this.activationFunction = activationFunction;
        }

        return this;
    }

    public @NotNull BaseNeuronParameters setCustomParameter(@NotNull String key, @Nullable Object value) {
        if (customParameters == null) {
            customParameters = new HashMap<>();
        }

        customParameters.put(key, value);
        return this;
    }

    public @Nullable Object getCustomParameter(@NotNull String key) {
        return customParameters == null ? null : customParameters.get(key);
    }

    public @NotNull Map<String, Object> getCustomParameters() {
        return customParameters == null
                ? Collections.emptyMap()
                : Collections.unmodifiableMap(customParameters);
    }

    //Maybe do not need now
    public @NotNull BaseNeuronParameters merge(@NotNull NeuronParameters other) {
        if (weightInitStrategy == null) {
            setWeightInitStrategy(other.getWeightInitStrategy());
        }

        if (activationFunction == null) {
            setActivationFunction(other.getActivationFunction());
        }

        return this;
    }

    //try on future
    interface Keys {
        String CUSTOM_WEIGHT_INIT_STRATEGY = "CUSTOM_WEIGHT_INIT";
        String CUSTOM_ACTIVATION_FUNCTION = "CUSTOM_ACTIVATION_FUNCTION";
    }
}
