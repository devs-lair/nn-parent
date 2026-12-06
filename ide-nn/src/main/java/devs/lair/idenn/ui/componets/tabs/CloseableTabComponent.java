package devs.lair.idenn.ui.componets.tabs;

import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.CloseCrossButton;
import devs.lair.idenn.ui.maincontent.HasTabComponent;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;

public class CloseableTabComponent extends JPanel {
    private final JLabel tabLabel;

    public CloseableTabComponent(@NotNull HasTabComponent view, @NotNull Runnable closeAction) {
        setFocusable(false);
        setLayout(new FlowLayout(FlowLayout.LEFT, IdeSizes.SMALL_IDENT / 2, 0));
        setOpaque(false);

        this.tabLabel = new JLabel(view.getTabTitle(), view.getIcon(), SwingConstants.LEFT);

        add(tabLabel);
        add(new CloseCrossButton(closeAction));
    }

    public void setTitle(@NotNull String title) {
        tabLabel.setText(title);
    }

    public void setIcon(@NotNull Icon icon) {
        tabLabel.setIcon(icon);
    }
}
