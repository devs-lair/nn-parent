package devs.lair.nn.impl.model.layers;

import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.intefaces.enums.NeuronType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class InputLayerTest {

    @Test
    @DisplayName("Create input layer")
    void create() {
        InputLayer inputLayer = new InputLayer();
        assertThat(inputLayer.getNeuronsCount()).isZero();

        InputLayer inputlayer1 = new InputLayer(3);
        assertThat(inputlayer1.getNeuronsCount()).isEqualTo(3);
        assertThat(inputlayer1.getNeurons().stream()
                .filter(n->n.getType() == NeuronType.TRANSPARENT).count()).isEqualTo(3);

        InputLayer inputLayer2 = new InputLayer(3, NeuronType.HISTORIC);
        assertThat(inputLayer2.getNeuronsCount()).isEqualTo(3);
        assertThat(inputLayer2.getNeurons().stream()
                .filter(n->n.getType() == NeuronType.HISTORIC).count()).isEqualTo(3);
    }
}
