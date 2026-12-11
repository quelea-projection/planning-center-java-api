package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.BlockoutExceptionsService;
import retrofit2.Retrofit;
@AllArgsConstructor
public class BlockoutExceptionsPath {
    private final Retrofit retrofit;
    public BlockoutExceptionsService api() { return retrofit.create(BlockoutExceptionsService.class); }
}
