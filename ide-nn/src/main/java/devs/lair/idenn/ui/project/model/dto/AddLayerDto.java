package devs.lair.idenn.ui.project.model.dto;

import devs.lair.idenn.ui.dialogs.ValidateDto;
import devs.lair.nn.impl.annotations.UiBind;
import devs.lair.nn.impl.annotations.UiBinds;
import devs.lair.nn.impl.annotations.UiEnumExclude;
import devs.lair.nn.impl.annotations.UiIntBounds;
import devs.lair.nn.impl.factory.LayerFactory;
import devs.lair.nn.impl.factory.NeuronFactory;
import devs.lair.nn.impl.model.layers.BasicLayer;
import devs.lair.nn.intefaces.abstracts.BaseNeuronParameters;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NeuronParameters;
import devs.lair.nn.intefaces.model.NeuronParametersHolder;
import org.jetbrains.annotations.NotNull;

@UiBinds(value = {
        @UiBind(getterName = "getType", nullable = false),
        @UiBind(getterName = "getNeuronCount", nullable = false),
        @UiBind(getterName = "getNeuronType", nullable = false),
        @UiBind(type = UiBind.UiType.HEADER, title = "neuronParameters"),
        @UiBind(getterName = "getWeightInitStrategy"),
        @UiBind(getterName = "getActivationFunction")}
)

public class AddLayerDto extends BaseNeuronParameters implements ValidateDto {
    private LayerType type = LayerType.DENSE;
    private NeuronType neuronType = NeuronType.SIMPLE;
    private int neuronCount = 1;

    @UiEnumExclude({"INPUT", "OUTPUT"})
    public LayerType getType() {
        return type;
    }

    public void setType(@NotNull LayerType type) {
        this.type = type;
    }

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

    //TODO : if neuron count is huge - it's very long time, need show sync dialog
    public @NotNull LayerModel createLayer() {
        if (!validate()) {
            throw new IllegalStateException("Dto is not valid");
        }

        LayerModel layer = LayerFactory.createLayer(type);

        if (layer instanceof BasicLayer basicLayer) {
            basicLayer.addNeurons(neuronCount, neuronType);
        } else { //maybe useless branch
            for (int i = 0; i < neuronCount; i++) {
                layer.addNeuron(NeuronFactory.createNeuron(neuronType));
            }
        }

        if (layer instanceof NeuronParametersHolder holder) {
            NeuronParameters neuronParameters = holder.getNeuronParameters();
            if (neuronParameters instanceof BaseNeuronParameters baseNeuronParameters) {
                baseNeuronParameters.merge(this.getNeuronParameters());
            }
        }

        return layer;
    }
}
