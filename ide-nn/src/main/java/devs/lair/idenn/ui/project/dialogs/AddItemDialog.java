package devs.lair.idenn.ui.project.dialogs;

import devs.lair.idenn.services.ProjectItemService;
import devs.lair.idenn.ui.IdeSizes;
import devs.lair.idenn.ui.IdeStrings;
import devs.lair.idenn.ui.dialogs.IdeDialog;
import devs.lair.idenn.ui.project.items.ProjectItem;
import devs.lair.idenn.ui.project.items.ProjectItemType;
import devs.lair.idenn.utils.DocumentAdapter;
import devs.lair.idenn.utils.GridBagHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class AddItemDialog extends IdeDialog<ProjectItem<?>> {
    private final ProjectItemType preferType;
    private JTextField nameTextField;
    private JComboBox<?> typeCombox;
    private ProjectItem<?> result;

    public AddItemDialog(@Nullable ProjectItemType preferType) {
        super(IdeStrings.Dialogs.ADD_PROJECT_ITEM_DIALOG, true, true);

        this.preferType = preferType;

        setOkButtonText(IdeStrings.Buttons.ADD);
        getOkButton().setEnabled(false);

        init();
    }

    @Override
    public void createCenterPanel() {
        JPanel centerPanel = getCenterPanel();
        centerPanel.setLayout(new GridBagLayout());

        GridBagHelper helper = new GridBagHelper();
        helper.nextCell().gap(IdeSizes.SMALL_IDENT).alignLeft();

        centerPanel.add(new JLabel("Name"), helper.get());

        helper.nextCell().fillHorizontally();
        centerPanel.add(creteNameTextField(), helper.get());

        helper.nextRow().nextCell().gap(IdeSizes.SMALL_IDENT).alignLeft();
        centerPanel.add(new JLabel("Type"), helper.get());

        helper.nextCell().fillHorizontally();
        centerPanel.add(createProjectItemTypeComboBox(preferType), helper.get());
    }

    private @NotNull JTextField creteNameTextField() {
        nameTextField = new JTextField(10);
        nameTextField.getDocument().addDocumentListener((DocumentAdapter) e ->
                getOkButton().setEnabled(!nameTextField.getText().isBlank()));
        nameTextField.addActionListener(e -> doMainAction());
        return nameTextField;
    }

    private @NotNull JComponent createProjectItemTypeComboBox(@Nullable ProjectItemType preferType) {
        typeCombox =
                new JComboBox<>(new DefaultComboBoxModel<>(ProjectItemType.values()));
        typeCombox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                if (value instanceof ProjectItemType type) {
                    label.setText(type.getName());
                    label.setIcon(type.getIcon());
                    label.setIconTextGap(IdeSizes.SMALL_IDENT);
                } else {
                    label.setIcon(null);
                }
                return label;
            }
        });

        if (preferType != null) {
            typeCombox.setSelectedItem(preferType);
        }

        return typeCombox;
    }

    @Override
    public ProjectItem<?> getResult() {
        return result;
    }

    @Override
    protected boolean doValidate() {
        return !nameTextField.getText().isBlank();
    }

    @Override
    public void doMainAction() {
        if (!doValidate()) {
            return;
        }

        result = ProjectItemService.getInstance()
                .createProjectItem(nameTextField.getText(),
                        (ProjectItemType) Objects.requireNonNull(typeCombox.getSelectedItem()));
        dispose();
    }
}