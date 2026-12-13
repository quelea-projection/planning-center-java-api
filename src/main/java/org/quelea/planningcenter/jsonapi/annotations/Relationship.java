package org.quelea.planningcenter.jsonapi.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.quelea.planningcenter.jsonapi.RelType;

/** Maps a model field to the named JSON:API relationship. */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Relationship {
    /** Returns the relationship name.
     * @return relationship name in the resource object
     */
    String value();

    /** Returns the relationship link type.
     * @return link type associated with this relationship
     */
    RelType relType() default RelType.SELF;
}
