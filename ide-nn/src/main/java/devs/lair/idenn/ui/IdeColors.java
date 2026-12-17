package devs.lair.idenn.ui;

import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class IdeColors {
    public static final UIDefaults defaults = UIManager.getDefaults();
    public static final Color MENU_BACKGROUND = defaults.getColor("MenuBar.background");
    public static final Color MENU_BORDER_COLOR = defaults.getColor("MenuBar.borderColor");

    public static final Color DEFAULT_BORDER_COLOR = defaults.getColor("ToolBar.light");
    public static final Color DEFAULT_BACKGROUND = defaults.getColor("Panel.background");

    //TODO : need color
    public static final Color DEFAULT_SELECT_COLOR = defaults.getColor("Button.select");
    public static final Color TREE_BACKGROUND = defaults.getColor("Tree.background");
    public static final Color TOGGLE_BUTTON_BACKGROUND = defaults.getColor("ToggleButton.background");

    public static final Color ERROR_TEXT_COLOR = Color.decode("#db5c5c");
    public static final Color ERROR_BACKGROUND_DARK = Color.decode("#472b2b");
    public static final Color ERROR_BACKGROUND = ERROR_TEXT_COLOR;
    public static final Color DISABLED_TEXT_COLOR = defaults.getColor("Button.disabledText");

    private IdeColors() {
        throw new IllegalStateException();
    }

    public static @NotNull Color getColor(@NotNull String key, @NotNull Color defaultColor) {
        Color color = defaults.getColor(key);
        return color == null ? defaultColor : color;
    }

    public static @NotNull Color getColor(@NotNull String key) {
        return Objects.requireNonNull(defaults.getColor(key),
                "Color is null for key = %s".formatted(key));
    }

    //TODO : to ColorUtil
    public static String getHexColor(Color color) {
        return String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
    }
}
