package h4;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.games_v2.zzaa;
import com.google.android.gms.tasks.TaskCompletionSource;
import w3.C2438a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class k1 extends b1 {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f19199g;

    k1(l1 l1Var, TaskCompletionSource taskCompletionSource) {
        this.f19199g = taskCompletionSource;
    }

    @Override // h4.InterfaceC1541c
    public final void v1(Status status, zzaa zzaaVar) {
        if (zzaaVar == null) {
            this.f19199g.b(new C2438a(status));
        } else {
            this.f19199g.c(zzaaVar);
        }
    }
}
