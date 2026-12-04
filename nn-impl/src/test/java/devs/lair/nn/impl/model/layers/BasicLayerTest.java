package devs.lair.nn.impl.model.layers;

import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BasicLayerTest {

    @Test
    @DisplayName("Copyabale for all layers extend Basic Layer")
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
}