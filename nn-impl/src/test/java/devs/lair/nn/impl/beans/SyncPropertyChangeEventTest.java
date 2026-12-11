package devs.lair.nn.impl.beans;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SyncPropertyChangeEventTest {
    @Test
    void create() {
        String property = "property";
        SyncPropertyChangeEvent event = new SyncPropertyChangeEvent(this, property, null, null);
        assertThat(event.getSource()).isEqualTo(this);
        assertThat(event.getPropertyName()).isEqualTo(property);
    }
}