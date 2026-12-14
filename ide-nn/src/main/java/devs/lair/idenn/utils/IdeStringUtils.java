package devs.lair.idenn.utils;

import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.stream.Collectors;

public class IdeStringUtils {
    private IdeStringUtils() {

    }
    public static String capitalize(@NotNull String text) {
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    public static @NotNull String separateCamelCaseName(@NotNull String name) {
        return Arrays.stream(capitalize(name).split("(?=[A-Z])"))
                .filter(word -> !word.isEmpty()).collect(Collectors.joining(" "));
    }

    public static String lower(@NotNull String text) {
        return text.substring(0, 1).toLowerCase() + text.substring(1);
    }
}
