package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ItemAssignmentService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ItemAssignmentPath {
    private final Retrofit retrofit;
    public ItemAssignmentService api() { return retrofit.create(ItemAssignmentService.class); }
}
