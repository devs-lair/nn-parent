package devs.lair.idenn.model.project;

import devs.lair.idenn.actions.IdeSimpleAction;
import devs.lair.idenn.bus.RenameProjectItemEvent;
import devs.lair.idenn.ui.IdeColors;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.bind.impl.BindExpandPanel;
import devs.lair.idenn.ui.componets.bind.impl.BindLabel;
import devs.lair.idenn.ui.componets.bind.impl.BindPanel;
import devs.lair.idenn.ui.componets.toolbar.IdeComponentToolBar;
import devs.lair.idenn.ui.dialogs.RenameDialog;
import devs.lair.nn.impl.model.network.MultiLayerNetwork;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NetworkModel;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.kordamp.ikonli.coreui.CoreUiFree;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.font.TextAttribute;
import java.util.Collections;

public class ProjectModelItemComponent extends BindPanel {
    @NotNull
    private final ProjectItem<?> parentItem;
    private final NetworkModel network;

    public ProjectModelItemComponent(@NotNull ProjectItem<?> parentItem, @NotNull NetworkModel network) {
        this.parentItem = parentItem;
        this.network = network;

        setFocusable(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(0, IdeSizes.SMALL_IDENT, 0, 0));

        if (network instanceof MultiLayerNetwork multiLayerNetwork) {
            addNetworkParametersPanel();
            for (int i = 0; i < network.getLayersCount(); i++) {
                addLayerPanel(network.getLayerAt(i), i);
            }

            addObservableBean(multiLayerNetwork);
        } else {
            //no op now
        }

        add(Box.createVerticalGlue());
    }

    private void addLayerPanel(@NotNull LayerModel layer, int index) {
        JLabel layerLabel = new JLabel("%s (Neuron count = %d)".formatted(fetchLayerName(layer, index), layer.getNeuronsCount()));
        JPanel layerPanel = BeanUI.createFormForBean(layer, false);

        BindExpandPanel layerExpandPanel = new BindExpandPanel(layerLabel, layerPanel);
        add(layerExpandPanel);
    }

    private String fetchLayerName(@NotNull LayerModel layer, int index) {
        return switch (layer.getType()) {
            case INPUT -> "Input Layer";
            case OUTPUT -> "Output Layer";
            case DENSE -> "Dense Layer #" + index;
        };
    }

    private void addNetworkParametersPanel() {
        BindLabel networkName = new BindLabel(() -> "Neuron network '%s'".formatted(network.getName()));
        networkName.setName("name");

        BindPanel headerPanel = new BindPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.X_AXIS));
        headerPanel.setFocusable(false);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, IdeColors.MENU_BORDER_COLOR),
                BorderFactory.createEmptyBorder(0, 0, IdeSizes.SMALL_IDENT / 2, 0)));
        headerPanel.add(networkName);
        headerPanel.add(new NetworkToolbar(this));
        headerPanel.add(Box.createHorizontalGlue());

        Font font = networkName.getFont();
        font = font.deriveFont(Collections.singletonMap(TextAttribute.WEIGHT, TextAttribute.WEIGHT_BOLD));
        networkName.setFont(font);

        JPanel networkParametersPanel = BeanUI.createFormForBean(network, false);

        add(headerPanel);
        add(Box.createVerticalStrut(IdeSizes.SMALL_IDENT));
        add(networkParametersPanel);
    }

    private class NetworkToolbar extends IdeComponentToolBar {

        public NetworkToolbar(@NotNull JComponent ownerComponent) {
            super(ownerComponent);

            setOrientation(SwingConstants.HORIZONTAL);
            setFloatable(false);

            add(new IdeSimpleAction("Rename network", IdeIcons.getIcon(CoreUiFree.PENCIL)) {
                @Override
                public void actionPerformed(ActionEvent e) {
                    RenameDialog dialog = new RenameDialog(network);
                    dialog.setVisible(true);

                    if (!dialog.isCanceled()) {
                        String newName = dialog.getResult();
                        String oldName = network.getName();
                        network.setName(newName);

                        EventBus.getDefault().post(new RenameProjectItemEvent(parentItem));
                        postEvent(e, "Project Item was renamed, old name = '%s', new name = '%s'".
                                formatted(oldName, newName));
                    }
                }
            });
        }
    }
}
