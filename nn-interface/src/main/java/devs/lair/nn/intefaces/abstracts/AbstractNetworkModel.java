package devs.lair.nn.intefaces.abstracts;

import devs.lair.nn.intefaces.enums.NetworkType;
import devs.lair.nn.intefaces.item.Copyable;
import devs.lair.nn.intefaces.model.LayerModel;
import devs.lair.nn.intefaces.model.NetworkModel;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public abstract class AbstractNetworkModel implements NetworkModel {
    private final UUID uuid;
    private final NetworkType type;
    private final List<LayerModel> layers = new ArrayList<>();

    private String name = NetworkModel.UNNAMED;

    protected AbstractNetworkModel(@NotNull NetworkType type) {
        this.uuid = UUID.randomUUID();
        this.type = type;
    }

    protected AbstractNetworkModel(@NotNull AbstractNetworkModel other) {
        this.uuid = UUID.randomUUID();
        this.type = other.getType();
        this.name = other.getName();

        for (LayerModel layer : other.getLayers()) {
            if (layer instanceof Copyable<?> copyable
                    && copyable.copy() instanceof LayerModel copy) {
                addLayer(copy);
            }
        }
    }

    @Override
    public @NotNull NetworkType getType() {
        return type;
    }

    @Override
    public @NotNull NetworkModel addLayer(@NotNull LayerModel newLayer) {
        layers.add(newLayer);
        newLayer.setParent(this);
        return this;
    }

    @Override
    public boolean removeLayer(@NotNull LayerModel layer) {
        boolean removed = layers.remove(layer);
        if (removed && layer.getParent() != null
                && layer.getParent().equals(this)) {

            layer.setParent(null);
        }
        return removed;
    }

    @Override
    public void setLayerAt(int index, @NotNull LayerModel layer) {
        LayerModel exist = layers.get(index);
        layers.set(index, layer);

        if (layer.getParent() != this) {
            layer.setParent(this);
        }

        exist.setParent(null);
    }

    @Override
    public @NotNull List<LayerModel> getChildren() {
        return Collections.unmodifiableList(layers);
    }

    @Override
    public @NotNull String getName() {
        return name;
    }

    @Override
    public @NotNull AbstractNetworkModel setName(@NotNull String newName) {
        if (!Objects.equals(this.name, newName)) {
            this.name = newName;
        }

        return this;
    }

    @Override
    public @NotNull UUID getUuid() {
        return uuid;
    }

    @Override
    public String toString() {
        return "Network '%s'".formatted(name);
    }
}
