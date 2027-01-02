package devs.lair.idenn.ui.project.model.dto;

import devs.lair.idenn.ui.dialogs.ValidateDto;
import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.annotations.UiIntBounds;
import devs.lair.nn.intefaces.enums.NeuronType;

@UiBinds(value = {
        @UiBind(getterName = "getNeuronCount", nullable = false),
        @UiBind(getterName = "getNeuronType", readonly = true)
})

public class AddInputNeuronsDto implements ValidateDto {
    private static final NeuronType neuronType = NeuronType.INPUT;
    private int neuronCount = 1;

    public NeuronType getNeuronType() {
        return neuronType;
    }

    public int getNeuronCount() {
        return neuronCount;
    }

    @UiIntBounds(min = 1)
    public void setNeuronCount(int neuronCount) {
        this.neuronCount = neuronCount;
    }

    public boolean validate() {
        return neuronCount >= 0;
    }
}
