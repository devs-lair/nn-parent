package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.IdeMainFrame;
import devs.lair.idenn.services.Disposable;
import devs.lair.idenn.ui.componets.bind.BindComponent;
import devs.lair.idenn.ui.componets.bind.BindContainer;
import devs.lair.nn.impl.beans.*;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;

public class BindPanel extends JPanel implements BindContainer, Disposable {
    //TODO or list of ?
    private ObservableBean bean;

    public BindPanel(@NotNull LayoutManager layoutManager) {
        setLayout(layoutManager);
    }

    public BindPanel() {
        super();
    }

    public void addBean(@NotNull ObservableBean bean) {
        this.bean = bean;
        bean.addPropertyChangeListener(this);
    }

    public @Nullable ObservableBean getBean() {
        return bean;
    }

    @Override
    public void propertyChange(@NotNull PropertyChangeEvent event) {
        if (event instanceof StructureChangedEvent structureChangedEvent && (bean != null && bean == event.getSource())) {
            switch (structureChangedEvent) {
                case ChildAddedEvent childAddedEvent -> onChildAdded(childAddedEvent);
                case ChildRemovedEvent childRemovedEvent -> onChildRemoved(childRemovedEvent);
                case ChildMovedEvent childMovedEvent -> onChildMoved(childMovedEvent);
                case ChildSetEvent childSetEvent -> onChildSet(childSetEvent);
                case ChildListAddedEvent childListAddedEvent -> onChildListAdded(childListAddedEvent);
                default -> throw new IllegalStateException("Unexpected event type");

                // why, StructureChangedEvent is sealed
            }
        }

        if (event instanceof BindPropertyChangeEvent bindPropertyChangeEvent) {
            sync(bindPropertyChangeEvent);
        }
    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        for (int i = 0; i < getComponentCount(); i++) {
            Component component = getComponent(i);
            if (component instanceof BindComponent bindComponent) {
                bindComponent.sync(event);
            }

            if (component instanceof BindContainer bindContainer) {
                bindContainer.sync(event);
            }
        }

        if (event.isPromoteToParent()) {
            promoteEventToParent(event);
        }
    }

    private void promoteEventToParent(@NotNull BindPropertyChangeEvent event) {
        Container parent = getParent();
        while (!(parent instanceof IdeMainFrame)) {
            for (int i = 0; i < parent.getComponentCount(); i++) {
                Component component = parent.getComponent(i);
                if (component instanceof BindContainer bindContainer) {
                    bindContainer.sync(event);
                }
            }
            parent = parent.getParent();
        }
    }

    @Override
    public void dispose() {
        if (bean != null) {
            bean.removePropertyChangeListener(this);
        }
    }
}
