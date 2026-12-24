package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import devs.lair.nn.intefaces.model.NeuronParameters;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BaseNeuronParametersTest {

    @Test
    @DisplayName("Create instance")
    void createInstance() {
        BaseNeuronParameters params = new BaseNeuronParameters();

        assertThat(params.getWeightInitStrategy()).isNull();
        assertThat(params.getActivationFunction()).isNull();
        assertThat(params.getCustomParameters()).isEmpty();

        BaseNeuronParameters defaults = new BaseNeuronParameters(true);
        assertThat(defaults.getWeightInitStrategy())
                .isEqualTo(NeuronParameters.Defaults.DEFAULT_WEIGHT_INIT_STRATEGY);
        assertThat(defaults.getActivationFunction())
                .isEqualTo(NeuronParameters.Defaults.DEFAULT_ACTIVATION_FUNCTION);

        BaseNeuronParameters notDefaults = new BaseNeuronParameters(false);
        assertThat(notDefaults.getActivationFunction()).isNull();
    }


    @Test
    @DisplayName("Set by flow")
    void setByFlow() {
        String myParameter = "MyParameter";

        BaseNeuronParameters params = new BaseNeuronParameters()
                .setActivationFunction(ActivationFunction.SIGMOID)
                .setWeightInitStrategy(WeightInitStrategy.CUSTOM)
                .setCustomParameter(BaseNeuronParameters.Keys.CUSTOM_ACTIVATION_FUNCTION, Object.class)
                .setCustomParameter(myParameter, 1);

        assertThat(params.getActivationFunction()).isEqualTo(ActivationFunction.SIGMOID);
        assertThat(params.getWeightInitStrategy()).isEqualTo(WeightInitStrategy.CUSTOM);
        assertThat(params.getCustomParameter(BaseNeuronParameters.Keys.CUSTOM_ACTIVATION_FUNCTION)).isEqualTo(Object.class);
        assertThat(params.getCustomParameter(BaseNeuronParameters.Keys.CUSTOM_WEIGHT_INIT_STRATEGY)).isNull();
        assertThat(params.getCustomParameter(myParameter)).isEqualTo(1);
        assertThat(params.getCustomParameters()).isNotEmpty();
    }

    @Test
    @DisplayName("Merge with other")
    void mergeWithOther() {
        BaseNeuronParameters params = new BaseNeuronParameters();
        BaseNeuronParameters other = new BaseNeuronParameters()
                .setActivationFunction(ActivationFunction.SIGMOID)
                .setWeightInitStrategy(WeightInitStrategy.XAVIER);

        other.merge(params).merge(params);

        assertThat(other.getWeightInitStrategy()).isEqualTo(WeightInitStrategy.XAVIER);
        assertThat(other.getActivationFunction()).isEqualTo(ActivationFunction.SIGMOID);

        params.merge(other);

        assertThat(params.getWeightInitStrategy()).isEqualTo(WeightInitStrategy.XAVIER);
        assertThat(params.getActivationFunction()).isEqualTo(ActivationFunction.SIGMOID);
    }

    @Test
    @DisplayName("Double set")
    void doubleSets() {
        BaseNeuronParameters params = new BaseNeuronParameters();

        params.setActivationFunction(ActivationFunction.SIGMOID);
        params.setActivationFunction(ActivationFunction.SIGMOID);
        assertThat(params.getActivationFunction()).isEqualTo(ActivationFunction.SIGMOID);

        params.setActivationFunction(null);
        params.setActivationFunction(null);
        assertThat(params.getActivationFunction()).isNull();

        params.setWeightInitStrategy(WeightInitStrategy.XAVIER);
        params.setWeightInitStrategy(WeightInitStrategy.XAVIER);
        assertThat(params.getWeightInitStrategy()).isEqualTo(WeightInitStrategy.XAVIER);

        params.setWeightInitStrategy(null);
        params.setWeightInitStrategy(null);
        assertThat(params.getWeightInitStrategy()).isNull();

        assertThat(params.getCustomParameter(BaseNeuronParameters.Keys.CUSTOM_WEIGHT_INIT_STRATEGY)).isNull();
    }

    @Test
    @DisplayName("Check defaults")
    void checkDefaults() {
        assertThat(NeuronParameters.Defaults.DEFAULT_ACTIVATION_FUNCTION)
                .isEqualTo(ActivationFunction.SIGMOID);
        assertThat(NeuronParameters.Defaults.DEFAULT_WEIGHT_INIT_STRATEGY)
                .isEqualTo(WeightInitStrategy.XAVIER);
        assertThat(NeuronParameters.FieldNames.ACTIVATION_FUNCTION).isNotNull();
        assertThat(NeuronParameters.FieldNames.WEIGHT_INIT_STRATEGY).isNotNull();
    }

    @Test
    @DisplayName("Copyable")
    void copyable() {
        BaseNeuronParameters original = new BaseNeuronParameters();
        original.setActivationFunction(ActivationFunction.CUSTOM);
        original.setWeightInitStrategy(WeightInitStrategy.CUSTOM);
        String myParameter = "MyParameter";
        original.setCustomParameter(myParameter, true);

        BaseNeuronParameters copy = new BaseNeuronParameters(original);
        assertThat(copy.getActivationFunction()).isEqualTo(original.getActivationFunction());
        assertThat(copy.getWeightInitStrategy()).isEqualTo(original.getWeightInitStrategy());
        assertThat(copy.getCustomParameters()).isNotNull().isNotEmpty().hasSize(1);
        assertThat(copy.getCustomParameter(myParameter)).isEqualTo(true);
    }
}