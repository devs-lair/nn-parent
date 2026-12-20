package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.intefaces.enums.NeuronType;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InputNeuronTest {

    @Test
    void create() {
        InputNeuron inputNeuron = new InputNeuron();
        assertThat(inputNeuron.isEnabled()).isTrue();
        assertThat(inputNeuron.isHoldHistory()).isFalse();
        assertThat(inputNeuron.getParent()).isNull();
        assertThat(inputNeuron.getType()).isEqualTo(NeuronType.INPUT);

        inputNeuron.setHoldHistory(true);
        inputNeuron.setEnabled(false).setEnabled(false).setHoldHistory(true);

        InputNeuron copy = inputNeuron.copy();
        assertThat(copy.isHoldHistory()).isEqualTo(inputNeuron.isHoldHistory());
        assertThat(copy.isEnabled()).isEqualTo(inputNeuron.isEnabled());
    }

    @Test
    void parentSet() {
        InputLayer inputLayer = new InputLayer();
        DenseLayer denseLayer = new DenseLayer();

        InputNeuron inputNeuron = new InputNeuron();
        assertThrows(IllegalArgumentException.class, () -> inputNeuron.setParent(denseLayer));

        inputLayer.addNeuron(inputNeuron);
        assertThat(inputNeuron.getParent()).isEqualTo(inputLayer);
        
        inputNeuron.setParent(inputLayer);
        
        InputLayer inputLayer2 = new InputLayer();
        inputNeuron.setParent(inputLayer2);
        assertThat(inputNeuron.getParent()).isEqualTo(inputLayer2);
    }
}