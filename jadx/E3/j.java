package E3;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2490q;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class j extends a {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f395g;

    j(com.google.android.gms.common.moduleinstall.internal.c cVar, TaskCompletionSource taskCompletionSource) {
        this.f395g = taskCompletionSource;
    }

    @Override // E3.a, E3.e
    public final void A0(Status status, ModuleInstallResponse moduleInstallResponse) {
        AbstractC2490q.a(status, moduleInstallResponse, this.f395g);
    }
}
