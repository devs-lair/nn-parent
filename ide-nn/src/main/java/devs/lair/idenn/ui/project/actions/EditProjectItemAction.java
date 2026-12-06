package devs.lair.idenn.ui.project.actions;

import devs.lair.idenn.IdeMainFrame;
import devs.lair.idenn.actions.IdeAction;
import devs.lair.idenn.actions.UpdatableAction;
import devs.lair.idenn.ui.IdeIcons;
import devs.lair.idenn.ui.IdeStrings;
import devs.lair.idenn.ui.keys.IdeUIKeys;
import devs.lair.idenn.ui.keys.UiKey;
import devs.lair.idenn.ui.project.ProjectTree;
import devs.lair.idenn.ui.project.nodes.ProjectItemNode;
import devs.lair.idenn.ui.project.nodes.ProjectTreeCategoryNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.kordamp.ikonli.coreui.CoreUiFree;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class EditProjectItemAction extends IdeAction implements UpdatableAction {

    public EditProjectItemAction() {
        super(IdeStrings.Actions.EDIT,
                IdeStrings.Actions.EDIT_TOOLTIP,
                IdeIcons.getIcon(CoreUiFree.PENCIL),
                KeyStroke.getKeyStroke("F4"),
                null);

        setEnabled(false);
        addAlternativeKeyStoke(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0));
    }

    @Override
    public void actionPerformed(@NotNull ActionEvent e) {
        if (!isEnabled()) {
            return;
        }

        ProjectTree projectTree = IdeMainFrame.getByKeyOrThrow(IdeUIKeys.PROJECT_TREE);
        DefaultMutableTreeNode selectedNode = projectTree.getSelectedNode();

        if (selectedNode instanceof ProjectItemNode itemNode) {
            projectTree.openSelectedItem();
            postEvent(e, "Project item ('%s') was opened to edit".formatted(itemNode.getName()));
        }
    }

    @Override
    public void update(@Nullable Object object) {
        ProjectTree projectTree = IdeMainFrame.getByKey(IdeUIKeys.PROJECT_TREE);

        if (projectTree == null) {
            return;
        }

        DefaultMutableTreeNode selectedNode = projectTree.getSelectedNode();
        setEnabled(selectedNode != null && !(selectedNode instanceof ProjectTreeCategoryNode));
    }

    @Override
    public @NotNull UiKey<?> getOwnerComponentKey() {
        return IdeUIKeys.PROJECT_TREE;
    }
}
