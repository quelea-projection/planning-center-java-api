package org.quelea.planningcenter.model.webhooks;

import org.quelea.planningcenter.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

/**
 * The organization represented by the Webhooks API.
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Type("Organization")
public class WebhookOrganization extends BaseModel {

    /** Creates an empty WebhookOrganization instance. */
    public WebhookOrganization() { } }
