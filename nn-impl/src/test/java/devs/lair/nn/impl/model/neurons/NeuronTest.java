package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.network.MultiLayerNetwork;
import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NeuronTest {

    @Test
    @DisplayName("Transparent neuron test")
    void transparentNeuron() {
        TransparentNeuron transparentNeuron = TransparentNeuron.INSTANCE;

        assertThat(transparentNeuron.isEnabled()).isTrue();
        assertThrows(UnsupportedOperationException.class, () -> transparentNeuron.setEnabled(false));
    }

    @Test
    @DisplayName("Historic neuron")
    void historicNeuron() {
        HistoricNeuron historicNeuron = new HistoricNeuron();
        assertThat(historicNeuron.isHoldHistory()).isTrue();

        historicNeuron.setHoldHistory(false);
        assertThat(historicNeuron.isHoldHistory()).isFalse();
    }

    @Test
    @DisplayName("Copyable")
    void copyable() {
        SimpleNeuron neuron = new SimpleNeuron();
        neuron
                .setActivationFunction(ActivationFunction.CUSTOM)
                .setWeightInitStrategy(WeightInitStrategy.CUSTOM);


        SimpleNeuron copy = neuron.copy();
        assertThat(copy.getActivationFunction()).isEqualTo(ActivationFunction.CUSTOM);
        assertThat(copy.getWeightInitStrategy()).isEqualTo(WeightInitStrategy.CUSTOM);
        assertThat(copy.getType()).isEqualTo(neuron.getType());

        TransparentNeuron original = TransparentNeuron.INSTANCE;
        TransparentNeuron copy1 = original.copy();
        assertThat(original).isEqualTo(copy1);

        HistoricNeuron historicNeuron = new HistoricNeuron();
        historicNeuron.setHoldHistory(false);

        HistoricNeuron copy2 = historicNeuron.copy();
        assertThat(copy2.isHoldHistory()).isFalse();
    }

    @Test
    void paramsInheritTest() {
        SimpleNeuron neuron = new SimpleNeuron();
        DenseLayer layer = new DenseLayer();

        assertThat(neuron.getWeightInitStrategy()).isNull();
        assertThat(neuron.getActivationFunction()).isNull();

        MultiLayerNetwork network = new MultiLayerNetwork();
        network.addLayer(layer.addNeuron(neuron));

        assertThat(neuron.getActivationFunction()).isEqualTo(network.getActivationFunction());
        assertThat(neuron.getWeightInitStrategy()).isEqualTo(network.getWeightInitStrategy());

        network.setWeightInitStrategy(WeightInitStrategy.CUSTOM)
                .setActivationFunction(ActivationFunction.CUSTOM);

        assertThat(neuron.getActivationFunction()).isEqualTo(network.getActivationFunction());
        assertThat(neuron.getWeightInitStrategy()).isEqualTo(network.getWeightInitStrategy());

        layer.setWeightInitStrategy(WeightInitStrategy.XAVIER)
                .setActivationFunction(ActivationFunction.SIGMOID);

        assertThat(neuron.getActivationFunction()).isEqualTo(layer.getActivationFunction());
        assertThat(neuron.getWeightInitStrategy()).isEqualTo(layer.getWeightInitStrategy());

        neuron.setActivationFunction(ActivationFunction.STEP)
                .setWeightInitStrategy(WeightInitStrategy.CUSTOM);

        assertThat(neuron.getActivationFunction()).isEqualTo(ActivationFunction.STEP);
        assertThat(neuron.getWeightInitStrategy()).isEqualTo(WeightInitStrategy.CUSTOM);
    }

}