package devs.lair.nn.impl.annotations;

public @interface UiGroup {
    GroupType type() default GroupType.EXPAND_PANEL;
    String title() default "";

    UiBind[] value();

    enum GroupType {
        EXPAND_PANEL, TITLED_PANEL
    }
}
