package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.IdeColors;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.utils.FontUtils;
import org.jetbrains.annotations.NotNull;
import org.kordamp.ikonli.coreui.CoreUiFree;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class BindExpandPanel extends BindPanel {
    private final BindPanel headerPanel = new BindPanel();
    private final BindPanel contentPanel = new BindPanel();
    private final JLabel titleLabel;

    private JButton toggleButton;
    private boolean isExpanded = true;

    public BindExpandPanel(@NotNull JLabel label, @NotNull JComponent content) {
        this.titleLabel = label;

        setLayout(new BorderLayout());

        initContentPanel();
        contentPanel.add(content);
        if (content.getComponentCount() == 0) {
            headerPanel.setEnabled(false);
        }

        initHeaderPanel();

        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    private void initHeaderPanel() {
        headerPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 0,0));
        headerPanel.setFocusable(false);
        headerPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0,
                IdeColors.MENU_BORDER_COLOR));
        headerPanel.setPreferredSize(new Dimension((int) headerPanel.getPreferredSize().getWidth(),
                IdeSizes.BIG_IDENT + IdeSizes.SMALL_IDENT));

        if (headerPanel.isEnabled()) {
            headerPanel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    toggleExpansion();
                }
            });
        }

//        toggleButton = new JButton();
//        toggleButton.setPreferredSize(new Dimension(IdeSizes.MEDIUM_IDENT * 2, IdeSizes.MEDIUM_IDENT * 2));
//        toggleButton.setMinimumSize(new Dimension(IdeSizes.MEDIUM_IDENT * 2, IdeSizes.MEDIUM_IDENT * 2));
//        toggleButton.setMaximumSize(new Dimension(IdeSizes.BIG_IDENT, IdeSizes.BIG_IDENT));
//        toggleButton.setFocusPainted(false);
//        toggleButton.setFocusable(false);
//        toggleButton.setBackground(null);
//        toggleButton.setBorder(null);
//        toggleButton.addActionListener(e -> toggleExpansion());
//        updateToggleButtonIcon();

        //headerPanel.add(toggleButton);
        //headerPanel.add(Box.createRigidArea(new Dimension(IdeSizes.SMALL_IDENT, 0)));

        FontUtils.makeBoldForComponent(titleLabel);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel);
    }

    private void initContentPanel() {
        BoxLayout boxLayout = new BoxLayout(contentPanel, BoxLayout.Y_AXIS);
        contentPanel.setLayout(boxLayout);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(0, IdeSizes.SMALL_IDENT, 0, 0));
    }

    public void toggleExpansion() {
        isExpanded = !isExpanded;
        contentPanel.setVisible(isExpanded);
        //updateToggleButtonIcon();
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