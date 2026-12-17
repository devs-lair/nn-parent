package devs.lair.idenn.ui;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Locale;
import java.util.ResourceBundle;

public class IdeStrings {

    public static final ResourceBundle bundle = ResourceBundle.getBundle("idenn-i18n", Locale.getDefault());

    public static @Nullable String getByKey(@NotNull String key) {
        return bundle.containsKey(key) ? bundle.getString(key) : null;
    }

    public interface Titles {
        String FRAME_TITLE = bundle.getString("title.Idenn");
    }

    public interface Actions {
        String OPEN_PROJECT = bundle.getString("action.Open");
        String OPEN_TOOLTIP = bundle.getString("action.Open.tooltip");
        String OPEN_MNEMONIC = bundle.getString("action.Open.mnemonic");
        String NEW = bundle.getString("action.New");
        String NEW_TOOLTIP = bundle.getString("action.New.tooltip");
        String NEW_MNEMONIC = bundle.getString("action.New.mnemonic");
        String SAVE = bundle.getString("action.Save");
        String SAVE_TOOLTIP = bundle.getString("action.Save.tooltip");
        String SAVE_MNEMONIC = bundle.getString("action.Save.mnemonic");

        String CLOSE = bundle.getString("action.Close");
        String CLOSE_TOOLTIP = bundle.getString("action.Close.tooltip");
        String CLOSE_MNEMONIC = bundle.getString("action.Close.mnemonic");
        String REMOVE_PROJECT_ITEM = bundle.getString("action.RemoveItem");
        String REMOVE_PROJECT_ITEM_TOOLTIP = bundle.getString("action.RemoveProjectItem.tooltip");
        String ADD_PROJECT_ITEM = bundle.getString("action.AddItem");
        String ADD_PROJECT_ITEM_TOOLTIP = bundle.getString("action.AddProjectItem.tooltip");
        String CLONE_PROJECT_ITEM = bundle.getString("action.CloneItem");
        String CLONE_PROJECT_ITEM_TOOLTIP = bundle.getString("action.CloneProjectItem.tooltip");
        String COLLAPSE_PROJECT_TREE = bundle.getString("action.CollapseAll");
        String EXPAND_PROJECT_TREE = bundle.getString("action.ExpandAll");
        String RENAME = bundle.getString("action.Rename");
        String RENAME_TOOLTIP = bundle.getString("action.Rename.tooltip");
        String EDIT = bundle.getString("action.Edit.name");
        String EDIT_TOOLTIP = bundle.getString("action.Edit.tooltip");
    }

    public interface Menus {
        String FILE = bundle.getString("menu.File");
        String FILE_MNEMONIC = bundle.getString("menu.File.mnemonic");
    }

    public interface Labels {
        String READY = bundle.getString("labels.ready");
        String SELECT_PROJECT_ITEM = bundle.getString("labels.selectProjectToOpenIt");
        String NOT_SET = bundle.getString("labels.notSet");
    }

    public interface Project {
        String CATEGORY_MODELS_LABEL = bundle.getString("project.category.models");
        String CATEGORY_ENGINES_LABEL = bundle.getString("project.category.engines");
        String CATEGORY_BUILDS_LABEL = bundle.getString("project.category.builds");
        String CATEGORY_DATASETS_LABEL = bundle.getString("project.category.datasets");
        String CATEGORY_TRAINS_LABEL = bundle.getString("project.category.trains");

        String ITEM_MODEL_LABEL = bundle.getString("project.item.model");
        String ITEM_ENGINE_LABEL = bundle.getString("project.item.engine");
        String ITEM_BUILD_LABEL = bundle.getString("project.item.build");
        String ITEM_DATASET_LABEL = bundle.getString("project.item.dataset");
        String ITEM_TRAIN_LABEL = bundle.getString("project.item.train");

        String PROJECT_TREE = bundle.getString("project.labels.projectTree");
    }

    public interface Buttons {
        String CANCEL = bundle.getString("buttons.cancel");
        String ADD = bundle.getString("buttons.add");
        String OK = bundle.getString("buttons.ok");
    }

    public interface Dialogs {
        String ADD_PROJECT_ITEM_DIALOG = bundle.getString("dialogs.AddProjectItem.title");
        String RENAME = bundle.getString("dialogs.rename.title");
    }
}
