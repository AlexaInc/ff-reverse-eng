package h4;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.games_v2.zzau;
import com.google.android.gms.tasks.TaskCompletionSource;
import w3.C2438a;

/* renamed from: h4.q0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class BinderC1570q0 extends AbstractBinderC1575t0 {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f19211g;

    BinderC1570q0(C1571r0 c1571r0, TaskCompletionSource taskCompletionSource) {
        this.f19211g = taskCompletionSource;
    }

    @Override // h4.InterfaceC1553i
    public final void W0(Status status) {
        this.f19211g.b(new C2438a(status));
    }

    @Override // h4.InterfaceC1553i
    public final void w(zzau zzauVar) {
        this.f19211g.c(T3.k.b(zzauVar));
    }
}
