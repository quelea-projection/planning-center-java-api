package org.quelea.planningcenter.path.services;
import lombok.AllArgsConstructor;
import org.quelea.planningcenter.service.services.SignupSheetService;
import org.quelea.planningcenter.util.RetrofitUtil;
import retrofit2.Retrofit;
@AllArgsConstructor
public class SignupSheetPath {
    private final Retrofit retrofit;
    public ScheduledPeoplePath scheduledPeople() { return new ScheduledPeoplePath(RetrofitUtil.appendPath(retrofit, "scheduled_people/")); }
    public ScheduledPersonPath scheduledPerson(String id) { return new ScheduledPersonPath(RetrofitUtil.appendPath(retrofit, "scheduled_people/" + id + "/")); }
    public SignupSheetMetadataCollectionPath metadata() { return new SignupSheetMetadataCollectionPath(RetrofitUtil.appendPath(retrofit, "signup_sheet_metadata/")); }
    public SignupSheetService api() { return retrofit.create(SignupSheetService.class); }
}
