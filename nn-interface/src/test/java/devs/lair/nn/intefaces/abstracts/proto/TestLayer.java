package devs.lair.nn.intefaces.abstracts.proto;

import devs.lair.nn.intefaces.abstracts.AbstractLayerModel;
import devs.lair.nn.intefaces.enums.LayerType;
import devs.lair.nn.intefaces.item.Copyable;
import org.jetbrains.annotations.NotNull;

public class TestLayer extends AbstractLayerModel implements Copyable<TestLayer> {
    public TestLayer() {
        super(LayerType.DENSE);
    }

    public TestLayer(@NotNull TestLayer other) {
        super(other);
    }

    @Override
    public @NotNull TestLayer copy() {
        return new TestLayer(this);
    }
}
