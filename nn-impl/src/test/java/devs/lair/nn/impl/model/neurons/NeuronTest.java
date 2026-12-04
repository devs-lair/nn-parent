package devs.lair.nn.impl.model.neurons;

import devs.lair.nn.intefaces.enums.ActivationFunction;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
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

    @Test
    @DisplayName("Copyable")
    void copyable() {
        BasicNeuron neuron = new BasicNeuron();
        neuron
                .setActivationFunction(ActivationFunction.CUSTOM)
                .setWeightInitStrategy(WeightInitStrategy.CUSTOM);

        BasicNeuron copy = neuron.copy();
        assertThat(copy.getActivationFunction()).isEqualTo(ActivationFunction.CUSTOM);
        assertThat(copy.getWeightInitStrategy()).isEqualTo(WeightInitStrategy.CUSTOM);
        assertThat(copy.getType()).isEqualTo(neuron.getType());

        TransparentNeuron original = TransparentNeuron.INSTANCE;
        TransparentNeuron copy1 = original.copy();
        assertThat(original).isEqualTo(copy1);

        HistoricNeuron historicNeuron = new HistoricNeuron();
        historicNeuron.setHoldHistory(false);

        HistoricNeuron copy2 = historicNeuron.copy();
        assertThat(copy2.isHoldHistory()).isFalse();
    }
}