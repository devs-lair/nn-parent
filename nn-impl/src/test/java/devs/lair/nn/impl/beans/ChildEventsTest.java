package devs.lair.nn.impl.beans;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ChildEventsTest {

    @Test
    void childList() {
        List<Integer> integers = List.of(1, 2);
        ChildListAddedEvent childListAddedEvent = new ChildListAddedEvent(this, 0, integers);
        assertThat(childListAddedEvent.getAddedChildren()).isEqualTo(integers);
    }

    @Test
    void set() {
        Object o = new Object();
        ChildSetEvent childSetEvent = new ChildSetEvent(this, 5, o);
        assertThat(childSetEvent.getReplacedElement()).isEqualTo(o);
    }
    
    @Test
    void move() {
        ChildMovedEvent childMovedEvent = new ChildMovedEvent(this, 2, 4);
        assertThat(childMovedEvent.getFromIndex()).isEqualTo(2);
        assertThat(childMovedEvent.getToIndex()).isEqualTo(4);
    }
}
