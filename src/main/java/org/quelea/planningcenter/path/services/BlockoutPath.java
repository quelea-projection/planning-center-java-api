package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.BlockoutService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class BlockoutPath {
    private final Retrofit retrofit;
    public BlockoutDatesPath dates() { return new BlockoutDatesPath(RetrofitUtil.appendPath(retrofit, "blockout_dates/")); }
    public BlockoutDatePath date(String id) { return new BlockoutDatePath(RetrofitUtil.appendPath(retrofit, "blockout_dates/" + id + "/")); }
    public BlockoutExceptionsPath exceptions() { return new BlockoutExceptionsPath(RetrofitUtil.appendPath(retrofit, "blockout_exceptions/")); }
    public BlockoutExceptionPath exception(String id) { return new BlockoutExceptionPath(RetrofitUtil.appendPath(retrofit, "blockout_exceptions/" + id + "/")); }
    public BlockoutService api() { return retrofit.create(BlockoutService.class); }
}
