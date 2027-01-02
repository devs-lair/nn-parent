package devs.lair.idenn.ui.componets.bind;

import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.IdeStrings;
import devs.lair.idenn.ui.componets.bind.impl.*;
import devs.lair.idenn.ui.componets.validate.ErrorWrapperPanel;
import devs.lair.idenn.ui.componets.validate.ValueValidators;
import devs.lair.idenn.utils.IdeStringUtils;
import devs.lair.idenn.utils.ReflectionHelper;
import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.annotations.UiEnumExclude;
import devs.lair.nn.impl.annotations.UiIntBounds;
import devs.lair.nn.impl.beans.ObservableBean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class BeanUI {
    private static final Logger LOG = LoggerFactory.getLogger(BeanUI.class);
    public static final String BEAN_LABELS_PREFIX = "bean.labels.";

    private BeanUI() {
    }

    public static @NotNull JPanel createFormForBean(@NotNull Object bean, boolean observable) {
        BindFormBuilder formBuilder = new BindFormBuilder()
                .setVerticalGap(IdeSizes.SMALL_IDENT / 2)
                .setHorizontalGap(IdeSizes.SMALL_IDENT);

        Class<?> beanClass = bean.getClass();
        List<UiBinds> uiViews = new ArrayList<>();
        collectUiViews(beanClass, uiViews);

        Map<String, Method> getters =
                ReflectionHelper.collectGetters(beanClass);

        for (UiBinds uiView : uiViews) {
            UiBind[] binds = uiView.value();
            for (UiBind bind : binds) {
                if (bind.type() == UiBind.UiType.DEFAULT) {
                    String getterName = bind.getterName();
                    if (!getterName.isEmpty()) {
                        Method method = getters.get(getterName);
                        if (method != null) {
                            addFormField(formBuilder, bean, method, bind);
                        } else {
                            LOG.warn("Method (getter) with name %s not found in %s"
                                    .formatted(getterName, beanClass.getSimpleName()));
                        }
                    } else {
                        LOG.warn("Annotation @UiView has empty 'getterName'");
                    }
                }

                if (bind.type() == UiBind.UiType.HEADER) {
                    addHeader(formBuilder, bind);
                }
            }
        }

        if (observable && bean instanceof ObservableBean observableBean) {
            formBuilder.getPanel().addBean(observableBean);
        }

        return formBuilder.getPanel();
    }

    private static void addHeader(@NotNull BindFormBuilder formBuilder,
                                  @NotNull UiBind bind) {
        String byKey = IdeStrings.getByKey(BEAN_LABELS_PREFIX + bind.title());
        String title = byKey == null ? bind.title() : byKey;
        formBuilder.addComponent(new BindHeader(new JLabel(title)), IdeSizes.SMALL_IDENT);
    }

    private static void collectUiViews(@NotNull Class<?> beanClass, @NotNull List<UiBinds> uiViews) {
        Class<?> superclass = beanClass.getSuperclass();
        if (superclass != Object.class) {
            collectUiViews(superclass, uiViews);
        }

        UiBinds annotation = beanClass.getAnnotation(UiBinds.class);
        if (annotation != null) {
            uiViews.add(annotation);
        }
    }

    @SuppressWarnings("unchecked")
    private static void addFormField(@NotNull BindFormBuilder formBuilder,
                                     @NotNull Object object,
                                     @NotNull Method method,
                                     @NotNull UiBind bind) {
        boolean nullable = bind.nullable();
        boolean readOnly = bind.readonly();

        JComponent component = null;
        String fieldName = ReflectionHelper.extractFieldNameFromMethod(method);
        Class<?> returnType = method.getReturnType();

        Method readMethod = method.getName().startsWith("get") || method.getName().startsWith("is")
                ? method
                : ReflectionHelper.findGetter(object.getClass(), method);

        Method writeMethod = ReflectionHelper.findSetter(object.getClass(), method);

        if (returnType.isEnum()) {
            component = createEnumComboBox(object, readMethod, writeMethod, (Class<? extends Enum>) returnType, nullable);
        }

        if (returnType == Integer.class || returnType == int.class) {
            boolean onlyPositive = bind.positive();
            component = createIntTextField(object, readMethod, writeMethod, nullable, onlyPositive);
        }

        if (returnType == UUID.class) {
            component = createUuidTextField(object, readMethod, writeMethod, nullable);
        }

        if (returnType == Boolean.class || returnType == boolean.class) {
            component = createBindCheckBox(object, readMethod, writeMethod);
        }

        if (component != null) {
            if (readOnly) {
                component.setEnabled(false);
            }

            component.setName(fieldName);
            formBuilder.addLabeledComponent(fetchLabelName(bind, fieldName), component);
        }
    }

    private static JComponent createBindCheckBox(@NotNull Object object, Method readMethod, Method writeMethod) {
        return new BindCheckBox(readMethod, writeMethod, object);
    }

    private static JComponent createUuidTextField(@NotNull Object object,
                                                  @Nullable Method getter,
                                                  @Nullable Method setter,
                                                  boolean nullable) {
        BindUuidTextField uuidTextField = new BindUuidTextField(getter, setter, object);
        if (!nullable) {
            uuidTextField.forbidNull(UUID.randomUUID());
        }

        return new ErrorWrapperPanel(uuidTextField);
    }

    private static @NotNull JComponent createIntTextField(@NotNull Object object,
                                                          @Nullable Method getter,
                                                          @Nullable Method setter,
                                                          boolean nullable,
                                                          boolean onlyPositive) {
        BindIntTextField intTextField = new BindIntTextField(getter, setter, object);
        if (!nullable) {
            intTextField.forbidNull(0);
        }


        if (setter != null) {
            UiIntBounds annotation = setter.getAnnotation(UiIntBounds.class);

            if (annotation != null) {
                int min = annotation.min();
                int max = annotation.max();

                if (min == Integer.MIN_VALUE && max == Integer.MAX_VALUE) {
                    LOG.warn("Annotation @UiIntBounds has not min and max values");
                }

                if (min != Integer.MIN_VALUE) {
                    intTextField.addValidator(ValueValidators.getMinIntValidator(min));
                }

                if (max != Integer.MAX_VALUE) {
                    intTextField.addValidator(ValueValidators.getMaxIntValidator(max));
                }
            }
        }

        intTextField.setAcceptNegative(!onlyPositive);
        return new ErrorWrapperPanel(intTextField);
    }

    private static <R extends Enum<R>> JComponent createEnumComboBox(@NotNull Object object,
                                                                     @Nullable Method getter,
                                                                     @Nullable Method setter,
                                                                     @NotNull Class<R> enumType,
                                                                     boolean nullable) {
        BindEnumComboBox<R> enumComboBox = new BindEnumComboBox<>(getter, setter, object);
        if (!nullable) {
            R[] enumConstants = enumType.getEnumConstants();
            if (enumConstants.length == 0) {
                throw new IllegalStateException("Enum is empty");
            }
            enumComboBox.forbidNull(enumConstants[0]);
        }

        if (getter != null) {
            UiEnumExclude exclude = getter.getAnnotation(UiEnumExclude.class);
            if (exclude != null) {
                String[] exludedString = exclude.value();
                for (String enumString : exludedString) {
                    R enumElement = ReflectionHelper.enumFromString(enumType, enumString);
                    if (enumElement != null) {
                        enumComboBox.removeItem(enumElement);
                    } else {
                        LOG.warn("Annotation @UiEnumExclude has wrong string enum value");
                    }
                }
            }
        }

        return enumComboBox;
    }

    private static @NotNull String fetchLabelName(@NotNull UiBind bind, @NotNull String fieldName) {
        String byKey = IdeStrings.getByKey(BEAN_LABELS_PREFIX + fieldName);
        if (byKey == null) {
            byKey = IdeStrings.getByKey(bind.title());
            if (byKey == null) {
                return IdeStringUtils.separateCamelCaseName(fieldName);
            }
        }
        return byKey;
    }
}