package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.IdeSizes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.*;

import static java.awt.GridBagConstraints.*;

public class BindFormBuilder  {

    private boolean alignLabelOnRight;

    private int lineCount = 0;
    private final BindPanel bindPanel;
    private boolean vertical;

    private int verticalGap;
    private int horizontalGap;
    private int formLeftIndent;

    public BindFormBuilder() {
        bindPanel = new BindPanel(new GridBagLayout()) {
            @Override
            public Dimension getMinimumSize() {
                Dimension preferredSize = super.getPreferredSize();
                return new Dimension(preferredSize.width, preferredSize.height);
            }

            @Override
            public Dimension getMaximumSize() {
                Dimension maximumSize = super.getMaximumSize();
                Dimension preferredSize = getPreferredSize();
                return new Dimension(maximumSize.width, preferredSize.height);
            }
        };
        vertical = false;
        alignLabelOnRight = false;
        verticalGap = 0;
        horizontalGap = 0;
        formLeftIndent = 0;
    }

    public BindFormBuilder addLabeledComponent(@Nullable JComponent label, @NotNull JComponent component) {
        return addLabeledComponent(label, component, verticalGap, false);
    }

    public BindFormBuilder addLabeledComponent(@Nullable JComponent label,
                                           @NotNull JComponent component,
                                           int topInset,
                                           boolean labelOnTop) {
        boolean fillVertically = component instanceof JScrollPane;

        return addLabeledComponent(label, component, topInset, labelOnTop, fillVertically);
    }

    public BindFormBuilder addLabeledComponent(@NotNull String labelText, @NotNull JComponent component) {
        return addLabeledComponent(labelText, component, verticalGap, false);
    }

    public BindFormBuilder addLabeledComponent(@NotNull String labelText, @NotNull JComponent component, final int topInset, boolean labelOnTop) {
        JLabel label = createLabelForComponent(labelText, component);
        return addLabeledComponent(label, component, topInset, labelOnTop);
    }

    private static @NotNull JLabel createLabelForComponent(@NotNull String labelText, @NotNull JComponent component) {
        JLabel label = new JLabel(labelText);
        label.setLabelFor(component);
        return label;
    }

    public BindFormBuilder addComponent(@NotNull JComponent component, final int topInset) {
        return addLabeledComponent((JLabel)null, component, topInset, false);
    }

    private BindFormBuilder addLabeledComponent(@Nullable JComponent label, @NotNull JComponent component, int topInset, boolean labelOnTop, boolean fillVertically) {
        GridBagConstraints c = new GridBagConstraints();
        topInset = lineCount > 0 ? topInset : 0;

        if (vertical || labelOnTop || label == null) {
            c.gridwidth = 2;
            c.gridx = 0;
            c.gridy = lineCount;
            c.weightx = 0;
            c.weighty = 0;
            c.fill = NONE;
            c.anchor = getLabelAnchor(false, fillVertically);
            c.insets = new Insets(topInset, formLeftIndent, IdeSizes.MEDIUM_IDENT, 0);

            if (label != null) bindPanel.add(label, c);

            c.gridx = 0;
            c.gridy = lineCount + 1;
            c.weightx = 1.0;
            c.weighty = getWeightY(fillVertically);
            c.fill = getFill(component, fillVertically);
            c.anchor = WEST;
            c.insets = new Insets(label == null ? topInset : 0, formLeftIndent, 0, 0);

            bindPanel.add(component, c);

            lineCount += 2;
        }
        else {
            c.gridwidth = 1;
            c.gridx = 0;
            c.gridy = lineCount;
            c.weightx = 0;
            c.weighty = 0;
            c.fill = NONE;
            c.anchor = getLabelAnchor(true, fillVertically);
            c.insets = new Insets(topInset, formLeftIndent, 0, horizontalGap);

            bindPanel.add(label, c);

            c.gridx = 1;
            c.weightx = 1;
            c.weighty = getWeightY(fillVertically);
            c.fill = getFill(component, fillVertically);
            c.anchor = WEST;
            c.insets = new Insets(topInset, 0, 0, 0);

            bindPanel.add(component, c);

            lineCount++;
        }

        return this;
    }

    //TODO : not need?
    private int getLabelAnchor(boolean honorAlignment, boolean fillVertically) {
        if (fillVertically) return honorAlignment && alignLabelOnRight ? NORTHEAST : NORTHWEST;
        return honorAlignment && alignLabelOnRight ? EAST : WEST;
    }

    //TODO : not need?
    protected int getFill(JComponent component) {
        if (component instanceof JComboBox ||
                component instanceof JSpinner ||
                component instanceof JButton ||
                component instanceof JTextField jTextField && jTextField.getColumns() != 0) {
            return NONE;
        }
        return HORIZONTAL;
    }

    public @NotNull BindFormBuilder addComponentFillVertically(@NotNull JComponent component, int topInset) {
        return addLabeledComponent(null, component, topInset, false, true);
    }

    private int getFill(JComponent component, boolean fillVertically) {
        if (fillVertically) {
            return BOTH;
        }
        return getFill(component);
    }

    private static int getWeightY(boolean fillVertically) {
        return fillVertically ? 1 : 0;
    }

    public BindPanel getPanel() {
        return bindPanel;
    }

    public int getLineCount() {
        return lineCount;
    }

    public BindFormBuilder setAlignLabelOnRight(boolean alignLabelOnRight) {
        this.alignLabelOnRight = alignLabelOnRight;
        return this;
    }

    public BindFormBuilder setVertical(boolean vertical) {
        this.vertical = vertical;
        return this;
    }

    public BindFormBuilder setVerticalGap(int verticalGap) {
        this.verticalGap = verticalGap;
        return this;
    }

    public BindFormBuilder setHorizontalGap(int horizontalGap) {
        this.horizontalGap = horizontalGap;
        return this;
    }

    public BindFormBuilder setFormLeftIndent(int formLeftIndent) {
        this.formLeftIndent = formLeftIndent;
        return this;
    }
}
