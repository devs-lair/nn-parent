package devs.lair.idenn.ui.maincontent;

import org.jetbrains.annotations.NotNull;

import javax.swing.*;

public interface HasTabComponent {
    @NotNull JComponent getComponent();
    @NotNull String getTabTitle();
}
