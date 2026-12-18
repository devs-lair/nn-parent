package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.abstracts.proto.LayerWithParameters;
import devs.lair.nn.intefaces.abstracts.proto.NetworkWithParameters;
import devs.lair.nn.intefaces.abstracts.proto.TestLayer;
import devs.lair.nn.intefaces.abstracts.proto.TestNeuron;
import devs.lair.nn.intefaces.enums.*;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NeuronModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AbstractLayerModelTest {

    @Test
    @DisplayName("Instance create and checkType")
    void getType() {
        LayerModel layer = new LayerWithParameters();
        assertThat(layer.getType()).isEqualTo(LayerType.DENSE);
    }

    @Test
    void addNeuron() {
        AbstractLayerModel layer = new LayerWithParameters();

        TestNeuron first;
        TestNeuron second;
        layer.addNeuron(first = new TestNeuron()).addNeuron(second = new TestNeuron());

        List<NeuronModel> items = layer.getChildren();
        TestNeuron testNeuron = new TestNeuron();
        assertThrows(UnsupportedOperationException.class, () -> items.add(testNeuron));

        assertThat(items).isNotEmpty().hasSize(2);
        assertThat(layer.getNeuronAt(0)).isEqualTo(first);
        assertThrows(IndexOutOfBoundsException.class, () -> layer.getNeuronAt(3));
        assertThat(layer.indexOf(second)).isEqualTo(1);
        assertThat(layer.indexOf(new TestNeuron())).isEqualTo(-1);
        assertThat(layer.getNeuronsCount()).isEqualTo(2);
    }

    @Test
    @DisplayName("Work with parent")
    void setParent() {
        NetworkWithParameters network = new NetworkWithParameters();
        network.getNeuronParameters().setWeightInitStrategy(WeightInitStrategy.CUSTOM);
        network.getNeuronParameters().setActivationFunction(ActivationFunction.CUSTOM);

        LayerWithParameters layer = new LayerWithParameters();
        layer.getNeuronParameters().setActivationFunction(ActivationFunction.SIGMOID);

        network.addLayer(layer);

        //self, not override
        assertThat(layer.getNeuronParameters().getActivationFunction()).isEqualTo(ActivationFunction.SIGMOID);
        assertThat(layer.getNeuronParameters().getWeightInitStrategy()).isNull();

        assertThat(layer.getParent()).isEqualTo(network);
        layer.setParent(network);

        assertThat(layer.getParent()).isEqualTo(network);
        assertThat(network.indexOf(layer)).isZero();
    }

    @Test
    @DisplayName("Remove neuron")
    void removeNeuron() {
        AbstractLayerModel layerModel = new AbstractLayerModel(LayerType.DENSE) {
        };

        TestNeuron first;
        layerModel.addNeuron(first = new TestNeuron());
        layerModel.addNeuron(new TestNeuron());

        assertThat(first.getParent()).isEqualTo(layerModel);

        assertThat(layerModel.getNeuronsCount()).isEqualTo(2);

        assertThat(layerModel.removeNeuron(first)).isTrue();
        assertThat(layerModel.getNeuronsCount()).isEqualTo(1);
        assertThat(layerModel.getNeuronAt(0)).isNotEqualTo(first);
        assertThat(layerModel.removeNeuron(new TestNeuron())).isFalse();

        assertThat(first.getParent()).isNull();
    }

    @Test
    @DisplayName("Get children")
    void getItems() {
        AbstractLayerModel layerModel = new AbstractLayerModel(LayerType.DENSE) {
        };

        assertThat(layerModel.getChildren()).isEmpty();
        assertThrows(IndexOutOfBoundsException.class,
                () -> layerModel.getNeuronAt(0));

        layerModel.addNeuron(new TestNeuron());
        layerModel.addNeuron(new TestNeuron());

        assertThat(layerModel.getNeurons()).hasSize(2);
        assertThat(layerModel.getNeuronAt(0)).isNotNull();
    }

    @Test
    @DisplayName("Relationships")
    void directCaleSetParent() {
        AbstractNetworkModel firstModel = new AbstractNetworkModel(NetworkType.MULTILAYER) {};
        AbstractNetworkModel secondModel = new AbstractNetworkModel(NetworkType.MULTILAYER) {};

        LayerModel layer = new AbstractLayerModel(LayerType.DENSE) {
        };

        firstModel.addLayer(layer);

        assertThat(layer.getParent()).isEqualTo(firstModel);
        assertThat(firstModel.indexOf(layer)).isZero();

        layer.setParent(secondModel);
        assertThat(layer.getParent()).isEqualTo(secondModel);
        assertThat(secondModel.indexOf(layer)).isZero();
        assertThat(firstModel.indexOf(layer)).isLessThan(0);

    }

    @Test
    @DisplayName("Set Neuron At")
    void setNeuronAt() {
        AbstractLayerModel layer = new AbstractLayerModel(LayerType.DENSE) {};

        TestNeuron testNeuron = new TestNeuron();
        TestNeuron testNeuron2 = new TestNeuron();
        layer.addNeuron(testNeuron);
        layer.addNeuron(testNeuron2);

        AbstractNeuronModel historic = new AbstractNeuronModel(NeuronType.HISTORIC) {};
        layer.setNeuronAt(1, historic);
        layer.setNeuronAt(0, historic);

        assertThat(testNeuron.getParent()).isNull();
        assertThat(testNeuron2.getParent()).isNull();
        assertThat(historic.getParent()).isEqualTo(layer);
        assertThat(layer.getNeuronAt(1)).isEqualTo(historic);
        assertThat(layer.getNeuronAt(0)).isEqualTo(historic);

    }

    @Test
    @DisplayName("Copyable")
    void copyable() {
        TestLayer original = new TestLayer();
        AbstractNetworkModel networkModel = new AbstractNetworkModel(NetworkType.MULTILAYER) {};

        networkModel.addLayer(original);
        original
                .addNeuron(new TestNeuron())
                .addNeuron(new TestNeuron())
                .addNeuron(new TestNeuron());

        TestLayer copy = new TestLayer(original);
        assertThat(copy.getNeuronsCount()).isEqualTo(original.getNeuronsCount());
        assertThat(copy.getParent()).isNull();
        assertThat(copy.getType()).isEqualTo(original.getType());
        assertThat(original.getParent()).isEqualTo(networkModel);
    }

    @Test
    @DisplayName("Add Neuron At")
    void addAt() {
        TestLayer testLayer = new TestLayer();
        testLayer.addNeuron(new TestNeuron());

        TestNeuron insertNeuron = new TestNeuron();
        testLayer.addNeuronAt(0, insertNeuron);

        assertThat(testLayer.getNeuronsCount()).isEqualTo(2);
        assertThat(testLayer.getNeuronAt(0)).isEqualTo(insertNeuron);

        testLayer.addNeuronAt(2, insertNeuron);

        assertThat(testLayer.getNeuronsCount()).isEqualTo(3);
        assertThat(testLayer.getNeuronAt(2)).isEqualTo(insertNeuron);

        assertThrows(IndexOutOfBoundsException.class, ()->testLayer.addNeuronAt(10, insertNeuron));
    }
}