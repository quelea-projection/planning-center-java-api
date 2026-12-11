package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.AttendancesService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class AttendancesPath {
    private final Retrofit retrofit;
    public AttendancesService api() { return retrofit.create(AttendancesService.class); }
}
