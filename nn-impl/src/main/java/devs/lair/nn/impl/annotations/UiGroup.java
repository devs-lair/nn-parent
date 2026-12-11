package devs.lair.nn.impl.annotations;

public @interface UiGroup {
    GroupType type() default GroupType.EXPAND_PANEL;
    UiBind[] binds();

    enum GroupType {
        EXPAND_PANEL, TITLED_PANEL
    }
}
