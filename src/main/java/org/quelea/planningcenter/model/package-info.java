/**
 * JSON:API resources shared by the supported Planning Center applications.
 *
 * <p>Resource identifiers are strings and are inherited from
 * {@link org.quelea.planningcenter.model.BaseModel}. The application-specific
 * packages contain distinct types even where resources have the same JSON:API
 * type name, such as a Services person and the current user.
 *
 * <p>Most models use Lombok to provide getters and setters. A populated Java
 * property does not imply that the server allows it to be written: consult the
 * relevant endpoint's documentation when creating or updating a resource.
 * Unrequested attributes or relationships may be absent. Primitive properties
 * cannot distinguish an omitted value from Java's default value; boxed values
 * and references can be {@code null}.
 */
package org.quelea.planningcenter.model;
