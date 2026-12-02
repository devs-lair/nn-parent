package devs.lair.nn.intefaces.model;

import devs.lair.nn.intefaces.enums.LossFunction;

public interface LayerParameters {
    interface Defaults {
        LossFunction DEFAULT_LOSS_FUNCTION = LossFunction.MSE;
    }
}
