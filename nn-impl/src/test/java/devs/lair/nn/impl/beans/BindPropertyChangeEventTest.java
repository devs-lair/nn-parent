package devs.lair.nn.impl.beans;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BindPropertyChangeEventTest {

    @Test
    void bindEvents() {
        String propertyName = "propertyName";
        String propertyName1 = "propertyName1";
        String propertyName2 = "propertyName2";

        BindPropertyChangeEvent event = new BindPropertyChangeEvent(this, propertyName, null, null);
        assertThat(event.getSource()).isEqualTo(this);
        assertThat(event.getPropertyName()).isEqualTo(propertyName);
        assertThat(event.getNewValue()).isNull();
        assertThat(event.getOldValue()).isNull();
        assertThat(event.isPromoteToChildren()).isTrue();
        assertThat(event.isPromoteToParent()).isFalse();
        assertThat(event.getSyncFields()).hasSize(1);
        assertThat(event.getSyncFields().getFirst()).isEqualTo(propertyName);

        event.setPromoteToChildren(true);
        event.setPromoteToParent(true);
        event.addDependField(propertyName1);
        event.addDependField(propertyName2);

        assertThat(event.isPromoteToChildren()).isTrue();
        assertThat(event.isPromoteToParent()).isTrue();
        assertThat(event.getSyncFields()).hasSize(3);
    }

    @Test
    void structureEventTest() {
        StructureChangedEvent structureChangedEvent = new StructureChangedEvent(this, 5);
        assertThat(structureChangedEvent.getSource()).isEqualTo(this);
        assertThat(structureChangedEvent.getIndex()).isEqualTo(5);
        assertThat(structureChangedEvent.getOldValue()).isNull();
        assertThat(structureChangedEvent.getNewValue()).isNull();

        StructureChangedEvent structureChangedEvent2 = new StructureChangedEvent(this);
        assertThat(structureChangedEvent2.getIndex()).isEqualTo(-1);
    }
}