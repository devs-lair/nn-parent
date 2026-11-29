package devs.lair.nn.impl.model.network;

import devs.lair.nn.impl.check.ItemCheckResult;
import devs.lair.nn.impl.check.ModelChecker;
import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.impl.model.network.MultiLayerNetwork;
import devs.lair.nn.impl.model.network.checks.NetworkEmptyCheck;
import devs.lair.nn.impl.model.network.checks.NetworkHasOutputLayerCheck;
import devs.lair.nn.intefaces.enums.LossFunction;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class NetworkChecksTest
{
    @Test
    void checkEmpty() {
        MultiLayerNetwork network = new MultiLayerNetwork();
        List<ItemCheckResult> checks = ModelChecker.check(network);

        ItemCheckResult emptyCheck = checks.stream()
                .filter(c -> c.getCheck() instanceof NetworkEmptyCheck).findFirst().orElse(null);

        ItemCheckResult outputLayerCheck = checks.stream()
                .filter(c -> c.getCheck() instanceof NetworkHasOutputLayerCheck).findFirst().orElse(null);

        assertThat(emptyCheck).isNotNull();
        assertThat(emptyCheck.isError()).isTrue();
        assertThat(outputLayerCheck).isNotNull();
        assertThat(outputLayerCheck.isError()).isTrue();

        network.addLayer(new DenseLayer());
        checks = ModelChecker.check(network);

        emptyCheck = checks.stream()
                .filter(c -> c.getCheck() instanceof NetworkEmptyCheck).findFirst().orElse(null);

        assertThat(emptyCheck).isNotNull();
        assertThat(emptyCheck.isOk()).isTrue();

        network.addLayer(new OutputLayer(LossFunction.MSE));
        NetworkHasOutputLayerCheck networkCheck = new NetworkHasOutputLayerCheck();

        ItemCheckResult itemCheckResult = networkCheck.runCheck(network);
        assertThat(itemCheckResult.isOk()).isTrue();
        assertThat(itemCheckResult.getCheck().getName()).isNotNull();
    }
}
