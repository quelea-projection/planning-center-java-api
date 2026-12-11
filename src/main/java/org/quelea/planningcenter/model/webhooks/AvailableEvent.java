package org.quelea.planningcenter.model.webhooks;

import com.github.jasminb.jsonapi.annotations.Type;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.quelea.planningcenter.model.BaseModel;

@Data
@EqualsAndHashCode(callSuper = true)
@Type("AvailableEvent")
public class AvailableEvent extends BaseModel {
    private String action;
    private String app;
    private String name;
    private String resource;
    private String type;
    private String version;
}
