package devs.lair.nn.impl.model.network.checks;

import devs.lair.nn.impl.check.ItemCheckResult;
import devs.lair.nn.impl.check.ItemCheckResultLevel;
import devs.lair.nn.impl.check.PedanticCheck;
import devs.lair.nn.impl.model.network.NetworkParameters;
import devs.lair.nn.impl.model.network.NetworkParametersHolder;
import org.jetbrains.annotations.NotNull;

public class NetworkSeedCheck extends PedanticCheck<NetworkParametersHolder> {

    @Override
    public @NotNull ItemCheckResult runCheck(@NotNull NetworkParametersHolder holder) {
        if (holder.getNetworkParameters().getSeed() == null) {
            return new ItemCheckResult(this, holder, ItemCheckResultLevel.INFO,
                    "Seed not set in " + holder + ", wile be use default value = "
                            + NetworkParameters.Defaults.DEFAULT_SEED);
        }

        return new ItemCheckResult(this, holder, ItemCheckResultLevel.OK,
                "Seed is set, value = " + holder.getNetworkParameters().getSeed());
    }

    @Override
    public @NotNull String getName() {
        return "Is Seed set?";
    }

    @Override
    public @NotNull Class<NetworkParametersHolder> getCheckClass() {
        return NetworkParametersHolder.class;
    }
}