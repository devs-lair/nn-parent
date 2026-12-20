package devs.lair.nn.impl.factory;

import devs.lair.nn.impl.model.neurons.HistoricNeuron;
import devs.lair.nn.impl.model.neurons.InputNeuron;
import devs.lair.nn.impl.model.neurons.SimpleNeuron;
import devs.lair.nn.impl.model.neurons.TransparentNeuron;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.jetbrains.annotations.NotNull;

public class NeuronFactory {

    private NeuronFactory() {
        /* This utility class should not be instantiated */
    }

    public static @NotNull NeuronModel createNeuron(@NotNull NeuronType type) {
        return switch (type) {
            case SIMPLE -> new SimpleNeuron();
            case HISTORIC -> new HistoricNeuron();
            case TRANSPARENT -> TransparentNeuron.INSTANCE;
            case INPUT -> new InputNeuron();
        };
    }
}
