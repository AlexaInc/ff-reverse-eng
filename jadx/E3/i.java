package E3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2490q;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class i extends a {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f394g;

    i(com.google.android.gms.common.moduleinstall.internal.c cVar, TaskCompletionSource taskCompletionSource) {
        this.f394g = taskCompletionSource;
    }

    @Override // E3.a, E3.e
    public final void C0(Status status, ModuleAvailabilityResponse moduleAvailabilityResponse) {
        AbstractC2490q.a(status, moduleAvailabilityResponse, this.f394g);
    }
}
