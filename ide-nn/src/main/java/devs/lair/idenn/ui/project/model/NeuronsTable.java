package devs.lair.idenn.ui.project.model;

import devs.lair.nn.intefaces.model.LayerModel;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class NeuronsTable extends JTable {
    private final LayerModel layer;

    public NeuronsTable(@NotNull LayerModel layer) {
        this.layer = layer;

        setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        setShowGrid(true);

        DefaultTableModel model = new DefaultTableModel() {
        };

        //getTableHeader().setReorderingAllowed(false);
    }
}
