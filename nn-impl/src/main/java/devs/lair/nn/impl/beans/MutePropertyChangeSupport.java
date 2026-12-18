package devs.lair.nn.impl.beans;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeSupport;

public class MutePropertyChangeSupport extends PropertyChangeSupport {
    private boolean muted = false;

    public MutePropertyChangeSupport(Object sourceBean) {
        super(sourceBean);
    }

    public void mute() {
        muted = true;
    }

    public void unmute() {
        muted = false;
    }

    @Override
    public void firePropertyChange(PropertyChangeEvent event) {
        if (muted) {
            return;
        }

        super.firePropertyChange(event);
    }
}
