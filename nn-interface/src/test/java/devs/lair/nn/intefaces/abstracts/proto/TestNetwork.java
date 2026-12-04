package devs.lair.nn.intefaces.abstracts.proto;

import devs.lair.nn.intefaces.abstracts.AbstractNetworkModel;
import devs.lair.nn.intefaces.enums.NetworkType;
import devs.lair.nn.intefaces.item.Copyable;
import org.jetbrains.annotations.NotNull;

public class TestNetwork extends AbstractNetworkModel implements Copyable<TestNetwork> {

    public TestNetwork() {
        super(NetworkType.MULTILAYER);
    }

    public TestNetwork(@NotNull TestNetwork other) {
        super(other);
    }

    @Override
    public @NotNull TestNetwork copy() {
        return new TestNetwork(this);
    }
}
