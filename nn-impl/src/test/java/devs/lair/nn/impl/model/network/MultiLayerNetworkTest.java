package devs.lair.nn.impl.model.network;

import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.LossFunction;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NetworkParameters;
import devs.lair.nn.intefaces.model.NeuronParameters;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MultiLayerNetworkTest {

    @Test
    @DisplayName("Create")
    void create() {
        MultiLayerNetwork network = new MultiLayerNetwork()
                .addLayer(new DenseLayer(3).setWeightInitStrategy(WeightInitStrategy.XAVIER))
                .addLayer(new DenseLayer(5)).setActivationFunction(ActivationFunction.SIGMOID)
                .addLayer(new DenseLayer())
                .addLayers(List.of(new DenseLayer(1), new DenseLayer(2)))
                .setActivationFunction(ActivationFunction.CUSTOM)
                .setWeightInitStrategy(WeightInitStrategy.XAVIER);


        assertThat(network.getLayersCount()).isEqualTo(5);
        assertThat(network.getNeuronParameters().getActivationFunction()).isEqualTo(ActivationFunction.CUSTOM);
        assertThat(network.getNeuronParameters().getWeightInitStrategy()).isEqualTo(WeightInitStrategy.XAVIER);

        LayerModel emptyLayer = network.getLayerAt(2);
        assertThat(emptyLayer.getNeurons()).isEmpty();
    }

    @Test
    @DisplayName("Output Layer Test")
    void outputLayer() {
        MultiLayerNetwork network = new MultiLayerNetwork();
        assertThat(network.hasOutputLayer()).isFalse();
        assertThat(network.getOutputLayer()).isNull();

        OutputLayer outputLayer = new OutputLayer(LossFunction.MSE);
        network
                .addLayer(new DenseLayer())
                .addLayer(outputLayer);

        assertThat(network.hasOutputLayer()).isTrue();
        assertThat(network.getOutputLayer()).isNotNull();

        assertThrows(IllegalStateException.class,
                () -> network.addLayer(new DenseLayer()));

        assertDoesNotThrow(() -> network.setLayerAt(0, new DenseLayer()));

        assertThrows(IllegalArgumentException.class, () ->
                network.setLayerAt(9, new OutputLayer(LossFunction.MSE)));

        assertDoesNotThrow(()-> network.setLayerAt(1, new OutputLayer(LossFunction.MSE)));
    }

    @Test
    void copyable() {
        MultiLayerNetwork network = new MultiLayerNetwork();
        network.setName("MyNetwork").setSeed(101).setWeightInitStrategy(WeightInitStrategy.CUSTOM);
        network.addLayers(List.of(new DenseLayer(4), new DenseLayer(5)));

        MultiLayerNetwork copy = network.copy();
        assertThat(copy.getSeed()).isEqualTo(101);
        assertThat(copy.getName()).isEqualTo(network.getName());
        assertThat(copy.getNeuronParameters().getWeightInitStrategy()).isEqualTo(WeightInitStrategy.CUSTOM);
        assertThat(copy.getLayersCount()).isEqualTo(network.getLayersCount());
        assertThat(copy.getLayerAt(0).getNeuronsCount()).isEqualTo(network.getLayerAt(0).getNeuronsCount());
    }

    @Test
    void observable() {
        MultiLayerNetwork network = new MultiLayerNetwork();

        Counter counter = new Counter();
        network.addPropertyChangeListener(counter);

        network.setActivationFunction(ActivationFunction.CUSTOM);
        network.setWeightInitStrategy(WeightInitStrategy.CUSTOM);
        String myName = "myName";
        network.setName(myName);

        assertThat(counter.getCounter()).isEqualTo(3);
        network.removePropertyChangeListener(counter);

        network.setName(myName);
        assertThat(counter.getCounter()).isEqualTo(3);
    }

    @Test
    void coverage() {
        MultiLayerNetwork network = new MultiLayerNetwork();
        NeuronParameters neuronParameters = network.getNeuronParameters();
        NetworkParameters networkParameters = network.getNetworkParameters();

        assertThat(neuronParameters).isNotNull();
        assertThat(networkParameters).isNotNull();

        neuronParameters.setWeightInitStrategy(null);
        networkParameters.setSeed(null);

        assertThat(network.getWeightInitStrategy()).isNotNull();
        assertThat(network.getSeed()).isNotNull();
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