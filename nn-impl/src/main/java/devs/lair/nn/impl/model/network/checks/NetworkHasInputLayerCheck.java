package devs.lair.nn.impl.model.network.checks;

import devs.lair.nn.impl.check.CriticalCheck;
import devs.lair.nn.impl.check.ItemCheckResult;
import devs.lair.nn.impl.check.ItemCheckResultLevel;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.model.NetworkModel;
import org.jetbrains.annotations.NotNull;

public class NetworkHasInputLayerCheck extends CriticalCheck<NetworkModel> {

    @Override
    public @NotNull ItemCheckResult runCheck(@NotNull NetworkModel network) {
        if (network.getLayers().isEmpty()) {
            return new ItemCheckResult(this, network, ItemCheckResultLevel.ERROR,
                    network + " is empty, no layers");
        }

        long count = network.getLayers().stream()
                .filter(layer -> layer.getType() == LayerType.INPUT).count();

        if (count == 0) {
            return new ItemCheckResult(this, network, ItemCheckResultLevel.ERROR,
                    network + " has not Input layer");
        }

        //Unhappened
        if (count == 1 && network.getLayers().getFirst().getType() != LayerType.INPUT) {
            return new ItemCheckResult(this, network, ItemCheckResultLevel.ERROR,
                    network + " has Input layer not first");
        }

        //Unhappened
        if (count > 1) {
            return new ItemCheckResult(this, network, ItemCheckResultLevel.ERROR,
                    network + " has more one Input layer");
        }

        return new ItemCheckResult(this, network, ItemCheckResultLevel.OK,
                network + " has Input layer at first");
    }

    @Override
    public @NotNull String getName() {
        return "Has Network Input layer at first?";
    }

    @Override
    public @NotNull Class<NetworkModel> getCheckClass() {
        return NetworkModel.class;
    }
}
