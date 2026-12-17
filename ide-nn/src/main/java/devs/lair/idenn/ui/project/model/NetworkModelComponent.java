package devs.lair.idenn.ui.project.model;

import devs.lair.idenn.actions.IdeSimpleAction;
import devs.lair.idenn.bus.RenameProjectItemEvent;
import devs.lair.idenn.ui.IdeColors;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.bind.impl.BindLabel;
import devs.lair.idenn.ui.componets.bind.impl.BindPanel;
import devs.lair.idenn.ui.componets.toolbar.IdeComponentToolBar;
import devs.lair.idenn.ui.project.dialogs.RenameDialog;
import devs.lair.idenn.ui.project.items.ProjectItem;
import devs.lair.nn.impl.model.network.MultiLayerNetwork;
import devs.lair.nn.intefaces.item.NameHolder;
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

import static java.awt.GridBagConstraints.BOTH;
import static java.awt.GridBagConstraints.WEST;

public class NetworkModelComponent extends JScrollPane {
    @NotNull
    private final ProjectItem<?> parentItem;
    private final NetworkModel network;
    private final BindPanel mainPanel;
    private final GridBagConstraints c;

    public NetworkModelComponent(@NotNull ProjectItem<?> parentItem, @NotNull NetworkModel network) {
        this.parentItem = parentItem;
        this.network = network;
        this.mainPanel = new BindPanel();
        this.c = createBagConstrains();

        setFocusable(false);
        setBorder(null);
        getViewport().setBorder(null);

        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, IdeSizes.SMALL_IDENT, 0, 0));

        if (network instanceof MultiLayerNetwork multiLayerNetwork) {
            addNetworkParametersPanel();
            for (int i = 0; i < network.getLayersCount(); i++) {
                LayerModel layer = network.getLayerAt(i);

                c.gridy++;
                mainPanel.add(new LayerComponent(layer, i), c);
            }

            c.weighty = 1;
            mainPanel.add(new JLabel(), c);
            mainPanel.addObservableBean(multiLayerNetwork);
        } else {
            //no op now
        }

        setViewportView(mainPanel);
    }

    private GridBagConstraints createBagConstrains() {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.weightx = 0;
        constraints.weighty = 0;
        constraints.fill = BOTH;
        constraints.anchor = WEST;
        constraints.weightx = 1.0;


        return constraints;
    }

    private void addNetworkParametersPanel() {
        BindLabel networkName = new BindLabel(() -> "Neuron network '%s'".formatted(network.getName()));
        networkName.setName(NameHolder.NAME_FIELD);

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

        mainPanel.add(headerPanel, c);

        c.gridy++;
        c.insets = new Insets(IdeSizes.SMALL_IDENT, 0, 0, 0);
        mainPanel.add(networkParametersPanel, c);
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
