package devs.lair.nn.impl.model.network;

import devs.lair.nn.impl.check.ItemCheckResult;
import devs.lair.nn.impl.check.ModelChecker;
import devs.lair.nn.impl.model.layers.DenseLayer;
import devs.lair.nn.impl.model.layers.InputLayer;
import devs.lair.nn.impl.model.layers.OutputLayer;
import devs.lair.nn.impl.model.network.checks.NetworkEmptyCheck;
import devs.lair.nn.impl.model.network.checks.NetworkHasInputLayerCheck;
import devs.lair.nn.impl.model.network.checks.NetworkHasOutputLayerCheck;
import devs.lair.nn.impl.model.network.checks.NetworkSeedCheck;
import devs.lair.nn.intefaces.enums.LossFunction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NetworkChecksTest
{
    @Test
    void checkEmpyAndOutputLayer() {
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

    @Test
    @DisplayName("Seed is set?")
    void seedTest() {
        MultiLayerNetwork network = new MultiLayerNetwork();
        network.setSeed(null);
        List<ItemCheckResult> check = ModelChecker.check(network);
        ItemCheckResult itemCheckResult = check.stream()
                .filter(c -> c.getCheck() instanceof NetworkSeedCheck).findFirst().orElse(null);
        assertThat(itemCheckResult).isNotNull();
        assertThat(itemCheckResult.isInfo()).isTrue();
        assertThat(itemCheckResult.isOk()).isFalse();
        assertThat(itemCheckResult.isError()).isFalse();

        network.setSeed(101).setSeed(101);
        Integer seed = network.getSeed();
        assertThat(seed).isEqualTo(101);

        ItemCheckResult okCheck = new NetworkSeedCheck().runCheck(network);
        assertThat(okCheck.isOk()).isTrue();
        assertThat(okCheck.isInfo()).isFalse();
        assertThat(okCheck.getCheck().getName()).isNotNull();
    }

    @Test
    void inputLayerChecks() {
        MultiLayerNetwork network = new MultiLayerNetwork();
        List<ItemCheckResult> check = ModelChecker.check(network);
        ItemCheckResult itemCheckResult = check.stream()
                .filter(r -> r.getCheck() instanceof NetworkHasInputLayerCheck)
                .findFirst().orElse(null);

        assertThat(itemCheckResult).isNotNull();
        assertThat(itemCheckResult.isError()).isTrue();
        assertThat(network.hasInputLayer()).isFalse();
        assertThat(network.getInputLayer()).isNull();

        network.addLayer(new InputLayer(3));
        assertThat(network.hasInputLayer()).isTrue();
        assertThat(network.getInputLayer()).isNotNull();

        assertThrows(IllegalStateException.class, () -> network.addLayer(new InputLayer(3)));
        assertThrows(IllegalArgumentException.class, () -> network.setLayerAt(1, new InputLayer(3)));

        assertDoesNotThrow(() -> network.setLayerAt(0, new InputLayer()));

        NetworkHasInputLayerCheck networkHasInputLayerCheck = new NetworkHasInputLayerCheck();
        ItemCheckResult itemCheckResult1 = networkHasInputLayerCheck.runCheck(network);
        assertThat(itemCheckResult1.isOk()).isTrue();

        MultiLayerNetwork notEmptyNetwork = new MultiLayerNetwork().addLayer(new DenseLayer());
        ItemCheckResult itemCheckResult2 = networkHasInputLayerCheck.runCheck(notEmptyNetwork);
        assertThat(itemCheckResult2.isError()).isTrue();
        assertThat(notEmptyNetwork.hasInputLayer()).isFalse();
        assertThat(notEmptyNetwork.getInputLayer()).isNull();

    }
}
