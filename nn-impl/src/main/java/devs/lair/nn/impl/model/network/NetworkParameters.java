package devs.lair.nn.impl.model.network;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class NetworkParameters implements NetworkParametersHolder {
    private Integer seed;

    public @Nullable Integer getSeed() {
        return seed;
    }

    public void setSeed(@Nullable Integer seed) {
        this.seed = seed;
    }

    @Override
    public @NotNull NetworkParameters getNetworkParameters() {
        return this;
    }


    public interface Defaults {
        Integer DEFAULT_SEED = 42;
    }
}
