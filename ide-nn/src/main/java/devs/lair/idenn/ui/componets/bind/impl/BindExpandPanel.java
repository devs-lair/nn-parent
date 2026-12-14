package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.IdeBorders;
import devs.lair.idenn.ui.IdeColors;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeSizes;
import org.jetbrains.annotations.NotNull;
import org.kordamp.ikonli.coreui.CoreUiFree;

import javax.swing.*;
import java.awt.*;
import java.awt.font.TextAttribute;
import java.util.Collections;

public class BindExpandPanel extends BindPanel {
    private final BindPanel headerPanel = new BindPanel();
    private final BindPanel contentPanel = new BindPanel();
    private final JLabel titleLabel;

    private JButton toggleButton;
    private boolean isExpanded = true;

    public BindExpandPanel(@NotNull JLabel label, @NotNull JPanel content) {
        this.titleLabel = label;

        setLayout(new BorderLayout());
        setBorder(IdeBorders.emptyBorder(IdeSizes.SMALL_IDENT));

        initHeaderPanel();
        initContentPanel();

        contentPanel.add(content);
        if (content.getComponentCount() == 0) {
            toggleButton.setEnabled(false);
        }

        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    private void initHeaderPanel() {
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.X_AXIS));
        headerPanel.setFocusable(false);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, IdeColors.MENU_BORDER_COLOR),
                BorderFactory.createEmptyBorder(0, 0, IdeSizes.SMALL_IDENT, 0)));

        toggleButton = new JButton();
        toggleButton.setPreferredSize(new Dimension(24, 24));
        toggleButton.setMinimumSize(new Dimension(24, 24));
        toggleButton.setMaximumSize(new Dimension(IdeSizes.BIG_IDENT, IdeSizes.BIG_IDENT));
        toggleButton.setFocusPainted(false);
        toggleButton.setFocusable(false);
        toggleButton.addActionListener(e -> toggleExpansion());
        updateToggleButtonIcon();

        headerPanel.add(toggleButton);
        headerPanel.add(Box.createRigidArea(new Dimension(IdeSizes.SMALL_IDENT, 0)));

        Font font = titleLabel.getFont();
        font = font.deriveFont(Collections.singletonMap(TextAttribute.WEIGHT, TextAttribute.WEIGHT_BOLD));
        titleLabel.setFont(font);
        headerPanel.add(titleLabel);
    }

    private void initContentPanel() {
        BoxLayout boxLayout = new BoxLayout(contentPanel, BoxLayout.Y_AXIS);
        contentPanel.setLayout(boxLayout);

        if (contentPanel.getBorder() == null) {
            contentPanel.setBorder(BorderFactory.createEmptyBorder(IdeSizes.SMALL_IDENT, 0, 0, 0));
        }
    }

    private void toggleExpansion() {
        isExpanded = !isExpanded;
        contentPanel.setVisible(isExpanded);
        updateToggleButtonIcon();
        revalidate();
        repaint();
    }

    private void updateToggleButtonIcon() {
        toggleButton.setIcon(IdeIcons.getIcon(isExpanded
                ? CoreUiFree.MINUS
                : CoreUiFree.PLUS, IdeSizes.MEDIUM_IDENT));
    }

    public BindPanel getContentPanel() {
        return contentPanel;
    }

    public BindPanel getHeaderPanel() {
        return headerPanel;
    }

    public JLabel getTitleLabel() {
        return titleLabel;
    }

    public JButton getToggleButton() {
        return toggleButton;
    }
}