package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.BlockoutExceptionService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class BlockoutExceptionPath {
    private final Retrofit retrofit;
    public BlockoutExceptionService api() { return retrofit.create(BlockoutExceptionService.class); }
}
