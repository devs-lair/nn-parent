package devs.lair.idenn.ui.project.model;

import devs.lair.idenn.actions.IdeSimpleAction;
import devs.lair.idenn.bus.RenameProjectItemEvent;
import devs.lair.idenn.ui.IdeColors;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.IdeScrollPane;
import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.bind.impl.BindLabel;
import devs.lair.idenn.ui.componets.bind.impl.BindPanel;
import devs.lair.idenn.ui.componets.toolbar.IdeComponentToolBar;
import devs.lair.idenn.ui.project.dialogs.RenameDialog;
import devs.lair.idenn.ui.project.items.ProjectItem;
import devs.lair.idenn.utils.FontUtils;
import devs.lair.nn.impl.beans.ChildAddedEvent;
import devs.lair.nn.impl.beans.ChildMovedEvent;
import devs.lair.nn.impl.beans.ChildRemovedEvent;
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

import static java.awt.GridBagConstraints.BOTH;
import static java.awt.GridBagConstraints.WEST;

public class NetworkComponent extends BindPanel {
    private final ProjectItem<?> parentItem;
    private final NetworkModel network;
    private final GridBagConstraints c;
    private final BindPanel layersPanel;

    public NetworkComponent(@NotNull ProjectItem<?> parentItem,
                            @NotNull NetworkModel network) {
        this.parentItem = parentItem;
        this.network = network;
        this.c = createBagConstrains();
        this.layersPanel = new BindPanel(new GridBagLayout());

        setLayout(new GridBagLayout());
        setFocusable(false);
        setBorder(BorderFactory.createEmptyBorder(0,
                IdeSizes.SMALL_IDENT, 0, 0));

        //or only for MultilayerNetwork ?
        if (network instanceof MultiLayerNetwork multiLayerNetwork) {
            addBean(multiLayerNetwork);
            createHeader();
            createNetworkBody();
            createLayersPanel();
        }
    }

    private void createLayersPanel() {
        GridBagConstraints layerConstraints = createBagConstrains();
        for (LayerModel layer : network.getChildren()) {
            layersPanel.add(new LayerComponent(layer), layerConstraints);
            layerConstraints.gridy++;
        }

        layerConstraints.weighty = 1;
        add(new JLabel(), layerConstraints);

        c.gridy++;
        add(layersPanel, c);
    }

    private void createHeader() {
        BindPanel headerPanel = new BindPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.X_AXIS));
        headerPanel.setFocusable(false);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, IdeColors.MENU_BORDER_COLOR),
                BorderFactory.createEmptyBorder(0, 0, IdeSizes.SMALL_IDENT / 2, 0)));

        //@Nls, think about label...
        BindLabel networkName = new BindLabel(() -> "Neuron network '%s'".formatted(network.getName()));
        networkName.setName(NameHolder.FieldNames.NAME);
        FontUtils.makeBoldForComponent(networkName);

        headerPanel.add(networkName);
        headerPanel.add(new NetworkToolbar(this));
        headerPanel.add(Box.createHorizontalGlue());

        add(headerPanel, c);
    }

    private void createNetworkBody() {
        JPanel networkParametersPanel = BeanUI.createFormForBean(network, false);
        c.insets = new Insets(IdeSizes.SMALL_IDENT, 0, 0, 0);
        c.gridy++;
        add(networkParametersPanel, c);
    }

    @Override
    public void onChildAdded(@NotNull ChildAddedEvent event) {
        int index = event.getIndex();
        LayerModel newLayer = network.getLayerAt(index);
        GridBagLayout layout = (GridBagLayout) layersPanel.getLayout();

        GridBagConstraints bagConstrains = createBagConstrains();
        bagConstrains.gridy = index;

        layersPanel.add(new LayerComponent(newLayer), bagConstrains, index);

        for (int i = index + 1; i < layersPanel.getComponentCount(); i++) {
            Component componentAt = layersPanel.getComponent(i);
            GridBagConstraints constraints = layout.getConstraints(componentAt);
            constraints.gridy++;
            layout.setConstraints(componentAt, constraints);
        }

        revalidate();
        repaint();
    }

    @Override
    public void onChildRemoved(@NotNull ChildRemovedEvent childRemovedEvent) {
        int index = childRemovedEvent.getIndex();
        layersPanel.remove(index);
        GridBagLayout layout = (GridBagLayout) layersPanel.getLayout();

        for (int i = index; i < layersPanel.getComponentCount() - 1; i++) {
            Component componentAt = layersPanel.getComponent(i);
            GridBagConstraints constraints = layout.getConstraints(componentAt);
            constraints.gridy--;
            layout.setConstraints(componentAt, constraints);
        }

        revalidate();
        repaint();
    }

    @Override
    public void onChildMoved(@NotNull ChildMovedEvent childMovedEvent) {
        int fromIndex = childMovedEvent.getFromIndex();
        int toIndex = childMovedEvent.getToIndex();

        if (fromIndex < toIndex) {
            moveLayerDown(fromIndex, toIndex);
        } else {
            moveLayerUp(fromIndex, toIndex);
        }
    }

    //TODO : can be combine to one method and move more then 1 position (DnD implements)
    public void moveLayerUp(int fromIndex, int toIndex) {
        GridBagLayout layout = (GridBagLayout) layersPanel.getLayout();

        Component component = layersPanel.getComponent(fromIndex);
        GridBagConstraints targetConstrains = layout.getConstraints(component);
        targetConstrains.gridy--;

        Component before = layersPanel.getComponent(fromIndex - 1);
        GridBagConstraints beforeConstrains = layout.getConstraints(before);
        beforeConstrains.gridy++;

        layersPanel.remove(component);
        layersPanel.remove(before);

        layersPanel.add(component, targetConstrains, fromIndex - 1);
        layersPanel.add(before, beforeConstrains, fromIndex);

    }

    public void moveLayerDown(int fromIndex, int toIndex) {
        GridBagLayout layout = (GridBagLayout) layersPanel.getLayout();

        Component component = layersPanel.getComponent(fromIndex);
        GridBagConstraints targetConstrains = layout.getConstraints(component);
        targetConstrains.gridy++;

        Component after = layersPanel.getComponent(fromIndex + 1);
        GridBagConstraints afterConstrains = layout.getConstraints(after);
        afterConstrains.gridy--;

        layersPanel.remove(component);
        layersPanel.remove(after);

        layersPanel.add(after, afterConstrains, fromIndex);
        layersPanel.add(component, targetConstrains, fromIndex + 1);
    }

    public IdeScrollPane getScrollPane() {
        return new IdeScrollPane(this);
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
