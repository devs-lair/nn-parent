package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.IdeColors;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.utils.FontUtils;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;

public class BindHeader extends BindPanel {

    private final @NotNull JLabel label;

    public BindHeader(@NotNull JLabel label) {
        this.label = label;

        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        setFocusable(false);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, IdeColors.MENU_BORDER_COLOR),
                BorderFactory.createEmptyBorder(0, 0, IdeSizes.SMALL_IDENT / 2, 0)));

        add(label);
        FontUtils.makeBoldForComponent(label);
    }

    public @NotNull JLabel getLabel() {
        return label;
    }
}