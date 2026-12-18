package devs.lair.nn.impl;

import devs.lair.nn.impl.annotations.UiGroup;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CoverageTest {

    @Test
    void bindStatic() {
        assertThat(UiGroup.GroupType.values()).isNotNull().isNotEmpty();
    }

    @Test
    void bindEvents() {
        String propertyName = "propertyName";

        BindPropertyChangeEvent event = new BindPropertyChangeEvent(this, propertyName, null, null);
        assertThat(event.getSource()).isEqualTo(this);
        assertThat(event.getPropertyName()).isEqualTo(propertyName);
        assertThat(event.getNewValue()).isNull();
        assertThat(event.getOldValue()).isNull();
        assertThat(event.isPromoteToChildren()).isFalse();
        assertThat(event.isPromoteToParent()).isFalse();

        event.setPromoteToChildren(true);
        event.setPromoteToParent(true);

        assertThat(event.isPromoteToChildren()).isTrue();
        assertThat(event.isPromoteToParent()).isTrue();
    }
}
