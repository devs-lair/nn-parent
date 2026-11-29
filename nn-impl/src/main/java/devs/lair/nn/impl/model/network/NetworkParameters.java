package devs.lair.nn.impl.model.network;

import org.jetbrains.annotations.Nullable;

public class NetworkParameters {
    private Integer seed;

    public @Nullable Integer getSeed() {
        return seed;
    }

    public void setSeed(@Nullable Integer seed) {
        this.seed = seed;
    }

    public interface Defaults {
        Integer DEFAULT_SEED = 42;
    }
}
