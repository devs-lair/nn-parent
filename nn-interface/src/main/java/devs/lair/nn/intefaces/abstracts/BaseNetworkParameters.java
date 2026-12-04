package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.model.NetworkParameters;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BaseNetworkParameters implements NetworkParameters {
    private Integer seed;

    public BaseNetworkParameters() {
    }

    public BaseNetworkParameters(@NotNull BaseNetworkParameters other) {
        this.seed = other.getSeed();
    }

    @Override
    public @Nullable Integer getSeed() {
        return seed;
    }

    @Override
    public @NotNull NetworkParameters setSeed(@Nullable Integer seed) {
        this.seed = seed;
        return this;
    }
}
