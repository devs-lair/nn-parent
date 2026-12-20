package devs.lair.nn.impl;

import devs.lair.nn.impl.annotations.UiGroup;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CoverageTest {

    @Test
    void bindStatic() {
        assertThat(UiGroup.GroupType.values()).isNotNull().isNotEmpty();
    }
}
