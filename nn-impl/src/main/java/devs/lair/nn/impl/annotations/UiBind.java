package devs.lair.nn.impl.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface UiBind {
    String getterName() default "";
    boolean nullable() default true;
    boolean readonly() default false;
    boolean positive() default true;

    UiType type() default UiType.DEFAULT;
    String title() default "";

    enum UiType {
        DEFAULT, HEADER
    }
}
