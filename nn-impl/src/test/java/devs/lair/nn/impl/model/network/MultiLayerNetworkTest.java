package devs.lair.nn.impl.model.network;

import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.impl.model.network.MultiLayerNetwork;
import devs.lair.nn.intefaces.enums.ActivationFunctionName;
import devs.lair.nn.intefaces.enums.LossFunction;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import devs.lair.nn.intefaces.model.LayerModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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
                .addLayer(new DenseLayer(5)).setActivationFunction(ActivationFunctionName.SIGMOID)
                .addLayer(new DenseLayer())
                .addLayers(List.of(new DenseLayer(1), new DenseLayer(2)))
                .setActivationFunction(ActivationFunctionName.CUSTOM)
                .setWeightInitStrategy(WeightInitStrategy.XAVIER);


        assertThat(network.getLayersCount()).isEqualTo(5);
        assertThat(network.getNeuronParameters().getActivationFunction()).isEqualTo(ActivationFunctionName.CUSTOM);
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
}