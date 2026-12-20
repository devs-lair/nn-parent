package devs.lair.idenn.utils;

import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;
import java.awt.font.TextAttribute;
import java.util.Collections;

public class FontUtils {

    private FontUtils() {

    }

    public static void makeBoldForComponent(@NotNull JComponent component) {
        Font font = component.getFont();
        font = font.deriveFont(Collections.singletonMap(TextAttribute.WEIGHT, TextAttribute.WEIGHT_BOLD));
        component.setFont(font);
    }
}
