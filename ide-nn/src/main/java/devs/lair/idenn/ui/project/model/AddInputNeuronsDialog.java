package devs.lair.idenn.ui.project.model;

import devs.lair.idenn.ui.IdeStrings;
import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.validate.ErrorTextHolder;
import devs.lair.idenn.ui.dialogs.IdeDialog;
import devs.lair.idenn.ui.project.model.dto.AddInputNeuronsDto;

import javax.swing.*;
import java.awt.*;

@Deprecated
public class AddInputNeuronsDialog extends IdeDialog<AddInputNeuronsDto> {
    private final AddInputNeuronsDto dto;

    protected AddInputNeuronsDialog() {
        super("Add New Neurons", true, true);
        this.dto = new AddInputNeuronsDto();

        setOkButtonText(IdeStrings.Buttons.ADD);
        createCenterPanel();
    }

    @Override
    protected void createCenterPanel() {
        JPanel formForBean = BeanUI.createFormForBean(dto, true);
        formForBean.addPropertyChangeListener(ErrorTextHolder.ERROR_TEXT,
                evt -> getOkButton().setEnabled(evt.getNewValue() == null));

        JPanel centerPanel = getCenterPanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(formForBean, BorderLayout.NORTH);
        pack();

        //TODO : think about bottom padding (now 120) and dialog grow up
        setSize(new Dimension((int) (getSize().getWidth()),
                (int) (formForBean.getPreferredSize().getHeight() + 120)));
    }

    @Override
    public AddInputNeuronsDto getResult() {
        return dto;
    }

    @Override
    protected void doMainAction() {
        if (!doValidate()) {
            return;
        }

        dispose();
    }

    @Override
    protected boolean doValidate() {
        return dto.validate();
    }
}
