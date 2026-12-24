package devs.lair.idenn.ui.componets.bind.impl;

import devs.lair.idenn.ui.componets.bind.BindComponent;
import devs.lair.idenn.ui.componets.bind.ElementsArrayHolder;
import devs.lair.idenn.ui.componets.bind.Getter;
import devs.lair.idenn.ui.componets.bind.Setter;
import devs.lair.idenn.ui.componets.list.NotSetOnNullRenderer;
import devs.lair.nn.impl.beans.BindPropertyChangeEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.Arrays;
import java.util.Comparator;

public abstract class BindComboBox<T> extends JComboBox<T> implements BindComponent {

    protected final Getter<T> getter;
    protected final Setter<T> setter;
    protected final ElementsArrayHolder<T> hodler;

    protected boolean acceptNull = true;
    protected boolean hasNullValue = false;
    protected boolean sync = false;

    @SuppressWarnings(value = "unchecked")
    protected BindComboBox(@Nullable Getter<T> getter,
                           @Nullable Setter<T> setter,
                           @Nullable ElementsArrayHolder<T> hodler) {

        this.getter = getter;
        this.setter = setter;
        this.hodler = hodler;

        if (hodler != null) {
            T[] elements = hodler.getElements();
            Arrays.sort(elements, Comparator.comparing(Object::toString));
            setModel(new DefaultComboBoxModel<>(elements));
            insertItemAt(null, 0);
            hasNullValue = true;
        }
        if (getter != null) {
            setSelectedItem(getter.get());
        }

        addActionListener(e -> {
            if (!sync && this.setter != null) {
                this.setter.set((T) getSelectedItem());
            }
        });

        setRenderer(new NotSetOnNullRenderer());
    }

    @Override
    public void sync(@NotNull BindPropertyChangeEvent event) {
        if (getter == null) {
            return;
        }

        if (!event.getSyncFields().contains(getName())) {
            return;
        }

        T t = getter.get();
        if (t == null && !acceptNull) {
            //TODO : show error on component
        } else {
            //block listener
            sync = true;
            setSelectedItem(t);
            sync = false;
        }
    }

    public boolean isNullAllow() {
        return acceptNull;
    }

    public void forbidNull(@NotNull T notNull) {
        acceptNull = false;
        hasNullValue = false;

        removeItem(null);

        if (getSelectedItem() == null) {
            setSelectedItem(notNull);
        }
    }

    public void allowNull() {
        acceptNull = true;
        if (!hasNullValue) {
            addItem(null);
            hasNullValue = true;
        }
    }
}
