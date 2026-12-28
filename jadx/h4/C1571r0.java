package h4;

import android.content.Context;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.a;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2489p;
import x3.InterfaceC2485l;

/* renamed from: h4.r0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1571r0 extends GoogleApi implements T3.l {

    /* renamed from: m, reason: collision with root package name */
    private static final a.g f19215m;

    /* renamed from: n, reason: collision with root package name */
    private static final a.AbstractC0184a f19216n;

    /* renamed from: o, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f19217o;

    /* renamed from: l, reason: collision with root package name */
    private final InterfaceC1574t f19218l;

    static {
        a.g gVar = new a.g();
        f19215m = gVar;
        C1568p0 c1568p0 = new C1568p0();
        f19216n = c1568p0;
        f19217o = new com.google.android.gms.common.api.a("Recall.API", c1568p0, gVar);
    }

    public C1571r0(Context context, InterfaceC1574t interfaceC1574t) {
        super(context, f19217o, a.d.f12733q, GoogleApi.a.f12710c);
        this.f19218l = interfaceC1574t;
    }

    @Override // T3.l
    public final Task d() {
        final AbstractC2489p a5 = AbstractC2489p.a().e(6742).c(false).d(T3.m.f2561e).b(new InterfaceC2485l() { // from class: h4.n0
            @Override // x3.InterfaceC2485l
            public final void a(Object obj, Object obj2) {
                ((InterfaceC1559l) ((C1577u0) obj).D()).C1(new BinderC1570q0(C1571r0.this, (TaskCompletionSource) obj2), "unusedServerClientId");
            }
        }).a();
        return this.f19218l.zza().onSuccessTask(new SuccessContinuation() { // from class: h4.o0
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task a(Object obj) {
                return C1571r0.this.j(a5);
            }
        });
    }
}
