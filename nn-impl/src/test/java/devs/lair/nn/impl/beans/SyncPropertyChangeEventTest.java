package devs.lair.nn.impl.beans;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SyncPropertyChangeEventTest {
    @Test
    void create() {
        SyncPropertyChangeEvent event = new SyncPropertyChangeEvent(this);
        assertThat(event.getSource()).isEqualTo(this);
    }
}