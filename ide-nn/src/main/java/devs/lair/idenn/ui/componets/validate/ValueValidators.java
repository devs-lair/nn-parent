package devs.lair.idenn.ui.componets.validate;

public class ValueValidators {
    private ValueValidators() {

    }

    public static ValueValidator<Integer> getMinIntValidator(int min) {
        return e -> e < min ? "The value cannot be less " + min : null;
    }

    public static ValueValidator<Integer> getMaxIntValidator(int max) {
        return e -> e > max ? "The value cannot be greater " + max : null;
    }
}