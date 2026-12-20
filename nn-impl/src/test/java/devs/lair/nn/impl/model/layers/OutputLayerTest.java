package devs.lair.nn.impl.model.layers;

import devs.lair.nn.intefaces.enums.LossFunction;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.model.LayerParameters;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class OutputLayerTest {

    @Test
    @DisplayName("Create layer")
    void create() {
        OutputLayer outputLayer = new OutputLayer(LossFunction.MSE);

        assertThat(outputLayer.getLossFunction()).isEqualTo(LossFunction.MSE);

        //set another
        outputLayer.setLossFunction(LossFunction.MSE);
        assertThat(outputLayer.getLossFunction()).isEqualTo(LossFunction.MSE);

        OutputLayer outputLayer1 = new OutputLayer(3, LossFunction.MSE);
        assertThat(outputLayer1.getNeuronsCount()).isEqualTo(3);
        assertThat(outputLayer1.getNeurons().stream()
                .filter(n->n.getType() == NeuronType.SIMPLE).count()).isEqualTo(3);

        OutputLayer outputLayer2 = new OutputLayer(3, NeuronType.HISTORIC, LossFunction.MSE);
        assertThat(outputLayer2.getNeuronsCount()).isEqualTo(3);
        assertThat(outputLayer2.getNeurons().stream()
                .filter(n->n.getType() == NeuronType.HISTORIC).count()).isEqualTo(3);

        OutputLayer outputLayer3 = new OutputLayer(3);
        assertThat(outputLayer3.getLossFunction()).isEqualTo(LayerParameters.Defaults.DEFAULT_LOSS_FUNCTION);
    }
}
