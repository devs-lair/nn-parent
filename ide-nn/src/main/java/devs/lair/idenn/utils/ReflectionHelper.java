package devs.lair.idenn.utils;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ReflectionHelper {
    private static final Logger LOG = LoggerFactory.getLogger(ReflectionHelper.class);

    private ReflectionHelper() {
    }

    @SuppressWarnings("unchecked")
    public static <R> R wrapToSilent(@NotNull Object object,
                                      @NotNull Method method) {
        try {
            return (R) method.invoke(object);
        } catch (IllegalAccessException | InvocationTargetException e) {
            LOG.warn("Can not invoke method ('%s') on object ('%s')"
                    .formatted(method.toString(), object.getClass().getCanonicalName()));
            //TODO : or rethrow?
            return null;
        }
    }


    public static void wrapToSilent(@NotNull Object object,
                                     @NotNull Method method,
                                     @Nullable Object arg) {
        try {
            method.invoke(object, arg);
        } catch (IllegalAccessException | InvocationTargetException e) {
            LOG.warn("Can not invoke method ('%s') on object ('%s')"
                    .formatted(method.toString(), object.getClass().getCanonicalName()));
            //TODO : or rethrow?
        }
    }

    //TODO : make return Map
    public static void collectAllFields(@NotNull Class<?> beanClass, @NotNull Map<String, Field> fieldsMap) {
        Class<?> superclass = beanClass.getSuperclass();
        if (superclass != Object.class) {
            collectAllFields(superclass, fieldsMap);
        }

        fieldsMap.putAll(Arrays.stream(beanClass.getDeclaredFields())
                .collect(Collectors.toMap(Field::getName, Function.identity())));
    }

    public static @NotNull Map<String, Method> collectGetters(@NotNull Class<?> beanClass) {
        Map<String, Method> result = new HashMap<>();
        for (Method method : beanClass.getMethods()) {
            Method exist = result.get(method.getName());
            if (exist == null) {
                result.put(method.getName(), method);
            } else {
                //TODO : here is doubles
                Class<?> methodDeclaringClass = method.getDeclaringClass();
                if (methodDeclaringClass == beanClass) {
                    result.put(method.getName(), method);
                }
            }
        }
        return result;
    }

    public static @Nullable Method findSetter(@NotNull Class<?> beanClass, @NotNull Field field) {
        String name = field.getName();
        String setterName = "set" + IdeStringUtils.capitalize(name);
        try {
            return beanClass.getMethod(setterName, field.getType());
        } catch (NoSuchMethodException e) {
            //TODO : Log
            return null;
        }
    }

    public static @Nullable Method findSetter(@NotNull Class<?> beanClass, @NotNull Method method) {
        String name = extractFieldNameFromMethod(method);
        String setterName = "set" + IdeStringUtils.capitalize(name);
        try {
            return beanClass.getMethod(setterName, method.getReturnType());
        } catch (NoSuchMethodException e) {
            //TODO : Log
            return null;
        }
    }

    public static @Nullable Method findGetter(@NotNull Class<?> beanClass, @NotNull Field field) {
        String name = field.getName();
        String getterName = "get" + IdeStringUtils.capitalize(name);
        try {
            return beanClass.getMethod(getterName);
        } catch (NoSuchMethodException e) {
            //TODO : Log
            return null;
        }
    }

    //TODO : work with "isXXX"
    public static @Nullable Method findGetter(@NotNull Class<?> beanClass, @NotNull Method method) {
        String name = extractFieldNameFromMethod(method);
        String getterName = "get" + IdeStringUtils.capitalize(name);
        try {
            return beanClass.getMethod(getterName);
        } catch (NoSuchMethodException e) {
            //TODO : Log
            return null;
        }
    }

    public static String extractFieldNameFromMethod(@NotNull Method method) {
        String methodName = method.getName();
        if (methodName.startsWith("get")) {
            return IdeStringUtils.lower(methodName.substring(3));
        }

        if (methodName.startsWith("is")) {
            return IdeStringUtils.lower(methodName.substring(2));
        }

        return IdeStringUtils.lower(methodName);
    }

    public static <T extends Enum<T>> @Nullable T enumFromString(@NotNull Class<T> enumClass,
                                                                 @NotNull String name) {
        for (T constant : enumClass.getEnumConstants()) {
            if (constant.name().equalsIgnoreCase(name)) {
                try {
                    return Enum.valueOf(enumClass, name);
                } catch (Exception ex) {
                    return null;
                }
            }
        }
        return null;
    }
}
