package devs.lair.nn.impl.model.layers;

import devs.lair.nn.impl.model.network.MultiLayerNetwork;
import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BasicLayerTest {

    @Test
    @DisplayName("Copyable for all layers extend Basic Layer")
    void copyable() {
        DenseLayer denseLayer = new DenseLayer();
        denseLayer.setWeightInitStrategy(WeightInitStrategy.CUSTOM);

        DenseLayer copyDense = denseLayer.copy();
        assertThat(copyDense.getNeuronParameters()
                .getWeightInitStrategy()).isEqualTo(WeightInitStrategy.CUSTOM);

        InputLayer inputLayer = new InputLayer(3);
        InputLayer copyInputLayer = inputLayer.copy();
        assertThat(copyInputLayer.getNeuronsCount()).isEqualTo(inputLayer.getNeuronsCount());

        OutputLayer outputLayer = new OutputLayer(1);
        OutputLayer copy = outputLayer.copy();
        assertThat(copy.getLossFunction()).isEqualTo(outputLayer.getLossFunction());
    }

    @Test
    void neuronParamsTest() {
        BasicLayer basicLayer = new BasicLayer(LayerType.DENSE);
        assertThat(basicLayer.getWeightInitStrategy()).isNull();
        assertThat(basicLayer.getActivationFunction()).isNull();

        MultiLayerNetwork network = new MultiLayerNetwork();
        assertThat(network.getWeightInitStrategy()).isNotNull();
        assertThat(network.getActivationFunction()).isNotNull();

        assertThrows(IllegalArgumentException.class, () -> network.setActivationFunction(null));
        assertThrows(IllegalArgumentException.class, () -> network.setWeightInitStrategy(null));

        network.addLayer(basicLayer);

        assertThat(basicLayer.getWeightInitStrategy()).isEqualTo(network.getWeightInitStrategy());
        assertThat(basicLayer.getActivationFunction()).isEqualTo(network.getActivationFunction());

        assertThat(basicLayer.getNeuronParameters().getWeightInitStrategy()).isNull();
        assertThat(basicLayer.getNeuronParameters().getActivationFunction()).isNull();

        basicLayer.setActivationFunction(ActivationFunction.CUSTOM);
        basicLayer.setWeightInitStrategy(WeightInitStrategy.CUSTOM);

        assertThat(basicLayer.getActivationFunction()).isEqualTo(ActivationFunction.CUSTOM);
        assertThat(basicLayer.getWeightInitStrategy()).isEqualTo(WeightInitStrategy.CUSTOM);
    }

    @Test
    void observable() {
        BasicLayer basicLayer = new BasicLayer(LayerType.DENSE);

        Counter counter = new Counter();
        basicLayer.addPropertyChangeListener(counter);

        basicLayer.setActivationFunction(ActivationFunction.CUSTOM);
        basicLayer.setWeightInitStrategy(WeightInitStrategy.CUSTOM);

        assertThat(counter.getCounter()).isEqualTo(2);
        basicLayer.removePropertyChangeListener(counter);
    }


    private static class Counter implements PropertyChangeListener {
        public int counter = 0;
        @Override
        public void propertyChange(PropertyChangeEvent evt) {
            counter++;
        }

        public int getCounter() {
            return counter;
        }
    }
}
