package devs.lair.nn.intefaces.model;

import devs.lair.nn.intefaces.enums.NetworkType;
import devs.lair.nn.intefaces.item.ModelItem;
import devs.lair.nn.intefaces.item.NameHolder;
import devs.lair.nn.intefaces.item.ParentFor;
import devs.lair.nn.intefaces.item.UuidHolder;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface NetworkModel extends ParentFor<LayerModel>, NameHolder, UuidHolder, ModelItem {
    String UNNAMED = "Unnamed Network Model";
    String LAYERS_COUNT_FIELD = "layersCount";

    @NotNull NetworkType getType();

    @NotNull NetworkModel addLayer(@NotNull LayerModel layer);

    void addLayerAt(int index, @NotNull LayerModel layer);

    void setLayerAt(int index, @NotNull LayerModel layer);

    boolean removeLayer(@NotNull LayerModel layer);

    default @NotNull List<@NotNull LayerModel> getLayers() {
        return getChildren();
    }

    default @NotNull LayerModel getLayerAt(int index) {
        return getChildren().get(index);
    }

    default int getLayersCount() {
        return getChildren().size();
    }
}
