package devs.lair.idenn.ui.dialogs;

import devs.lair.idenn.ui.IdeStrings;
import devs.lair.idenn.ui.componets.bind.BeanUI;
import devs.lair.idenn.ui.componets.validate.ErrorTextHolder;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;

public class DtoDialog<D extends ValidateDto> extends IdeDialog<D> {
    private final D dto;

    public DtoDialog(@NotNull String title, @NotNull D dto) {
        super(title, true, true);
        this.dto = dto;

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
    public D getResult() {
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