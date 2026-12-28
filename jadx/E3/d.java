package E3;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d extends d4.b implements e {
    public d() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // d4.b
    protected final boolean M1(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 == 1) {
            Status status = (Status) d4.c.a(parcel, Status.CREATOR);
            ModuleAvailabilityResponse moduleAvailabilityResponse = (ModuleAvailabilityResponse) d4.c.a(parcel, ModuleAvailabilityResponse.CREATOR);
            d4.c.b(parcel);
            C0(status, moduleAvailabilityResponse);
        } else if (i5 == 2) {
            Status status2 = (Status) d4.c.a(parcel, Status.CREATOR);
            ModuleInstallResponse moduleInstallResponse = (ModuleInstallResponse) d4.c.a(parcel, ModuleInstallResponse.CREATOR);
            d4.c.b(parcel);
            A0(status2, moduleInstallResponse);
        } else if (i5 == 3) {
            Status status3 = (Status) d4.c.a(parcel, Status.CREATOR);
            ModuleInstallIntentResponse moduleInstallIntentResponse = (ModuleInstallIntentResponse) d4.c.a(parcel, ModuleInstallIntentResponse.CREATOR);
            d4.c.b(parcel);
            V(status3, moduleInstallIntentResponse);
        } else {
            if (i5 != 4) {
                return false;
            }
            Status status4 = (Status) d4.c.a(parcel, Status.CREATOR);
            d4.c.b(parcel);
            e1(status4);
        }
        return true;
    }
}
