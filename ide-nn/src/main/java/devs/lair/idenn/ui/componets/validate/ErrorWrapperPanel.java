package devs.lair.idenn.ui.componets.validate;

import com.formdev.flatlaf.FlatLaf;
import devs.lair.idenn.ui.IdeColors;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.bind.BindComponent;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import static java.awt.GridBagConstraints.NONE;
import static java.awt.GridBagConstraints.WEST;

public class ErrorWrapperPanel extends JPanel implements PropertyChangeListener, BindComponent {
    private final JComponent component;
    private final JLabel errorLabel;
    private final Color normalBackgroundColor;

    public <T extends JComponent & ErrorTextHolder> ErrorWrapperPanel(@NotNull T component) {
        this.component = component;
        this.errorLabel = createErrorLabel();
        this.normalBackgroundColor = component.getBackground();

        setLayout(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.gridwidth = 1;
        c.gridx = 0;
        c.gridy = 0;
        c.weightx = 0;
        c.weighty = 0;
        c.fill = NONE;
        c.anchor = WEST;
        c.weightx = 1.0;

        add(component, c);

        c.gridy++;
        c.insets = new Insets(IdeSizes.SMALL_IDENT / 2, 0, 0, 0);
        add(errorLabel, c);

        String errorText = component.getErrorText();
        if (errorText == null) {
            errorLabel.setVisible(false);
        }

        component.addPropertyChangeListener(ErrorTextHolder.ERROR_TEXT, this);
    }

    private @NotNull JLabel createErrorLabel() {
        return new JLabel();
    }

    public JComponent getComponent() {
        return component;
    }

    public JLabel getErrorLabel() {
        return errorLabel;
    }

    @Override
    public void propertyChange(@NotNull PropertyChangeEvent evt) {
        Object newValue = evt.getNewValue();
        if (newValue == null) {
            errorLabel.setText(null);
            errorLabel.setVisible(false);
            component.setBackground(normalBackgroundColor);
        } else {
            errorLabel.setText(evt.getNewValue().toString());
            errorLabel.setVisible(true);

            Color errorBackgroundColor = FlatLaf.isLafDark()
                    ? IdeColors.ERROR_BACKGROUND_DARK : IdeColors.ERROR_BACKGROUND;
            errorLabel.setForeground(IdeColors.ERROR_TEXT_COLOR);
            component.setBackground(errorBackgroundColor);
        }

        if (getParent() instanceof PropertyChangeListener listener) {
            listener.propertyChange(evt);
        }
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        component.setEnabled(enabled);
    }

    @Override
    public void setName(String name) {
        super.setName(name);
        component.setName(name);
    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        if (component instanceof BindComponent bindComponent) {
            bindComponent.sync(event);
        }
    }
}