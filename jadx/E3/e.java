package E3;

import android.os.IInterface;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface e extends IInterface {
    void A0(Status status, ModuleInstallResponse moduleInstallResponse);

    void C0(Status status, ModuleAvailabilityResponse moduleAvailabilityResponse);

    void V(Status status, ModuleInstallIntentResponse moduleInstallIntentResponse);

    void e1(Status status);
}
