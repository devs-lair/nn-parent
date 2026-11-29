package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.impl.model.neurons.HistoricNeuron;
import devs.lair.nn.impl.model.neurons.TransparentNeuron;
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
}