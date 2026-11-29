package devs.lair.idenn.ui.keys;

import devs.lair.idenn.IdeMainFrame;
import devs.lair.idenn.ui.maincontent.MainContentComponent;
import devs.lair.idenn.ui.project.ProjectComponent;
import devs.lair.idenn.ui.project.ProjectTree;

public interface IdeUIKeys {
    UiKey<ProjectTree> PROJECT_TREE = new UiKey<>(IdeUiNames.PROJECT_TREE);
    UiKey<ProjectComponent> PROJECT_COMPONENT = new UiKey<>(IdeUiNames.PROJECT_COMPONENT);
    UiKey<IdeMainFrame> MAIN_FRAME = new UiKey<>(IdeUiNames.MAIN_FRAME);
    UiKey<MainContentComponent> MAIN_CONTENT = new UiKey<>(IdeUiNames.MAIN_CONTENT);
}

