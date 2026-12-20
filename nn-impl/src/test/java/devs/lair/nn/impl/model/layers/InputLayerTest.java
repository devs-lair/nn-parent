package devs.lair.nn.impl.model.layers;

import devs.lair.nn.impl.model.neurons.SimpleNeuron;
import devs.lair.nn.intefaces.enums.NeuronType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class InputLayerTest {

    @Test
    @DisplayName("Create input layer")
    void create() {
        InputLayer inputLayer = new InputLayer();
        assertThat(inputLayer.getNeuronsCount()).isZero();

        InputLayer inputlayer1 = new InputLayer(3);
        assertThat(inputlayer1.getNeuronsCount()).isEqualTo(3);
        assertThat(inputlayer1.getNeurons().stream()
                .filter(n->n.getType() == NeuronType.INPUT).count()).isEqualTo(3);

        assertThrows(IllegalArgumentException.class, () -> inputLayer.addNeuron(new SimpleNeuron()));

    }
}
