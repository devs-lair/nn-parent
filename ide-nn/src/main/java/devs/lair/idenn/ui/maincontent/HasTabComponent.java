package devs.lair.idenn.ui.maincontent;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

public interface HasTabComponent {
    @NotNull JComponent getComponent();
    @NotNull String getTabTitle();

    @Nullable Icon getIcon();
}
