package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.model.LayerParameters;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LayerParametersTest {

    @Test
    @DisplayName("Defaults")
    void defaults() {
        assertThat(LayerParameters.Defaults.DEFAULT_LOSS_FUNCTION).isNotNull();
    }
}
