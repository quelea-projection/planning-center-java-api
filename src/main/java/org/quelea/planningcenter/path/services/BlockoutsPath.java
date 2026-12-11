package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.BlockoutsService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class BlockoutsPath {
    private final Retrofit retrofit;
    public BlockoutsService api() { return retrofit.create(BlockoutsService.class); }
}
