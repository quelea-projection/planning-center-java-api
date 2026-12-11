package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ItemAssignmentsService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ItemAssignmentsPath {
    private final Retrofit retrofit;
    public ItemAssignmentsService api() { return retrofit.create(ItemAssignmentsService.class); }
}
