package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.abstracts.proto.LayerWithParameters;
import devs.lair.nn.intefaces.abstracts.proto.TestLayer;
import devs.lair.nn.intefaces.abstracts.proto.TestNetwork;
import devs.lair.nn.intefaces.abstracts.proto.TestNeuron;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.enums.NetworkType;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NetworkModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AbstractNetworkModelTest {

    @Test
    @DisplayName("Create instance, check basic params")
    void getType() {
        AbstractNetworkModel network = new AbstractNetworkModel(NetworkType.MULTILAYER) {
        };

        assertThat(network.getName()).isEqualTo(NetworkModel.Labels.UNNAMED);
        assertThat(network.getUuid()).isNotNull().isInstanceOf(UUID.class);
        assertThat(network.getType()).isEqualTo(NetworkType.MULTILAYER);

        String myName = "MyName";
        network.setName(myName);
        network.setName(myName);

        //assertThrows(IllegalArgumentException.class, () -> network.setName(null));
        assertThat(network.getName()).isEqualTo(myName);
    }

    @Test
    void addLayer() {
        AbstractNetworkModel network = new AbstractNetworkModel(NetworkType.MULTILAYER) {
        };
        LayerModel firstLayer = new AbstractLayerModel(LayerType.DENSE) {
        };
        LayerModel secondLayer = new AbstractLayerModel(LayerType.DENSE) {
        };

        network.addLayer(firstLayer)
                .addLayer(secondLayer);

        assertThat(network.getChildren()).isNotNull().hasSize(2);
        assertThat(network.getLayers()).isNotNull().hasSize(2);
        assertThat(network.getLayerAt(0)).isEqualTo(firstLayer);
        assertThat(network.getLayerAt(1)).isEqualTo(secondLayer);
        assertThat(network.getLayersCount()).isEqualTo(2);

        assertThat(firstLayer.getParent()).isEqualTo(network);
        assertThat(secondLayer.getParent()).isEqualTo(network);
    }

    @Test
    void removeLayer() {
        AbstractNetworkModel network = new AbstractNetworkModel(NetworkType.MULTILAYER) {
        };
        LayerModel firstLayer = new AbstractLayerModel(LayerType.DENSE) {
        };
        LayerModel secondLayer = new AbstractLayerModel(LayerType.DENSE) {
        };

        network.addLayer(firstLayer)
                .addLayer(secondLayer);

        assertThat(network.removeLayer(firstLayer)).isTrue();
        assertThat(network.getChildren()).isNotNull().hasSize(1);
        assertThat(network.getLayers()).isNotNull().hasSize(1);
        assertThat(network.getLayerAt(0)).isEqualTo(secondLayer);
        assertThat(network.getLayersCount()).isEqualTo(1);
        assertThat(network.removeLayer(new LayerWithParameters())).isFalse();

        assertThat(firstLayer.getParent()).isNull();
        assertThat(secondLayer.getParent()).isEqualTo(network);
    }

    @Test
    @DisplayName("Set Layer At")
    void setLayerAt() {
        AbstractNetworkModel network = new AbstractNetworkModel(NetworkType.MULTILAYER) {};

        AbstractLayerModel layer1 = new LayerWithParameters();
        AbstractLayerModel layer2 = new LayerWithParameters();

        network.addLayer(layer1);
        network.addLayer(layer2);

        AbstractLayerModel layer3 = new LayerWithParameters();

        network.setLayerAt(1, layer3);
        network.setLayerAt(0, layer3);

        assertThat(layer1.getParent()).isNull();
        assertThat(layer2.getParent()).isNull();
        assertThat(layer3.getParent()).isEqualTo(network);
        assertThat(network.getLayerAt(1)).isEqualTo(layer3);
        assertThat(network.getLayerAt(1)).isEqualTo(layer3);
    }

    @Test
    @DisplayName("Copyable")
    void copyable() {
        TestNetwork original = new TestNetwork();
        String myNetwork = "MyNetwork";

        original
                .addLayer(new TestLayer()
                        .addNeuron(new TestNeuron())
                        .addNeuron(new TestNeuron()))
                .addLayer(new TestLayer());
        original.setName(myNetwork);


        TestNetwork copy = new TestNetwork(original);
        assertThat(copy.getName()).isEqualTo(original.getName());
        assertThat(copy.getUuid()).isNotEqualTo(original.getUuid());
        assertThat(copy.getLayersCount()).isEqualTo(original.getLayersCount());
        assertThat(copy.getLayerAt(0)).isNotEqualTo(original.getLayerAt(0));
        assertThat(copy.getLayerAt(0).getNeuronsCount()).isEqualTo(2);
    }

    @Test
    @DisplayName("Add Layer At")
    void addAt() {
        TestNetwork testNetwork = new TestNetwork();
        testNetwork.addLayer(new TestLayer());

        TestLayer insertLayer = new TestLayer();
        testNetwork.addLayerAt(0, insertLayer);

        assertThat(testNetwork.getLayersCount()).isEqualTo(2);
        assertThat(testNetwork.getLayerAt(0)).isEqualTo(insertLayer);

        testNetwork.addLayerAt(2, insertLayer);

        assertThat(testNetwork.getLayersCount()).isEqualTo(3);
        assertThat(testNetwork.getLayerAt(0)).isEqualTo(insertLayer);

        assertThrows(IndexOutOfBoundsException.class, ()->testNetwork.addLayerAt(10, insertLayer));
    }
}