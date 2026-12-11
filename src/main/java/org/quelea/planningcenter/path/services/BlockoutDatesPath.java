package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.BlockoutDatesService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class BlockoutDatesPath {
    private final Retrofit retrofit;
    public BlockoutDatesService api() { return retrofit.create(BlockoutDatesService.class); }
}
