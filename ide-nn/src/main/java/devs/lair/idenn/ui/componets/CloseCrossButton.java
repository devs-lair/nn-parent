package devs.lair.idenn.ui.componets;

import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeSizes;
import org.jetbrains.annotations.NotNull;
import org.kordamp.ikonli.coreui.CoreUiFree;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CloseCrossButton extends JButton {

    public CloseCrossButton(@NotNull Runnable clickAction) {
        Icon closeIcon = IdeIcons.getIcon(CoreUiFree.X, IdeSizes.MEDIUM_IDENT);
        setPreferredSize(new Dimension(IdeSizes.MEDIUM_IDENT, IdeSizes.MEDIUM_IDENT));
        setMaximumSize(new Dimension(IdeSizes.MEDIUM_IDENT, IdeSizes.MEDIUM_IDENT));
        setMinimumSize(new Dimension(IdeSizes.MEDIUM_IDENT, IdeSizes.MEDIUM_IDENT));
        setBorderPainted(false);
        setContentAreaFilled(false);
        setFocusable(false);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                clickAction.run();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                setIcon(closeIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setIcon(null);
            }
        });
    }
}