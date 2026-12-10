package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.model.NetworkParameters;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BaseNetworkParametersTest {

    @Test
    @DisplayName("Create instance and copy")
    void create() {
        assertThat(NetworkParameters.Defaults.DEFAULT_SEED).isEqualTo(42);

        BaseNetworkParameters original = new BaseNetworkParameters();
        assertThat(original.getSeed()).isNull();

        original.setSeed(101).setSeed(101);

        assertThat(original.getSeed()).isEqualTo(101);

        BaseNetworkParameters copy = new BaseNetworkParameters(original);
        assertThat(copy.getSeed()).isEqualTo(original.getSeed());
    }

    @Test
    @DisplayName("Init by defaults")
    void defaultsInit() {
        BaseNetworkParameters networkParameters = new BaseNetworkParameters(true);
        assertThat(networkParameters.getSeed()).isEqualTo(NetworkParameters.Defaults.DEFAULT_SEED);
        assertThat(networkParameters.getNetworkParameters()).isEqualTo(networkParameters);

        BaseNetworkParameters notDefaults = new BaseNetworkParameters(false);
        assertThat(notDefaults.getSeed()).isNull();
    }
}