package devs.lair.idenn.ui.maincontent;

import devs.lair.idenn.ui.componets.tabs.CloseableTabComponent;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;

//TODO need remove hover on tab
public class MainTabs extends JTabbedPane {

    public void open(@NotNull HasTabComponent view) {
        if (!isOpen(view)) {
            add(view);
        }

        focusOn(view);
    }

    public void add(@NotNull HasTabComponent view) {
        add(view.getComponent());
        setTabComponentAt(indexOf(view), new CloseableTabComponent(view, () -> close(view)));
    }

    public void focusOn(@NotNull HasTabComponent view) {
        setSelectedIndex(indexOf(view));
    }

    public int indexOf(@NotNull HasTabComponent view) {
        return indexOfComponent(view.getComponent());
    }

    private boolean isOpen(@NotNull HasTabComponent view) {
        return indexOf(view) >= 0;
    }

    public void onRename(@NotNull HasTabComponent view) {
        if (isOpen(view)) {
            Component tabComponentAt = getTabComponentAt(indexOf(view));
            if (tabComponentAt instanceof CloseableTabComponent tabComponent) {
                tabComponent.setTitle(view.getTabTitle());
            }
        }
    }

    public void close(@NotNull HasTabComponent view) {
        if (isOpen(view)) {
            int index = indexOf(view);
            remove(index);
        }
    }
}
