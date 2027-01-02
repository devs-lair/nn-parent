package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.IdeColors;
import devs.lair.idenn.ui.IdeStrings;
import devs.lair.idenn.ui.componets.bind.BindComponent;
import devs.lair.idenn.ui.componets.bind.BindConversionException;
import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.idenn.ui.componets.bind.Setter;
import devs.lair.idenn.ui.componets.validate.ErrorTextHolder;
import devs.lair.idenn.ui.componets.validate.ValueValidator;
import devs.lair.idenn.utils.DocumentAdapter;
import devs.lair.idenn.utils.ReflectionHelper;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.geom.Rectangle2D;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public abstract class BindTextField<T> extends JTextField implements BindComponent, ErrorTextHolder {
    public static final String NOT_SET = IdeStrings.Labels.NOT_SET;

    protected final Getter<T> getter;
    protected final Setter<T> setter;
    protected Object bean;

    protected boolean acceptNull = true;
    protected String errorText;

    protected List<ValueValidator<T>> validators = new ArrayList<>();

    protected BindTextField(@Nullable Method getter, @Nullable Method setter, @NotNull Object object) {
        this(getter == null ? null : () -> ReflectionHelper.wrapToSilent(object, getter),
                setter == null ? null : e -> ReflectionHelper.wrapToSilent(object, setter, e));
        this.bean = object;
    }

    protected BindTextField(@Nullable Getter<T> getter, @Nullable Setter<T> setter) {
        this.getter = getter;
        this.setter = setter;

        if (getter != null) {
            T t = getter.get();
            setText(t == null ? "" : t.toString());
        }

        getDocument().addDocumentListener((DocumentAdapter) e -> {
            try {
                T t = convertFromString(getText());
                if (errorText != null) {
                    setErrorText(null);
                }

                if (!validators.isEmpty()) {
                    validateValue(t);
                }

                if (setter != null) {
                    setter.set(t);
                }
            } catch (BindConversionException ex) {
                setErrorText(ex.getMessage());
            }
        });

        ((AbstractDocument) getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void replace(FilterBypass fb, int offset, int length,
                                String text, AttributeSet attrs) throws BadLocationException {
                if (validateText(text)) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }

            @Override
            public void insertString(FilterBypass fb, int offset,
                                     String string, AttributeSet attrs) throws BadLocationException {
                if (validateText(getText() + string)) {
                    super.insertString(fb, offset, string, attrs);
                }
            }
        });

        addFocusListener(new RepaintFocusListener());
    }

    private void validateValue(T t) throws BindConversionException {
        for (ValueValidator<T> validator :validators) {
            String errorMessage = validator.validate(t);
            if (errorMessage != null) {
                throw new BindConversionException(errorMessage);
            }
        }
    }

    public boolean isNullAllow() {
        return acceptNull;
    }

    public void allowNull() {
        acceptNull = true;
    }

    public void forbidNull(@NotNull T notNull) {
        this.acceptNull = false;

        if (getText() == null) {
            setText(notNull.toString());
        }
    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        if (getter == null || !event.getSyncFields().contains(getName())) {
            return;
        }

        T t = getter.get();
        if (t == null && !acceptNull) {
            setErrorText("Can not set null");
        }

        setText(t == null ? "" : t.toString());
    }

    protected void throwIfNullNotAllowed(@Nullable String text) throws BindConversionException {
        if (text == null && !acceptNull) {
            throw new BindConversionException("Can not set null");
        }
    }

    public abstract @Nullable T convertFromString(@Nullable String text) throws BindConversionException;

    public abstract boolean validateText(@Nullable String text);

    @Override
    public @Nullable String getErrorText() {
        return errorText;
    }

    public void setErrorText(@Nullable String errorText) {
        String oldErrorText = this.errorText;
        this.errorText = errorText;

        firePropertyChange(ErrorTextHolder.ERROR_TEXT, oldErrorText, this.errorText);
    }

    public void addValidator(@NotNull ValueValidator<T> valueValidator) {
        validators.add(valueValidator);
    }

    public List<ValueValidator<T>> getValidators() {
        return validators;
    }

    @Override
    protected void paintComponent(final Graphics g) {
        super.paintComponent(g);
        if (getText().isEmpty()) {
            try {
                final Rectangle2D rect = getUI().modelToView2D(this, 0, Position.Bias.Forward);
                final Insets insets = getInsets();
                g.setFont(getFont());
                g.setColor(IdeColors.DISABLED_TEXT_COLOR);
                ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                //TODO : need use font metrics
                g.drawString(NOT_SET, (int) rect.getX(), (getHeight() - insets.bottom - insets.top));
            } catch (final BadLocationException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private class RepaintFocusListener implements FocusListener {
        @Override
        public void focusGained(final FocusEvent e) {
            repaint();
        }

        @Override
        public void focusLost(final FocusEvent e) {
            repaint();
        }
    }
}
