package devs.lair.idenn.ui.componets.list;

import javax.swing.*;
import java.awt.*;

public class NotSetOnNullRenderer extends DefaultListCellRenderer {
private static final String NULL_LABEL = "NOT SET";

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                  boolean isSelected, boolean cellHasFocus) {
        return super.getListCellRendererComponent(list,
                value == null ? NULL_LABEL : value, index, isSelected, cellHasFocus);
    }
}


