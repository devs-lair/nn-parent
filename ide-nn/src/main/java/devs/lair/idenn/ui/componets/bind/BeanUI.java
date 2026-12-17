package devs.lair.idenn.ui.componets.bind;

import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.IdeStrings;
import devs.lair.idenn.ui.componets.bind.impl.BindEnumComboBox;
import devs.lair.idenn.ui.componets.bind.impl.BindFormBuilder;
import devs.lair.idenn.ui.componets.bind.impl.BindIntTextField;
import devs.lair.idenn.ui.componets.bind.impl.BindUuidTextField;
import devs.lair.idenn.ui.componets.validate.ErrorWrapperPanel;
import devs.lair.idenn.utils.IdeStringUtils;
import devs.lair.idenn.utils.ReflectionHelper;
import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.model.intefaces.ObservableBean;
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

        for (UiBinds uiView : uiViews) {
            Map<String, Method> getters =
                    ReflectionHelper.collectGetters(beanClass);

            UiBind[] views = uiView.value();
            for (UiBind view : views) {

                String getterName = view.getterName();
                boolean nullable = view.nullable();
                boolean readOnly = view.readonly();

                if (!getterName.isEmpty()) {
                    Method method = getters.get(getterName);
                    if (method != null) {
                        addFormField(formBuilder, bean, method, nullable, readOnly);
                    } else {
                        LOG.warn("Method (getter) with name %s not found in %s"
                                .formatted(getterName, beanClass.getSimpleName()));
                    }
                } else {
                    LOG.warn("Annotation @UiView has empty 'getterName'");
                }
            }
        }

        if (observable && bean instanceof ObservableBean observableBean) {
            formBuilder.getPanel().addObservableBean(observableBean);
        }

        return formBuilder.getPanel();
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
                                     boolean nullable,
                                     boolean readOnly) {
        JComponent component = null;
        String fieldName = ReflectionHelper.extractFieldNameFromMethod(method);
        Class<?> returnType = method.getReturnType();

        Method readMethod = method.getName().startsWith("get")
                ? method
                : ReflectionHelper.findGetter(object.getClass(), method);

        Method writeMethod = method.getName().startsWith("set")
                ? method
                : ReflectionHelper.findSetter(object.getClass(), method);

        if (returnType.isEnum()) {
            component = createEnumComboBox(object, readMethod, writeMethod, (Class<? extends Enum>) returnType, nullable);
        }

        if (returnType == Integer.class || returnType == int.class) {
            component = createIntTextField(object, readMethod, writeMethod, nullable);
        }

        if (returnType == UUID.class) {
            component = createUuidTextField(object, readMethod, writeMethod, nullable);
        }

        if (component != null) {
            if (readOnly) {
                component.setEnabled(false);
            }

            component.setName(fieldName);
            formBuilder.addLabeledComponent(fetchLabelName(fieldName), component);
        }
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
                                                                boolean nullable) {

        BindIntTextField intTextField = new BindIntTextField(getter, setter, object);
        if (!nullable) {
            intTextField.forbidNull(0);
        }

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

        return enumComboBox;
    }

    private static @NotNull String fetchLabelName(@NotNull String fieldName) {
        String byKey = IdeStrings.getByKey(BEAN_LABELS_PREFIX + fieldName);
        if (byKey == null) {
            return IdeStringUtils.separateCamelCaseName(fieldName);
        }
        return byKey;
    }
}