package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.AvailableSignupService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class AvailableSignupPath {
    private final Retrofit retrofit;
    public SignupSheetsPath signupSheets() { return new SignupSheetsPath(RetrofitUtil.appendPath(retrofit, "signup_sheets/")); }
    public SignupSheetPath signupSheet(String id) { return new SignupSheetPath(RetrofitUtil.appendPath(retrofit, "signup_sheets/" + id + "/")); }
    public AvailableSignupService api() { return retrofit.create(AvailableSignupService.class); }
}
