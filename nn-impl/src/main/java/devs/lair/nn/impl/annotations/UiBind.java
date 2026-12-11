package devs.lair.nn.impl.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface UiBind {
    String getterName() default "";
    boolean nullable() default true;
    boolean readonly() default false;
}
