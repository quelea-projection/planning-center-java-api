package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.AttendanceService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class AttendancePath {
    private final Retrofit retrofit;
    public AttendanceService api() { return retrofit.create(AttendanceService.class); }
}
