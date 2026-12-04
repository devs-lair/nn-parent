package devs.lair.nn.intefaces.model;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface NetworkParameters extends NetworkParametersHolder {
    @Nullable Integer getSeed();

    @NotNull NetworkParameters setSeed(@Nullable Integer seed);

    @Override
    default @NotNull NetworkParameters getNetworkParameters() {
        return this;
    }

    interface Defaults {
        Integer DEFAULT_SEED = 42;
    }
}
