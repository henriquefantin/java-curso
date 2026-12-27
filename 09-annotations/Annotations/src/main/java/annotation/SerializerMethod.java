package annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import static annotation.FieldFormatEnum.CAMEL_CASE;

@Retention(RUNTIME)
@Target(METHOD)
public @interface SerializerMethod {

    String value() default "";


}
