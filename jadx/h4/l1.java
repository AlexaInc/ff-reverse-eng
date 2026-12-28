package h4;

import android.content.Context;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.a;
import com.google.android.gms.internal.games_v2.zzy;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import x3.AbstractC2489p;
import x3.InterfaceC2485l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class l1 extends GoogleApi implements h1 {

    /* renamed from: l, reason: collision with root package name */
    private static final a.g f19201l;

    /* renamed from: m, reason: collision with root package name */
    private static final a.AbstractC0184a f19202m;

    /* renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f19203n;

    static {
        a.g gVar = new a.g();
        f19201l = gVar;
        j1 j1Var = new j1();
        f19202m = j1Var;
        f19203n = new com.google.android.gms.common.api.a("GamesConnect.API", j1Var, gVar);
    }

    l1(Context context, f1 f1Var) {
        super(context, f19203n, f1Var, GoogleApi.a.f12710c);
    }

    @Override // h4.h1
    public final Task c(final zzy zzyVar, boolean z5) {
        AbstractC2489p a5 = AbstractC2489p.a().b(new InterfaceC2485l() { // from class: h4.i1
            @Override // x3.InterfaceC2485l
            public final void a(Object obj, Object obj2) {
                ((C1543d) ((m1) obj).D()).M1(new k1(l1.this, (TaskCompletionSource) obj2), zzyVar);
            }
        }).e(6737).c(z5).a();
        return z5 ? l(a5) : i(a5);
    }
}
