package devs.lair.nn.impl.model.network;

import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.layers.InputLayer;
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

    @Test
    @DisplayName("Move up layer")
    void moveUp() {
        MultiLayerNetwork network = new MultiLayerNetwork();
        DenseLayer denseLayer1 = new DenseLayer();

        assertThrows(IllegalArgumentException.class, () -> network.moveLayerUp(denseLayer1));

        network.addLayer(denseLayer1);
        assertThrows(IllegalArgumentException.class, () -> network.moveLayerUp(denseLayer1));

        DenseLayer denseLayer2 = new DenseLayer();
        DenseLayer denseLayer3 = new DenseLayer();
        network.addLayer(denseLayer2);
        network.addLayer(denseLayer3);

        network.moveLayerUp(denseLayer2);

        assertThat(network.getLayerAt(0)).isEqualTo(denseLayer2);
        assertThat(network.getLayerAt(1)).isEqualTo(denseLayer1);
        assertThat(network.getLayerAt(2)).isEqualTo(denseLayer3);

        OutputLayer outputLayer = new OutputLayer(3);
        network.addLayer(outputLayer);
        assertThrows(IllegalArgumentException.class, () -> network.moveLayerUp(outputLayer));

        InputLayer inputLayer = new InputLayer();
        network.addLayerAt(0, inputLayer);
        assertThrows(IllegalArgumentException.class, () -> network.moveLayerUp(inputLayer));
    }

    @Test
    @DisplayName("Move down layer")
    void moveDown() {
        MultiLayerNetwork network = new MultiLayerNetwork();
        DenseLayer denseLayer1 = new DenseLayer();

        assertThrows(IllegalArgumentException.class, () -> network.moveLayerDown(denseLayer1));

        network.addLayer(denseLayer1);
        assertThrows(IllegalArgumentException.class, () -> network.moveLayerDown(denseLayer1));

        DenseLayer denseLayer2 = new DenseLayer();
        DenseLayer denseLayer3 = new DenseLayer();
        network.addLayer(denseLayer2);
        network.addLayer(denseLayer3);

        network.moveLayerDown(denseLayer2);

        assertThat(network.getLayerAt(0)).isEqualTo(denseLayer1);
        assertThat(network.getLayerAt(1)).isEqualTo(denseLayer3);
        assertThat(network.getLayerAt(2)).isEqualTo(denseLayer2);

        OutputLayer outputLayer = new OutputLayer(3);
        network.addLayer(outputLayer);
        assertThrows(IllegalArgumentException.class, () -> network.moveLayerDown(outputLayer));
        assertThrows(IllegalArgumentException.class, () -> network.moveLayerDown(denseLayer2));

        InputLayer inputLayer = new InputLayer();
        network.addLayerAt(0, inputLayer);
        assertThrows(IllegalArgumentException.class, () -> network.moveLayerDown(inputLayer));
    }

    @Test
    void removeLayer() {
        MultiLayerNetwork network = new MultiLayerNetwork().addLayers(List.of(new DenseLayer(), new DenseLayer()));
        network.removeLayer(network.getLayerAt(0));

        assertThat(network.getLayersCount()).isEqualTo(1);
    }
}