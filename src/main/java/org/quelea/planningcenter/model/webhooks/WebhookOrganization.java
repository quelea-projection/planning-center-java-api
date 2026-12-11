package org.quelea.planningcenter.model.webhooks;

import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("Organization")
public class WebhookOrganization extends BaseModel { }
