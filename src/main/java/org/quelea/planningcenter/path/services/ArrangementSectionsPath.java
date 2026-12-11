package org.quelea.planningcenter.path.services;

import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.ArrangementSectionsService;
import retrofit2.Retrofit;

@AllArgsConstructor
public class ArrangementSectionsPath {
    private final Retrofit retrofit;
    public ArrangementSectionsService api() { return retrofit.create(ArrangementSectionsService.class); }
}
