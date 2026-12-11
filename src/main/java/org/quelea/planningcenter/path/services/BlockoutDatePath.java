package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.BlockoutDateService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class BlockoutDatePath {
    private final Retrofit retrofit;
    public BlockoutDateService api() { return retrofit.create(BlockoutDateService.class); }
}
