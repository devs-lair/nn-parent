package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.IdeBorders;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.bind.BindComponent;
import devs.lair.idenn.ui.componets.bind.BindConversionException;
import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.idenn.ui.componets.bind.Setter;
import devs.lair.idenn.utils.DocumentAdapter;
import devs.lair.idenn.utils.ReflectionHelper;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;
import java.lang.reflect.Method;

public abstract class BindTextField<T> extends JTextField implements BindComponent {
    private final Getter<T> getter;
    private final Setter<T> setter;
    JPopupMenu errorMenu = new JPopupMenu();
    protected boolean acceptNull = true;

    protected BindTextField(@Nullable Method getter, @Nullable Method setter, @NotNull Object object) {
        this(getter == null ? null : () -> ReflectionHelper.wrapToSilent(object, getter),
                setter == null ? null : e -> ReflectionHelper.wrapToSilent(object, setter, e));
    }

    protected BindTextField(@Nullable Getter<T> getter, @Nullable Setter<T> setter) {

        this.getter = getter;
        this.setter = setter;

        if (getter != null) {
            T t = getter.get();
            setText(t == null ? "" : t.toString());
        }

        if (setter != null) {
            getDocument().addDocumentListener((DocumentAdapter) e -> {
                try {
                    setter.set(convertFromString(getText()));
                } catch (BindConversionException ex) {
                    errorMenu.setBackground(Color.red);
                    errorMenu.setBorder(IdeBorders.emptyBorder(IdeSizes.SMALL_IDENT));
                    errorMenu.removeAll();
                    errorMenu.add(new JLabel(ex.getMessage()));
                    errorMenu.show(BindTextField.this, 0, -(this.getHeight() + IdeSizes.SMALL_IDENT));
                }
            });
        }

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
        if (getter == null) {
            return;
        }

        if (!event.getPropertyName().equals(getName())) {
            return;
        }

        T t = getter.get();

        if (t == null && !acceptNull) {
            //TODO : show error on component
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
}
