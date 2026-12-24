package devs.lair.nn.impl.factory;

import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.model.LayerModel;
import org.jetbrains.annotations.NotNull;

public class LayerFactory {

    private LayerFactory() {
        /* This utility class should not be instantiated */
    }

    public static LayerModel createLayer(@NotNull LayerType type) {
        return switch (type) {
            case INPUT -> new InputLayer();
            case OUTPUT -> new OutputLayer(0);
            case DENSE -> new DenseLayer();
        };
    }
}