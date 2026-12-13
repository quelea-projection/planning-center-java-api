package org.quelea.planningcenter.http.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Declares an HTTP DELETE endpoint relative to its service base URL. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface DELETE {
    /** Returns relative endpoint path.
     * @return relative endpoint path */
    String value();
}
