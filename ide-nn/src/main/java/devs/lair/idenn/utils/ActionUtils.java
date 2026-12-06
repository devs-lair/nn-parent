package devs.lair.idenn.utils;

import devs.lair.idenn.actions.IdeAction;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;


public class ActionUtils {
    private static final Logger LOG = LoggerFactory.getLogger(ActionUtils.class);

    private ActionUtils() {
    }

    public static void registerIdeActionKeyStroke(@NotNull IdeAction ideAction,
                                                  @NotNull JComponent component) {
        KeyStroke mainKeyStroke = ideAction.getKey();
        ActionMap actionMap = component.getActionMap();
        InputMap inputMap = component.getInputMap(JComponent.WHEN_FOCUSED);

        List<KeyStroke> keyStrokes = new ArrayList<>();
        if (mainKeyStroke != null) {
            keyStrokes.add(mainKeyStroke);
        }

        keyStrokes.addAll(ideAction.getAlternativeKeyStrokes());

        if (!keyStrokes.isEmpty()) {
            actionMap.put(ideAction.getId(), ideAction);
        }

        for (KeyStroke stroke : keyStrokes) {
            Object existAction = inputMap.get(stroke);
            if (existAction != null) {
                String logMessage = ("Component (%s) has action on keystroke ('%s') yet. " +
                        "Will be overridden by action %s").formatted(
                        component.getName() == null ? "Unnamed" : component.getName(),
                        stroke.toString(),
                        ideAction.getId());

                LOG.warn(logMessage);
            }

            inputMap.put(stroke, ideAction.getId());
        }
    }
}