package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.IdeMainFrame;
import devs.lair.idenn.model.common.Disposable;
import devs.lair.idenn.ui.componets.bind.BindComponent;
import devs.lair.idenn.ui.componets.bind.BindContainer;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import devs.lair.nn.impl.model.intefaces.ObservableBean;
import org.jetbrains.annotations.NotNull;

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

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        //self first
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

    public void addObservableBean(@NotNull ObservableBean bean) {
        this.bean = bean;
        bean.addPropertyChangeListener(this);
    }

    public ObservableBean getBean() {
        return bean;
    }

    @Override
    public void propertyChange(@NotNull PropertyChangeEvent event) {
        if (event instanceof BindPropertyChangeEvent bindPropertyChangeEvent) {
            sync(bindPropertyChangeEvent);
        }
    }

    @Override
    public void dispose() {
        if (bean != null) {
            bean.removePropertyChangeListener(this);
        }
    }
}
