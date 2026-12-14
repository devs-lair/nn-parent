package devs.lair.idenn.ui.project;

import devs.lair.idenn.IdeMainFrame;
import devs.lair.idenn.actions.IdeActions;
import devs.lair.idenn.bus.ProjectItemEvent;
import devs.lair.idenn.bus.RenameProjectItemEvent;
import devs.lair.idenn.model.project.ProjectCategory;
import devs.lair.idenn.model.project.ProjectItem;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.componets.IdePopupMenu;
import devs.lair.idenn.ui.componets.tree.IdeTreeCellRenderer;
import devs.lair.idenn.ui.keys.IdeUIKeys;
import devs.lair.idenn.ui.keys.IdeUiNames;
import devs.lair.idenn.ui.maincontent.HasTabComponent;
import devs.lair.idenn.ui.project.actions.*;
import devs.lair.idenn.ui.project.nodes.ProjectItemNode;
import devs.lair.idenn.ui.project.nodes.ProjectTreeCategoryNode;
import devs.lair.idenn.ui.project.nodes.ProjectTreeRoot;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import javax.swing.tree.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.UUID;

public class ProjectTree extends JTree {
    private ProjectTreeRoot root;

    public ProjectTree() {
        setModel(new DefaultTreeModel(createTree()));

        setName(IdeUiNames.PROJECT_TREE);
        setRootVisible(false);
        setBorder(BorderFactory
                .createEmptyBorder(0, IdeSizes.SMALL_IDENT, 0, IdeSizes.MEDIUM_IDENT));
        setComponentPopupMenu(createPopup());

        setCellRenderer(new IdeTreeCellRenderer());
        getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);

        addTreeSelectionListener(e ->
                IdeActions.updateActions(IdeUIKeys.PROJECT_TREE));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() == 1 && e.getClickCount() == 2) {
                    IdeActions.getAction(EditProjectItemAction.class)
                            .actionPerformed(new ActionEvent(this, 0, null));
                }
            }
        });

        expandAll();

        EventBus.getDefault().register(this);
    }

    public void openSelectedItem() {
        DefaultMutableTreeNode selectedNode = getSelectedNode();
        if (selectedNode == null) {
            return;
        }

        Object userObject = selectedNode.getUserObject();
        if (userObject instanceof HasTabComponent hasTabComponent) {
            IdeMainFrame.getByKeyOrThrow(IdeUIKeys.MAIN_CONTENT).open(hasTabComponent);
        }
    }

    public @NotNull DefaultTreeModel getMyModel() {
        return (DefaultTreeModel) getModel();
    }

    private TreeNode createTree() {
        root = new ProjectTreeRoot();
        Arrays.stream(ProjectCategory.values()).forEach(
                type -> root.add(new ProjectTreeCategoryNode(type)));

        return root;
    }

    private JPopupMenu createPopup() {
        IdePopupMenu popupMenu = new IdePopupMenu(this);

        //KeyStroke register by toolbar
        popupMenu.add(IdeActions.getAction(AddProjectItemAction.class), false);
        popupMenu.add(IdeActions.getAction(RemoveProjectItemAction.class), false);
        popupMenu.add(IdeActions.getAction(EditProjectItemAction.class), false);
        popupMenu.add(IdeActions.getAction(CloneProjectItemAction.class), false);

        //Only popup items
        popupMenu.add(IdeActions.getAction(RenameProjectItemAction.class));

        return popupMenu;
    }

    public @Nullable DefaultMutableTreeNode getSelectedNode() {
        TreePath selectionPath = getSelectionPath();
        if (selectionPath == null) {
            return null;
        }

        return (DefaultMutableTreeNode) selectionPath.getLastPathComponent();
    }

    public void expandAll() {
        for (int i = 0; i < getRowCount(); i++) {
            expandRow(i);
        }
    }

    public void collapseAll() {
        collapseAll(new TreePath(root));
    }

    private void collapseAll(@NotNull TreePath parent) {
        TreeNode node = (TreeNode) parent.getLastPathComponent();

        for (Enumeration<?> e = node.children(); e.hasMoreElements(); ) {
            TreeNode child = (TreeNode) e.nextElement();
            TreePath path = parent.pathByAddingChild(child);
            collapseAll(path);
        }

        if (!(node instanceof ProjectTreeRoot)) {
            collapsePath(parent);
        }
    }

    public @NotNull TreePath addItem(@NotNull ProjectItem<?> projectItem) {
        ProjectTreeCategoryNode categoryNode = findCategoryNode(projectItem.getType().getCategory());
        ProjectItemNode projectItemNode = new ProjectItemNode(projectItem);
        getMyModel().insertNodeInto(projectItemNode, categoryNode, categoryNode.getChildCount());
        TreeNode[] pathToRoot = getMyModel().getPathToRoot(projectItemNode);
        return new TreePath(pathToRoot);
    }

    private @NotNull ProjectTreeCategoryNode findCategoryNode(@NotNull ProjectCategory category) {
        for (int i = 0; i < root.getChildCount(); i++) {
            TreeNode childAt = root.getChildAt(i);
            if (childAt instanceof ProjectTreeCategoryNode categoryNode && categoryNode.getType() == category) {
                return categoryNode;
            }
        }

        throw new IllegalStateException("Category '%s' not found".formatted(category.getName()));
    }

    public void removeItem(@NotNull ProjectItemNode projectItemNode) {
        getMyModel().removeNodeFromParent(projectItemNode);
        projectItemNode.getProjectItem().dispose();
    }

    public void updateNode(@NotNull ProjectItemNode projectItemNode) {
        getMyModel().nodeChanged(projectItemNode);
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onEvent(@NotNull ProjectItemEvent event) {
        if (event instanceof RenameProjectItemEvent) {
            UUID uuid = event.getProjectItem().getUuid();
            ProjectItemNode nodeByUiid = findNodeByContentUiid(root, uuid);
            if (nodeByUiid != null) {
                updateNode(nodeByUiid);
            }
        }
    }

    private @Nullable ProjectItemNode findNodeByContentUiid(@NotNull TreeNode root, @NotNull UUID uuid) {
        for (int i = 0; i < root.getChildCount(); i++) {
            TreeNode childAt = root.getChildAt(i);
            if (childAt instanceof ProjectItemNode itemNode
                    && itemNode.getProjectItem().getUuid().equals(uuid)) {
                return itemNode;
            } else if (childAt instanceof ProjectTreeCategoryNode) {
                return findNodeByContentUiid(childAt, uuid);
            }
        }

        return null;
    }

    //    @Override
//    public void propertyChange(@NotNull PropertyChangeEvent evt) {
//        if (evt instanceof BindPropertyChangeEvent bindPropertyChangeEvent
//                && ("name").equals(bindPropertyChangeEvent.getPropertyName())) {
//
//            Object source = bindPropertyChangeEvent.getSource();
//            if (source instanceof UuidHolder uuidHolder) {
//                ProjectItemNode itemNode = findNodeByContentUiid(root, uuidHolder.getUuid());
//                if (itemNode != null) {
//                    updateNode(itemNode);
//                    IdeMainFrame.getByKeyOrThrow(IdeUIKeys.MAIN_CONTENT)
//                            .getTabs().onRename(itemNode.getProjectItem());
//                }
//            }
//        }
//    }
//
}