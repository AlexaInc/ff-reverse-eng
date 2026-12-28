package E3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d extends d4.b implements E3.e {
    public d() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // d4.b
    protected final boolean M1(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 == 1) {
            com.google.android.gms.common.api.Status status = (com.google.android.gms.common.api.Status) d4.c.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
            com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse moduleAvailabilityResponse = (com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse) d4.c.a(parcel, com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse.CREATOR);
            d4.c.b(parcel);
            C0(status, moduleAvailabilityResponse);
        } else if (i9 == 2) {
            com.google.android.gms.common.api.Status status2 = (com.google.android.gms.common.api.Status) d4.c.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
            com.google.android.gms.common.moduleinstall.ModuleInstallResponse moduleInstallResponse = (com.google.android.gms.common.moduleinstall.ModuleInstallResponse) d4.c.a(parcel, com.google.android.gms.common.moduleinstall.ModuleInstallResponse.CREATOR);
            d4.c.b(parcel);
            A0(status2, moduleInstallResponse);
        } else if (i9 == 3) {
            com.google.android.gms.common.api.Status status3 = (com.google.android.gms.common.api.Status) d4.c.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
            com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse moduleInstallIntentResponse = (com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse) d4.c.a(parcel, com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse.CREATOR);
            d4.c.b(parcel);
            V(status3, moduleInstallIntentResponse);
        } else {
            if (i9 != 4) {
                return false;
            }
            com.google.android.gms.common.api.Status status4 = (com.google.android.gms.common.api.Status) d4.c.a(parcel, com.google.android.gms.common.api.Status.CREATOR);
            d4.c.b(parcel);
            e1(status4);
        }
        return true;
    }
}
