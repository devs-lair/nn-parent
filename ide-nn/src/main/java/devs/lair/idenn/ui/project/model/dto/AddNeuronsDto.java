package devs.lair.idenn.ui.project.model.dto;

import devs.lair.idenn.ui.dialogs.ValidateDto;
import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.annotations.UiEnumExclude;
import devs.lair.nn.impl.annotations.UiIntBounds;
import devs.lair.nn.intefaces.abstracts.BaseNeuronParameters;
import devs.lair.nn.intefaces.enums.NeuronType;
import org.jetbrains.annotations.NotNull;

@UiBinds(value = {
        @UiBind(getterName = "getNeuronCount", nullable = false),
        @UiBind(getterName = "getNeuronType", nullable = false),

        @UiBind(type = UiBind.UiType.HEADER, title = "neuronParameters"),
        @UiBind(getterName = "getWeightInitStrategy"),
        @UiBind(getterName = "getActivationFunction")}
)

public class AddNeuronsDto extends BaseNeuronParameters implements ValidateDto {
    private NeuronType neuronType = NeuronType.SIMPLE;
    private int neuronCount = 1;

    @UiEnumExclude({"INPUT"})
    public NeuronType getNeuronType() {
        return neuronType;
    }

    public void setNeuronType(@NotNull NeuronType neuronType) {
        this.neuronType = neuronType;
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
