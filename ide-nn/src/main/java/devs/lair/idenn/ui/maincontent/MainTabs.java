package devs.lair.idenn.ui.maincontent;

import org.jetbrains.annotations.NotNull;

import javax.swing.*;

public class MainTabs extends JTabbedPane {

    public void open(@NotNull HasTabComponent view) {
        if (isOpen(view)) {
            focusOn(view);
            return;
        }

        add(view.getTabTitle(), view.getComponent());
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
            setTitleAt(indexOf(view), view.getTabTitle());
        }
    }

    public void close(@NotNull HasTabComponent view) {
        if (isOpen(view)) {
            removeTabAt(indexOf(view));
        }
    }
}
