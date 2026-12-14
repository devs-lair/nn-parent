package devs.lair.idenn.ui.componets;

import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;

@Deprecated(since = "use bind version?")
public class IdeExpandPanel extends JPanel {
    private JPanel headerPanel;
    private JButton toggleButton;
    private JPanel contentPanel;
    private JLabel titleLabel;
    private boolean isExpanded;
    private String title;

    public IdeExpandPanel(@NotNull String title) {
        this.title = title;
        this.isExpanded = true;
        // Set main layout for the CollapsiblePanel
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5)); // Add padding

        // Initialize header and content panels
        initHeaderPanel();
        initContentPanel();

        // Add header and content to the main panel
        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    private void initHeaderPanel() {
        headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.X_AXIS));
        headerPanel.setBackground(new Color(240, 240, 240)); // Light gray background
        headerPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY)); // Subtle border

        // Toggle button (uses Unicode symbols for "+" and "−")
        toggleButton = new JButton();
        toggleButton.setPreferredSize(new Dimension(25, 25)); // Small square button
        toggleButton.setFocusPainted(false); // Remove focus border
        updateToggleButtonIcon(); // Set initial icon ("−" for expanded)

        // Title label (stored as an instance variable so setTitle() can update it)
        titleLabel = new JLabel(title);

        // Add components to header (button first, then title, then glue to push them left)
        headerPanel.add(toggleButton);
        headerPanel.add(Box.createRigidArea(new Dimension(8, 0))); // Spacer between button and title
        headerPanel.add(titleLabel);
        headerPanel.add(Box.createHorizontalGlue()); // Pushes components to the left

        // Add action listener to toggle button
        toggleButton.addActionListener(e -> toggleExpansion());
    }

    private void initContentPanel() {
        contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS)); // Vertical layout
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding inside content
    }

    private void toggleExpansion() {
        isExpanded = !isExpanded; // Flip the state
        contentPanel.setVisible(isExpanded); // Show/hide content
        updateToggleButtonIcon(); // Update button icon
        revalidate(); // Refresh layout
        repaint(); // Redraw the panel
    }

    // Update the toggle button's icon based on expansion state
    private void updateToggleButtonIcon() {
        String icon = isExpanded ? "−" : "+"; // "−" for expanded, "+" for collapsed
        toggleButton.setText(icon);
    }

    public JPanel getContentPanel() {
        return contentPanel;
    }

    // Update the header title dynamically
    public void setTitle(String newTitle) {
        this.title = newTitle;
        titleLabel.setText(newTitle);
    }
}
