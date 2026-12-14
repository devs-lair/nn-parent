package devs.lair.idenn.ui.maincontent;

import devs.lair.idenn.IdeMainFrame;
import devs.lair.idenn.bus.ProjectItemEvent;
import devs.lair.idenn.bus.RemoveProjectItemEvent;
import devs.lair.idenn.bus.RenameProjectItemEvent;
import devs.lair.idenn.ui.IdeStrings;
import devs.lair.idenn.ui.keys.IdeUIKeys;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;

public class MainContentComponent extends JPanel {
    private final JLabel emptyLabel;
    private final MainTabs tabs;

    public MainContentComponent() {
        setLayout(new BorderLayout());

        this.emptyLabel = new JLabel();
        this.tabs = new MainTabs();

        tabs.addChangeListener(e -> {
            if (tabs.getTabCount() == 0) {
                remove(0);
                add(emptyLabel);
                validate();
                repaint();
            }
        });

        initEmptyLabel();
        add(emptyLabel, BorderLayout.CENTER);

        IdeMainFrame.putByKey(IdeUIKeys.MAIN_CONTENT, this);
        EventBus.getDefault().register(this);
    }

    private void initEmptyLabel() {
        emptyLabel.setText(IdeStrings.Labels.SELECT_PROJECT_ITEM);
        emptyLabel.setForeground(Color.GRAY);
        emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);
    }

    public void open(@NotNull HasTabComponent view) {
        if (tabs.getTabCount() == 0) {
            remove(0);
            add(tabs, BorderLayout.CENTER);
        }

        tabs.open(view);
    }

    public MainTabs getTabs() {
        return tabs;
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onEvent(@NotNull ProjectItemEvent event) {
        if (event instanceof RenameProjectItemEvent) {
            tabs.onRename(event.getProjectItem());
        }

        if (event instanceof RemoveProjectItemEvent) {
            tabs.close(event.getProjectItem());
        }
    }
}