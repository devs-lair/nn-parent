package devs.lair.idenn.ui.project.model;

import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

//ON FUTURE
public class NeuronsTable extends JTable {
    private final LayerModel layer;

    public NeuronsTable(@NotNull LayerModel layer) {
        this.layer = layer;

        setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        setShowGrid(true);


        Object[][] data = new Object[5][layer.getNeuronsCount()];
        String[] names = new String[layer.getNeuronsCount()];
        for (int i = 0; i < layer.getNeuronsCount(); i++) {
            NeuronModel neuronAt = layer.getNeuronAt(i);
            data[0][i] = neuronAt.getType();
            data[1][i] = neuronAt.isEnabled();

            names[i] = "#" + (i + 1);
        }

        DefaultTableModel model = new DefaultTableModel(data, names) {

        };

        setModel(model);

        setPreferredScrollableViewportSize(getPreferredSize());
        setFillsViewportHeight(true);
    }
}
