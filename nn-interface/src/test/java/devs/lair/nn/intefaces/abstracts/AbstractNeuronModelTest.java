package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.abstracts.proto.LayerWithParameters;
import devs.lair.nn.intefaces.abstracts.proto.NetworkWithParameters;
import devs.lair.nn.intefaces.abstracts.proto.TestNeuron;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.NetworkType;
import devs.lair.nn.intefaces.enums.NeuronType;
import devs.lair.nn.intefaces.enums.WeightInitStrategy;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NetworkModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AbstractNeuronModelTest {

    @Test
    @DisplayName("Create Instance")
    void createInstance() {
        AbstractNeuronModel neuronModel = new AbstractNeuronModel(NeuronType.BASIC) {
        };

        assertThat(neuronModel.getParent()).isNull();
        assertThat(neuronModel.getNeuronParameters().getActivationFunction()).isNull();
        assertThat(neuronModel.getNeuronParameters().getWeightInitStrategy()).isNull();
        assertThat(neuronModel.isEnabled()).isTrue();
        assertThat(neuronModel.getType()).isEqualTo(NeuronType.BASIC);
        assertThat(neuronModel.getNeuronParameters()).isNotNull();
    }

    @Test
    @DisplayName("Work with enabled")
    void workWithEnabled() {
        AbstractNeuronModel neuronModel = new AbstractNeuronModel(NeuronType.BASIC) {
        };

        assertThat(neuronModel.isEnabled()).isTrue();

        neuronModel.setEnabled(false);
        neuronModel.setEnabled(false);

        assertThat(neuronModel.isEnabled()).isFalse();
    }

    @Test
    @DisplayName("Link to Layer")
    void linkToLayer() {
        AbstractNeuronModel neuronModel = new AbstractNeuronModel(NeuronType.BASIC) {
        };

        AbstractLayerModel layerModel = new AbstractLayerModel(LayerType.DENSE) {
        };
        layerModel.addNeuron(neuronModel);

        assertThat(neuronModel.getParent()).isEqualTo(layerModel);

        neuronModel.setParent(null);
        neuronModel.setParent(null);
        assertThat(neuronModel.getParent()).isNull();
    }

    @Test
    @DisplayName("Link to Layer with parameters")
    void mergeParameters() {
        AbstractNeuronModel neuronModel = new AbstractNeuronModel(NeuronType.BASIC) {
        };
        assertThat(neuronModel.getNeuronParameters().getWeightInitStrategy()).isNull();

        neuronModel.getNeuronParameters().setWeightInitStrategy(WeightInitStrategy.XAVIER);
        assertThat(neuronModel.getNeuronParameters().getWeightInitStrategy()).isEqualTo(WeightInitStrategy.XAVIER);

        LayerWithParameters layerModel = new LayerWithParameters();
        layerModel.getNeuronParameters().setWeightInitStrategy(WeightInitStrategy.CUSTOM);

        AbstractNetworkModel network = new AbstractNetworkModel(NetworkType.MULTILAYER) {
        };
        network.addLayer(layerModel);

        layerModel.addNeuron(neuronModel);

        assertThat(neuronModel.getParent()).isEqualTo(layerModel);
        assertThat(neuronModel.getNeuronParameters().getWeightInitStrategy()).isEqualTo(WeightInitStrategy.XAVIER);
    }

    @Test
    @DisplayName("Relationships")
    void directCaleSetParent() {
        LayerModel firstLayer = new AbstractLayerModel(LayerType.DENSE) {
        };
        LayerModel secondLayer = new AbstractLayerModel(LayerType.DENSE) {
        };

        AbstractNeuronModel neuron = new AbstractNeuronModel(NeuronType.BASIC) {
        };

        firstLayer.addNeuron(neuron);

        assertThat(neuron.getParent()).isEqualTo(firstLayer);
        assertThat(firstLayer.indexOf(neuron)).isZero();

        neuron.setParent(secondLayer);
        assertThat(neuron.getParent()).isEqualTo(secondLayer);
        assertThat(secondLayer.indexOf(neuron)).isZero();
        assertThat(firstLayer.indexOf(neuron)).isLessThan(0);
    }

    @Test
    @DisplayName("toString()")
    void toStringTest() {
        TestNeuron testNeuron = new TestNeuron();
        assertThat(testNeuron).hasToString(AbstractNeuronModel.UNPARENT_NEURON);

        LayerModel layerModel = new LayerWithParameters();
        assertThat(layerModel).hasToString(AbstractLayerModel.UNPARENT_LAYER);

        AbstractNetworkModel networkModel = new NetworkWithParameters();
        assertThat(networkModel).hasToString("Network '%s'".formatted(NetworkModel.UNNAMED));

        String myNetwork = "MyNetwork";
        networkModel.setName(myNetwork);
        assertThat(networkModel).hasToString("Network '%s'".formatted(myNetwork));

        layerModel.addNeuron(testNeuron);
        assertThat(testNeuron).hasToString("Neuron number 0 of " + AbstractLayerModel.UNPARENT_LAYER);

        networkModel.addLayer(layerModel);
        assertThat(layerModel).hasToString("Layer number 0 of " + "Network '%s'".formatted(myNetwork));

        assertThat(testNeuron).hasToString("Neuron number 0 of Layer number 0 of " + "Network '%s'".formatted(myNetwork));
    }

    @Test
    @DisplayName("Copy constructor")
    void copyable() {
        AbstractNeuronModel original = new AbstractNeuronModel(NeuronType.BASIC) {};
        LayerModel layerModel = new AbstractLayerModel(LayerType.DENSE) {};
        original.setParent(layerModel);
        original.setEnabled(false);

        assertThat(original.getParent()).isEqualTo(layerModel);

        NeuronModel copy = new AbstractNeuronModel(original) {};
        assertThat(copy.getParent()).isNull();
        assertThat(copy.isEnabled()).isFalse();
        assertThat(copy.getType()).isEqualTo(NeuronType.BASIC);
        assertThat(original.getParent()).isEqualTo(layerModel);
    }
}